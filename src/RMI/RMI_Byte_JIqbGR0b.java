/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RMI;

import java.rmi.*;
import java.util.*;

/**
 *
 * @author Admin
 */
public class RMI_Byte_JIqbGR0b {
    public static void main(String[] args) throws Exception{
        ByteService service = (ByteService) Naming.lookup("rmi://203.162.10.109/RMIByteService");
        byte[] data = service.requestData("B22DCCN762", "JIqbGR0b");
        
        List<Byte> evenList = new ArrayList<>();
        List<Byte> oddList = new ArrayList<>();
        
        for(byte b : data){
            if((b & 1) == 0){
                evenList.add(b);
            } else{
                oddList.add(b);
            }
        }
        
        byte[] res = new byte[data.length];
        int idx = 0;
        
        for(byte b : evenList) res[idx++] = b;
        for(byte b : oddList) res[idx++] = b;
        
        service.submitData("B22DCCN762", "JIqbGR0b", res);
    }
}
