/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package WS;

import java.util.Arrays;
import java.util.List;
import vn.medianews.*;

/**
 *
 * @author Admin
 */
public class Character_Service_ccIzjH9h {
    
    public static String toPascal(String[] parts){
        StringBuilder sb = new StringBuilder();
        for(String w : parts){
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
        }
        return sb.toString();
    }
    
    public static String toCamelCase(String[] parts){
        StringBuilder sb = new StringBuilder(parts[0]);
        for(int i = 1; i < parts.length; i++){
            String w = parts[i];
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
        }
        return sb.toString();
    }
    
    public static String toSnakeCase(String[] parts){
        return String.join("_", parts);
    }
    
    public static void main(String[] args) throws Exception{
        String studentCode = "B22DCCN774";
        String qCode = "ccIzjH9h";
        CharacterService_Service service = new CharacterService_Service();
        CharacterService characterService = service.getCharacterServicePort();
        
        String data = characterService.requestString(studentCode, qCode);
        String[] words = data.toLowerCase().split("[ _+]");
        List<String> res = Arrays.asList(toPascal(words), toCamelCase(words), toSnakeCase(words));
        characterService.submitCharacterStringArray(studentCode, qCode, res);
        
    }
}
