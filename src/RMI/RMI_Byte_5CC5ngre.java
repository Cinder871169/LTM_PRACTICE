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
public class RMI_Byte_5CC5ngre {
    public static byte[] caesarEncode(byte[] data){
        int shift = data.length;
        byte[] encode = new byte[data.length];
        for(int i = 0; i < data.length; i++){
            encode[i] = (byte) (data[i] + shift);
        }
        return encode;
    }
    
    public static void main(String[] args) throws Exception{
        ByteService service = (ByteService) Naming.lookup("rmi://203.162.10.109/RMIByteService");
        byte[] data = service.requestData("B22DCCN774", "5CC5ngre");
        byte[] res = caesarEncode(data);
        service.submitData("B22DCCN774", "5CC5ngre", res);
    }
}
