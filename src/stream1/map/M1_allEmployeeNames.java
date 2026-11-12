package stream1.map;

import java.util.List;
import java.util.stream.Stream;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class M1_allEmployeeNames {
    public static void main(String[] args) {
        List<StaffMember> list= StaffMemberData.getStaffMembers();
        List<String> AllEmployeeNames=getAllEmployeeNames(list);
        System.out.println(AllEmployeeNames);
    }

    private static List<String> getAllEmployeeNames(List<StaffMember> list){
        return list.stream().map(s -> s.getName()).toList();
    }
}
