package com.action;

import com.opensymphony.xwork2.ActionSupport;
import com.util.DatabaseBackup;

public class BackupDatabaseAction extends ActionSupport {

    @Override
    public String execute() {
        // call backup utility
        DatabaseBackup.backupDatabase(
                "localhost", "3306", "root",
                "root",
                "demo",
                "E:\\DBbackup"
        );
        return SUCCESS;
    }
}
