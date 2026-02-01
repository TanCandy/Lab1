/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispatcher;

import business.Customers;
import business.Orders;
import business.SetMenus;
import tool.Acceptable;
import tool.Inputter;
import view.Display;

/**
 *
 * @author PC
 */
public class Main {
    public static void main(String[] args) {
        int option = 0;
        Customers.cus.loadFromFile("./src/data/customers.dat");
        SetMenus.sm.loadFromFile("./src/data/FeastMenu.csv");
        Orders.ord.loadFromFile("./src/data/feast_order_list.dat");
        do {
            Display.dis.displayMenu();
            option = Integer.parseInt(Inputter.input.inputAndLoop("Enter your option: ", Acceptable.OPTION_VALID, 0));
            switch(option) {
                case 1:
                    Customers.cus.addNewCustomer();
                    break;
                case 2:
                    Customers.cus.updateCustomer();
                    break;   
                case 3:
                    Customers.cus.searchCustomerByName();
                    break;
                case 4:
                    Display.dis.displayFeastMenu();
                    break;
                case 5:
                    Orders.ord.placeNewOrder();
                    break;
                case 6:
                    Orders.ord.updateOrder();
                    break;
                case 7:
                    Customers.cus.saveToFile("./src/data/customers.dat");
                    Orders.ord.saveToFile("./src/data/feast_order_list.dat");
                    break;
                case 8:
                    Display.dis.showAll();
                    break;
                case 9:
                    System.exit(0);
                    break;
            }
        } while(option>0&&option<=10);
    }
}
