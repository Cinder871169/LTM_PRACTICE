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
public class RMI_Object_nECXDuN3 {
    public static String getDayMonth(String date){
        String[] parts = date.split("-");
        return parts[2] + parts[1];
    }
    
    public static void main(String[] args) throws Exception{
        ObjectService service = (ObjectService) Naming.lookup("rmi://203.162.10.109/RMIObjectService");
        Order o = (Order) service.requestObject("B22DCCN822", "nECXDuN3");
        String orderCode = o.getShippingType().substring(0,2).toUpperCase() + o.getCustomerCode().substring(o.getCustomerCode().length() - 3) + getDayMonth(o.getOrderDate());
        o.setOrderCode(orderCode);
        service.submitObject("B22DCCN822", "nECXDuN3", o);
    }
}
