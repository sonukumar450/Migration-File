package com.sonu.custom_migration;

import java.sql.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Stream;

public class CustomMigration {

    public static void runMigrations() throws Exception {

        Connection con = DBConnection.getConnection();

        // Step 1: Create migration history table

        String createTable = """
                CREATE TABLE IF NOT EXISTS schema_version (
                    version INT PRIMARY KEY,
                    description VARCHAR(255),
                    installed_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """;

        Statement st = con.createStatement();
        st.execute(createTable);

        // Step 2: Read migration folder

        Path folder = Path.of("src/main/resources/db.migration");

        List<Path> files;

        try (Stream<Path> stream = Files.list(folder)) {

            files = stream
                    .filter(file -> file.toString().endsWith(".sql"))
                    .sorted(Comparator.comparingInt(CustomMigration::getVersion))
                    .toList();
        }

        // Step 3: Execute migrations

        for (Path file : files) {

            int version = getVersion(file);

            if (isExecuted(con, version)) {

                System.out.println("V" + version + " Already Executed");
                continue;
            }

            String sql = Files.readString(file);

            Statement statement = con.createStatement();
            statement.execute(sql);
            statement.close();

            // Step 4: Save migration history

            String description = file.getFileName()
                    .toString()
                    .replaceFirst("^V\\d+__", "")
                    .replace(".sql", "");

            String insert = """
                    INSERT INTO schema_version(version, description)
                    VALUES (?, ?)
                    """;

            PreparedStatement ps = con.prepareStatement(insert);

            ps.setInt(1, version);
            ps.setString(2, description);
            ps.executeUpdate();

            ps.close();

            System.out.println("V" + version + " Migration Executed");
        }

        st.close();
        con.close();

        System.out.println("All Migrations Completed!");
    }

    // Extract version from filename

    private static int getVersion(Path file) {

        String name = file.getFileName().toString();

        return Integer.parseInt(
                name.substring(1, name.indexOf("__"))
        );
    }

    // Check migration history

    private static boolean isExecuted(Connection con, int version)
            throws SQLException {

        String sql = "SELECT version FROM schema_version WHERE version = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, version);

        ResultSet rs = ps.executeQuery();

        boolean exists = rs.next();

        rs.close();
        ps.close();

        return exists;
    }
}