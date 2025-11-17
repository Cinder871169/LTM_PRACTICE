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
public class RMI_Object_bVgiVBB5 {
    public static void main(String[] args) throws Exception{
        ObjectService service = (ObjectService) Naming.lookup("rmi://203.162.10.109/RMIObjectService");
        Product p = (Product) service.requestObject("B22DCCN798", "bVgiVBB5");
        p.setCode(p.getCode().toUpperCase());
        p.setExportPrice(p.getImportPrice()*1.2);
        service.submitObject("B22DCCN798", "bVgiVBB5", p);
    }
}
