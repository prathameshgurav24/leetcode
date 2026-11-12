package stream1.map;

import java.util.List;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class M2_getAllEmployeesSalary {
    public static void main(String[] args) {
        List<StaffMember> list= StaffMemberData.getStaffMembers();
        List<Double> AllEmployeesSalary=getAllEmployeesSalary(list);
        System.out.println(AllEmployeesSalary);
    }

    private static List<Double> getAllEmployeesSalary(List<StaffMember> list){
        Double total=list.stream().mapToDouble(StaffMember::getSalary).sum();
        System.out.println("total : "+total);
        return list.stream().map(s -> s.getSalary()).toList();
    }
}
