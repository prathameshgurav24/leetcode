package stream1.filter;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import stream1.StaffMember;
import stream1.StaffMemberData;

//Find all active staff members.
public class F1_activeStaffMembers {
    public static void main(String[] args) {
        List<StaffMember> list= StaffMemberData.getStaffMembers();
        List<StaffMember> activStaffMembers=getActiveStaffMembers(list);
        activStaffMembers.stream().forEach(System.out::println);
    }

    private static List<StaffMember> getActiveStaffMembers(List<StaffMember> list){
        List<StaffMember> activStaffMembers=list.stream().filter(s->s.isActive()).collect(Collectors.toList());
        return activStaffMembers;
    }
}
