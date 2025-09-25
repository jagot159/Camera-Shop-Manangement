package Accounts;

import java.util.*;
import java.io.*;

public class AdminAccount {
    private String adminName;
    private String adminEmail;
    private String adminPass;

    private File myFile;
    private FileWriter fwrite;
    private Scanner sc;

    public AdminAccount() {
    }

    public AdminAccount(String adminName, String adminEmail, String adminPass) {
        this.adminName = adminName;
        this.adminEmail = adminEmail;
        this.adminPass = adminPass;
    }

    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }

    public String getAdminName() {
        return adminName;
    }

    public void setAdminEmail(String adminEmail) {
        this.adminEmail = adminEmail;
    }

    public String getAdminEmail() {
        return adminEmail;
    }

    public void setAdminPass(String adminPass) {
        this.adminPass = adminPass;
    }

    public String getAdminPass() {
        return adminPass;
    }

    // Add admin account to file
    public void addAdminAccount() {
        try {
            myFile = new File("./AdminData.txt"); // separate file for admins
            myFile.createNewFile();

            fwrite = new FileWriter(myFile, true);

            fwrite.write(getAdminName() + "\t");
            fwrite.write(getAdminEmail() + "\t");
            fwrite.write(getAdminPass() + "\n");

            fwrite.flush();
            fwrite.close();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    public boolean getAdminAccount(String name, String pass) {
        boolean flag = false;
        try {
            myFile = new File("./Files/AdminData.txt"); //Admin File
            sc = new Scanner(myFile);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] value = line.split("\t");

                if (value.length >= 3 && value[0].trim().equals(name) && value[2].trim().equals(pass)) {
                    flag = true;
                    break;
                }
            }
            sc.close();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
        return flag;
    }

    public boolean deleteAdminAccount(String adminName) {
        boolean deleted = false;
        File file = new File("./Files/AdminData.txt");
        File tempFile = new File("./Files/TempAdminData.txt");

        try (Scanner sc = new Scanner(file); FileWriter fw = new FileWriter(tempFile)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] value = line.split("\t");

                if (value.length >= 3 && value[0].trim().equals(adminName)) {
                    deleted = true;
                    continue;
                }
                fw.write(line + "\n");
            }
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }

        if (deleted == true) {
            file.delete();
            tempFile.renameTo(file);
        } else {
            tempFile.delete();
        }

        return deleted;
    }

    public boolean updateAdminAccount(String adminName, String newEmail, String newPass) {
        boolean updated = false;
        File file = new File("./AdminData.txt");
        File tempFile = new File("./TempAdminData.txt");

        try (Scanner sc = new Scanner(file); FileWriter fw = new FileWriter(tempFile)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] value = line.split("\t");

                if (value.length >= 3 && value[0].trim().equals(adminName)) {
                    fw.write(adminName + "\t");
                    fw.write(newEmail + "\t");
                    fw.write(newPass + "\n");
                    updated = true;
                } else {
                    fw.write(line + "\n");
                }
            }
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }

        if (updated) {
            file.delete();
            tempFile.renameTo(file);
        } else {
            tempFile.delete();
        }

        return updated;
    }
}

