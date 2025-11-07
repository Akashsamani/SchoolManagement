package com.util;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DatabaseBackup {

    public static void backupDatabase
            (String host, String port, String user, String password, String dbName, String backupDir) {
        try {
                String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                String backupFile = backupDir + File.separator + dbName + "_" + timeStamp + ".sql";

            // Build the mysqldump command
            String command = String.format(
                    "mysqldump -h%s -P%s -u%s -p%s %s -r \"%s\"",
                    host, port, user, password, dbName, backupFile);


            Process process = Runtime.getRuntime().exec(command);
            int processComplete = process.waitFor();

            if (processComplete == 0) {
                System.out.println("Backup created successfully: " + backupFile);
            } else {
                System.out.println("Backup failed!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
