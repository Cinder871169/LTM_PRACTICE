/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package WS;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import vn.medianews.*;

/**
 *
 * @author Admin
 */
public class Character_Service_dpyDbKCt {
    
    public static int countVowels(String s){
        int cnt = 0;
        String vowels = "ueoaiUEOAI";
        for(char c : s.toCharArray()){
            if(vowels.indexOf(c) != -1){
                cnt++;
            }
        }
        return cnt;
    }
    
    public static Map<Integer,String> solve(List<String> words){
        Map<Integer, List<String>> mp = new TreeMap<>();
        
        for(String word : words){
            int cnt = countVowels(word);
            mp.putIfAbsent(cnt, new ArrayList<>());
            mp.get(cnt).add(word);
        }
        Map<Integer, String> res = new LinkedHashMap<>();
        for(Map.Entry<Integer, List<String>> entry : mp.entrySet()){
            Collections.sort(entry.getValue());
            String group = String.join(", ", entry.getValue());
            res.put(entry.getKey(), group);
        }
        return res;
    }
    
    public static void main(String[] args) throws Exception{
        String studentCode = "B22DCCN822";
        String qCode = "dpyDbKCt";
        CharacterService_Service service = new CharacterService_Service();
        CharacterService characterService = service.getCharacterServicePort();
        
        List<String> data = characterService.requestStringArray(studentCode, qCode);
        Map<Integer, String> mp = solve(data);
        
        List<String> ans = new ArrayList<>(mp.values());
        characterService.submitCharacterStringArray("B22DCCN822", "dpyDbKCt", ans);
    }
}
