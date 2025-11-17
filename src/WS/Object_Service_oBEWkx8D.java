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
public class Object_Service_oBEWkx8D {
    public static void main(String[] args) throws Exception{
        String studentCode = "B22DCCN774";
        String qCode = "oBEWkx8D";
        ObjectService_Service service = new ObjectService_Service();
        ObjectService objectService = service.getObjectServicePort();
        List<Student> lst = objectService.requestListStudent(studentCode, qCode);
        List<Student> res = new ArrayList<>();
        for(Student s : lst){
            if(s.getScore() < 5 || s.getScore() >= 8){
                res.add(s);
            }
        }
        objectService.submitListStudent(studentCode, qCode, res);
    }
}
