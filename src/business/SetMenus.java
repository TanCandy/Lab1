/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.SetMenu;

/**
 *
 * @author PC
 */
public class SetMenus extends HashMap<String, SetMenu>{
    public static SetMenus sm = new SetMenus();
    
    public void loadFromFile(String path) {
        FileReader fr = null;
        BufferedReader br = null;
        try {
            File f = new File(path);
            fr = new FileReader(f);
            br = new BufferedReader(fr);
            br.readLine();
            String str = "";
            while((str = br.readLine()) != null) {
                String[] s = str.split(",");
                SetMenu temp = new SetMenu(s[0], s[1], Double.parseDouble(s[2]), s[3]);
                sm.put(temp.getMenuId(), temp);
            }
            System.out.println("Loaded set menus form file!");
        } catch (FileNotFoundException ex) {
            Logger.getLogger(SetMenus.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(SetMenus.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                fr.close();
                br.close();
            } catch (IOException ex) {
                Logger.getLogger(SetMenus.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    public String formatIngredient(String text) {
        text = text.replaceAll("\"", "");
        text = text.replaceAll("\\#", "\n");
        return text;
    }
    
    public String formatPrice(double price) {
        DecimalFormat df = new DecimalFormat("#,###");
        String finalPrice = df.format(price);
        return finalPrice;
    }
}
