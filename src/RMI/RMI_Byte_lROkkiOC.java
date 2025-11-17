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
public class RMI_Byte_lROkkiOC {
    public static byte[] xor(byte[] data, byte[] key){
        byte[] res = new byte[data.length];
        for(int i = 0; i < data.length; i++){
            res[i] = (byte) (data[i] ^ key[i % key.length]);
        }
        return res;
    }
    
    public static void main(String[] args) throws Exception{
        ByteService service = (ByteService) Naming.lookup("rmi://203.162.10.109/RMIByteService");
        byte[] data = service.requestData("B22DCCN798", "lROkkiOC");
        String keyStr = "PTIT";
        byte[] key = keyStr.getBytes();
        
        byte[] res = xor(data, key);
        service.submitData("B22DCCN798", "lROkkiOC", res);
    }
}
