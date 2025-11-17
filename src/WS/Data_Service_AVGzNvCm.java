/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package WS;

import java.util.ArrayList;
import java.util.List;
import vn.medianews.*;

/**
 *
 * @author Admin
 */
public class Data_Service_AVGzNvCm {
    
    public static String convertNumbers(int n){
        String octal = Integer.toOctalString(n);
        String hex = Integer.toHexString(n).toUpperCase();
        return octal + "|" + hex;
    }
    public static void main(String[] args) throws Exception{
        String studentCode = "B22DCCN822";
        String qCode = "AVGzNvCm";
        DataService_Service service = new DataService_Service();
        DataService dataService = service.getDataServicePort();
        
        List<Integer> data = dataService.getData(studentCode, qCode);
        List<String> ans = new ArrayList<>();
        for(int n : data){
            ans.add(convertNumbers(n));
        }
        dataService.submitDataStringArray(studentCode, qCode, ans);
    }
}
