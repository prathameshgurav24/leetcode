package stream1.flatMap;

import java.text.Collator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F2_getUniqueSkills {
    public static void main(String[] args) {
        List<StaffMember> list= StaffMemberData.getStaffMembers();
        List<String> uniqueSkills=getUniqueSkills(list);
        System.out.println(uniqueSkills);
    }
    private static List<String> getUniqueSkills(List<StaffMember> list){
        return list.stream().flatMap(s-> s.getSkills().stream()).distinct().toList();
    }
}
