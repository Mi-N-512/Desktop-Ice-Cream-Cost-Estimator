/* question 2 Contributor
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package icecream;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class IceCream {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        double quantice = 0.0;
        double pricelit = 0.0;
        String pricelitstr = "";
        String quanticestr = "";
       double volume=0.0;
       double voll = 0.0;
       double cones = 0.0;
       int boxes = 0;
       double totalcost = 0.0;
       double cost = 0.0;
       double finalcost = 0.0;
       double actualcost = 0.0;
        
    quanticestr = JOptionPane.showInputDialog("Enter the ice cream purchased in liters");
     pricelitstr= JOptionPane.showInputDialog("enter the price per liter for ice cream");   
       quantice = Double.parseDouble(quanticestr);
        pricelit = Double.parseDouble(pricelitstr);
        volume = 2.0/3.0*3.14* Math.pow(0.025, 3)+ 1.0/3.0*3.14* Math.pow(0.0025,2)*0.15;
        voll = volume/0.001;
        
        cones = quantice/voll;
        boxes = (int)(cones/24) + 1;
        totalcost = quantice*pricelit + boxes * 30.0;
        cost = totalcost/cones;
        finalcost = cost*1.2; //finalcost = cost +20.0/100.0*cost;
        actualcost = (Math.round(finalcost*100)/100.0);
        
        System.out.println("The number of cones that can be filled is " + cones);
        System.out.println("The number of boxes of cones to purchase is" + boxes);
        System.out.println("The total cost is" + totalcost);
        System.out.println("the price of ecah cones must be R" +actualcost );
        
        
        
        
        
        
        
        
    }
    
}
