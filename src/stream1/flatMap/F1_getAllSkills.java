package stream1.flatMap;

import java.text.Collator;
import java.util.List;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F1_getAllSkills {
    public static void main(String[] args) {
        List<StaffMember> list= StaffMemberData.getStaffMembers();
        List<String> AllSkills=getAllSkills(list);
        System.out.println(AllSkills);
    }
    private static List<String> getAllSkills(List<StaffMember> list){
        return list.stream().flatMap(s-> s.getSkills().stream()).toList();
    }
}
