/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tool;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author PC
 */
public class Inputter {
    Scanner sc = new Scanner(System.in);
    public static Inputter input = new Inputter();
    
    public String getData(String mess) {
        System.out.print(mess);
        return sc.nextLine();
    }
    public String inputAndLoop(String mess, String pattern, int skip) {
        String data = "";
        boolean loop = true;
        do{
            data = getData(mess);
            loop = !Acceptable.isValid(data, pattern);
            if(loop&&skip==0) {
                System.out.println("Invalid data. Re-enter...");
            }
            if(data.equals("")&&skip==1) {
                return "0";
            }
        } while(loop);
        return data;
    }
    
    public String inputUnique(String mess, String pattern, HashMap<String, ?> h, int skip) {
        boolean loop = false;
        String data = "";
        do {
            loop= false;
            data = inputAndLoop(mess, pattern, skip);
            for(String s : h.keySet()) {
                if(data.equals(s)&&!data.equals("0")) {
                    System.out.println("Data existed! Re-enter...");
                    loop = true;
                }
            }
        } while(loop);
        return data;
    }
    
    public boolean conOrRet(String mess) {
        String result = getData(mess);
        if(result.equals("1")) return true;
        return false;
    }
    
    public Date inputDate(String mess, String pattern, int skip) {
        boolean loop = false;
        String data ="";
        do {
            loop = false;
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                sdf.setLenient(false);
                data = inputAndLoop(mess, pattern, skip);
                Date inputDate = sdf.parse(data);
                Date today = sdf.parse(sdf.format(new Date()));
                if(skip==0) {
                    if (inputDate.after(today)) {
                        return inputDate;
                    } else {
                        System.out.println("Invalid data. Re-enter...");
                        loop = true;
                    }
                }
                if(skip==1&&data.equals("0")) return null;
            } catch (Exception e) {
                if(skip==1&&data.equals("0")) return null;
                else {
                    System.out.println("Invalid data. Re-enter...");
                    loop = true;
                }
            }
        } while (loop);
        return null;
    }
    
    public String inputOld(String mess, String pattern, HashMap<String, ?> h, int skip) {
        boolean loop = false;
        String data = "";
        String key = "";
        do {
            loop = false;
            data = inputAndLoop(mess, pattern, skip);
            for(String s : h.keySet()) {
                if(data.equals(s)&&!data.equals("0")) {
                    key = s;
                }
            }
            if(!data.equals(key)&&!data.equals("0")) {
                loop = true;
                System.out.println("Data do not exist! Re-enter...");
            }
        } while(loop);
        return data;
    }
}
