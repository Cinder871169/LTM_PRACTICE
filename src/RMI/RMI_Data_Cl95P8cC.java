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
public class RMI_Data_Cl95P8cC {
    public static String solve(int n){
        int[] nums = {1, 2, 5, 10};
        int cnt = 0;
        StringBuilder sb = new StringBuilder();
        for(int i = 3; i >= 0; i--){
            while(n >= nums[i]){
                n -= nums[i];
                cnt++;
                sb.append(nums[i]).append(",");
            }
        }
        
        return cnt + "; " + sb.substring(0, sb.length() - 1);
    }
    
    public static void main(String[] args) throws Exception{
        DataService service = (DataService) Naming.lookup("rmi://203.162.10.109/RMIDataService");
        int amount = (Integer) service.requestData("B22DCCN822", "Cl95P8cC");
        String res = solve(amount);
        service.submitData("B22DCCN822", "Cl95P8cC", res);
    }
}
