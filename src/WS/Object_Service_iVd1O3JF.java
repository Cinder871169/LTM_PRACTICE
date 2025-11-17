/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package WS;

import java.util.Collections;
import java.util.List;
import vn.medianews.*;

/**
 *
 * @author Admin
 */
public class Object_Service_iVd1O3JF {
    public static int cmp(EmployeeY a, EmployeeY b) {
        return a.getStartDate().compare(b.getStartDate());
    }

    public static void main(String[] args) {
        String studentCode = "B22DCCN822";
        String qCode = "iVd1O3JF";
        ObjectService_Service service = new ObjectService_Service();
        ObjectService objectService = service.getObjectServicePort();
        List<EmployeeY> lst = objectService.requestListEmployeeY(studentCode, qCode);
        Collections.sort(lst, (a,b) -> cmp(a,b));
        objectService.submitListEmployeeY(studentCode, qCode, lst);
    }
}
