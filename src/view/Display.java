/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import static business.Customers.cus;
import static business.Orders.ord;
import static business.SetMenus.sm;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import model.Customer;
import model.Order;
import model.SetMenu;

/**
 *
 * @author THANHSU
 */
public class Display {
    public static Display dis = new Display();
    public void displayMenu() {       
        System.out.print(
                "---------------------------------------------------------------------------------------------------------\n"
                        + "[1] Register customers.\n"
                        + "[2] Update customer information.\n"
                        + "[3] Search for customer information by name.\n"
                        + "[4] Display feast menus.\n"
                        + "[5] Place a feast order.\n"
                        + "[6] Update order information.\n"
                        + "[7] Save data to file.\n"
                        + "[8] Display customer or order lists.\n"
                        + "[Other] Quit program.\n"
                        + "---------------------------------------------------------------------------------------------------------\n"
        );
    }

    public void displayFeastMenu() {
        System.out.printf("---------------------------------------------------------------------------------------------------------\n" +
                "List of Set Menus for ordering party:\n" +
                "---------------------------------------------------------------------------------------------------------\n"
        );
        for(SetMenu s : sm.values()) {
            System.out.printf(
                    "Code       : %s\nName       : %s\nPrice      : %s Vnd\nIngredient :\n%s\n---------------------------------------------------------------------------------------------------------\n", 
                    s.getMenuId(), 
                    s.getMenuName(), 
                    sm.formatPrice(s.getPrice()), 
                    sm.formatIngredient(s.getIngredient())
            );
        }
    }
    
    public void displayOrders() {
        if (ord == null || ord.isEmpty()) {
            System.out.println("Does not have any order information.");
            return;
        }
    
        List<Order> list = new ArrayList<>(ord.values());
        list.sort(Comparator.comparing(Order::getEventDate));

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.printf(
            "---------------------------------------------------------------------------------------------------------\n"
            + "%-15s | %-12s | %-11s | %-10s | %12s | %6s | %12s\n"
            + "---------------------------------------------------------------------------------------------------------\n",
            "ID", "Event date", "Customer ID", "Set Menu",
            "Price", "Tables", "Cost"
        );

        for (Order o : list) {
            SetMenu s = sm.get(o.getMenuId());
            if (s == null) continue;

            double price = s.getPrice();
            double cost  = price * o.getNumOfTables();

            System.out.printf(
                "%-15s | %-12s | %-11s | %-10s | %12s | %6d | %12s\n",
                o.getOrderCode(),
                sdf.format(o.getEventDate()),
                o.getCustomerId(),
                o.getMenuId(),
                sm.formatPrice(price),
                o.getNumOfTables(),
                sm.formatPrice(cost)
            );
        }

        System.out.printf(
            "---------------------------------------------------------------------------------------------------------\n"
        );
    }
    
    public void displayCustomers() {
        if (cus == null || cus.isEmpty()) {
            System.out.println("Does not have any customer information.");
            return;
        }
    
        List<Customer> list = new ArrayList<>(cus.values());
        list.sort(Comparator.comparing(Customer::getName, String.CASE_INSENSITIVE_ORDER));

        System.out.printf(
            "Customers information:\n"
            + "---------------------------------------------------------------------------------------------------------\n"
            + "%-5s | %-20s | %-12s | %-25s\n"
            + "---------------------------------------------------------------------------------------------------------\n",
            "Code", "Customer Name", "Phone", "Email"
        );

        for (Customer c : list) {
            System.out.printf(
                "%-5s | %-20s | %-12s | %-25s\n",
                c.getId(),
                c.getName(),
                c.getPhone(),
                c.getEmail()
            );
        }

        System.out.printf(
            "---------------------------------------------------------------------------------------------------------\n"
        );
    }

    public void showAll() {
        this.displayCustomers();
        this.displayOrders();
    }
}