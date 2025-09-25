package Accounts;

//import java.lang.*;
import java.util.*;
//import javax.swing.*;
import java.io.*;


public class Account {
    private String Uname;
    private String Uemail;
    private String Upass;

    private File myFile;
    private FileWriter fwrite;

    private Scanner sc;




    public Account(){

    }
    public Account(String Uname, String Uemail, String Upass){
        this.Uname = Uname;
        this.Uemail = Uemail;
        this.Upass = Upass;
    }
    public void setUname(String Uname){
        this.Uname = Uname;
    }
    public String getUname(){
        return Uname;
    }
    public void setUemail(String Uemail){
        this.Uemail = Uemail;
    }
    public String getUemail(){
        return Uemail;
    }
    public void setUpass(String Upass){
        this.Upass = Upass;
    }
    public String getUpass(){
        return Upass;
    }

    public void addAccount(){
        try{
            myFile = new File("./Files/Data.txt");
            myFile.createNewFile();

            fwrite = new FileWriter(myFile,true);

            fwrite.write(getUname()+ "\t");
            fwrite.write(getUemail() + "\t");
            fwrite.write(getUpass()+"\n");

            fwrite.flush();
            fwrite.close();
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
        }

    }

    public boolean getAccount(String name, String pass) {

        boolean flag = false;
        try{
            myFile = new File("./Files/Data.txt");
            sc = new Scanner(myFile);

            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] value = line.split("\t");

                if (value.length >= 3 && value[0].equals(name) && value[2].equals(pass)) {
                    flag = true;
                    break; // optional, no need to read more
                }


            }
            sc.close();
        }
        catch(IOException ioe){
            ioe.printStackTrace();
        }
        return flag;
    }



}
