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
public class RMI_Data_B1FIXXUn {
    public static void nextPermutation(ArrayList<Integer> lst){
        int n = lst.size();
        int i = n - 2;
        while(i >= 0 && lst.get(i) >= lst.get(i+1)){
            i--;
        }
        if(i < 0){
            Collections.sort(lst);
            return;
        }
        
        int j = n - 1;
        while(lst.get(j) <= lst.get(i)){
            j--;
        }
        Collections.swap(lst, i, j);
    }
    
    public static void main(String[] args) throws Exception{
        DataService service = (DataService) Naming.lookup("rmi://203.162.10.109/RMIDataService");
        String data = (String) service.requestData("B22DCCN762", "B1FIXXUn");
        String[] parts = data.split(",\\s+");
        ArrayList<Integer> nums = new ArrayList();
        for(String s : parts){
            nums.add(Integer.parseInt(s));
        }
        nextPermutation(nums);
        
        StringBuilder sb = new StringBuilder();
        for(int x : nums){
            sb.append(x).append(",");
        }
        sb.deleteCharAt(sb.length() - 1);
        String res = sb.toString();
        service.submitData("B22DCCN762", "B1FIXXUn", res);
    }
}
