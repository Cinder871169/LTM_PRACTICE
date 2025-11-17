/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RMI;

import java.rmi.*;
import java.util.LinkedHashMap;
import java.util.Map;
/**
 *
 * @author Admin
 */
public class RMI_Character_BUtzl21l {
    
    public static String solve(String s){
        Map<Character, Integer> mp = new LinkedHashMap<>();
        for(char c : s.toCharArray()){
            mp.put(c, mp.getOrDefault(c, 0) + 1);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        boolean first = true;
        for(Map.Entry<Character, Integer> entry : mp.entrySet()){
            if(!first){
                sb.append(", ");
            }
            sb.append("\"").append(entry.getKey()).append("\": ").append(entry.getValue());
            first = false;
        }
        sb.append("}");
        return sb.toString();
    }
    public static void main(String[] args) throws Exception{
        CharacterService service = (CharacterService) Naming.lookup("rmi://203.162.10.109/RMICharacterService");
        String data = service.requestCharacter("B22DCCN774", "BUtzl21l");
        String res = solve(data);
        service.submitCharacter("B22DCCN774", "BUtzl21l", res);
    }
}
