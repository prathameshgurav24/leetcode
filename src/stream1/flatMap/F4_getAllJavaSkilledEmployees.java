package stream1.flatMap;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F4_getAllJavaSkilledEmployees {
    
    public static void main(String[] args) {
         List<StaffMember> list= StaffMemberData.getStaffMembers();
        List<StaffMember> JavaSkilledEmployees=getAllJavaSkilledEmployees(list);
        System.out.println(JavaSkilledEmployees);
    }
    private static List<StaffMember> getAllJavaSkilledEmployees(List<StaffMember> list){
        //not recommended to use flatmap for this problem, filter will be feasible
        return list.stream().filter(s->s.getSkills().contains("Java")).toList();
    }
}
