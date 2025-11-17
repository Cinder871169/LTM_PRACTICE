/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RMI;

import java.rmi.*;

/**
 *
 * @author Admin
 */
public class RMI_Object_wAE5yFO6 {
    public static void main(String[] args) throws Exception{
        ObjectService service = (ObjectService) Naming.lookup("rmi://203.162.10.109/RMIObjectService");
        ProductX p = (ProductX) service.requestObject("B22DCCN774", "wAE5yFO6");
        int sum = 0;
        for(char c : p.getDiscountCode().toCharArray()){
            if(Character.isDigit(c)){
                sum += c - '0';
            }
        }
        p.setDiscount(sum);
        service.submitObject("B22DCCN774", "wAE5yFO6", p);
    }
}
