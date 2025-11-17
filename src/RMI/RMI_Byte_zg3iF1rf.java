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
public class RMI_Byte_zg3iF1rf {
    public static String bytesToHex(byte[] data){
        StringBuilder sb = new StringBuilder();
        for(byte b : data){
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
    
    public static void main(String[] args) throws Exception{
        ByteService service = (ByteService) Naming.lookup("rmi://203.162.10.109/RMIByteService");
        byte[] data = service.requestData("B22DCCN822", "zg3iF1rf");
        
        String hex = bytesToHex(data);
        byte[] ans = hex.getBytes();
        service.submitData("B22DCCN822", "zg3iF1rf", ans);
    }
}
