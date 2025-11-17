/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package WS;

import java.util.*;
import vn.medianews.*;

/**
 *
 * @author Admin
 */
public class Data_Service_e3iHG6Wh {
    public static void main(String[] args) throws Exception{
        String studentCode = "B22DCCN798";
        String qCode = "e3iHG6Wh";
        DataService_Service service = new DataService_Service();
        DataService dataService = service.getDataServicePort();
        List<Integer> lst = dataService.getData(studentCode, qCode);
        List<String> res = new ArrayList<>();
        for(Integer n : lst){
            res.add(Integer.toBinaryString(n));
        }
        dataService.submitDataStringArray(studentCode, qCode, res);
    }
}
