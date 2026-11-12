package stream1.flatMap;

import java.util.List;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F3_CountTotalSkills {
    public static void main(String[] args) {
         List<StaffMember> list= StaffMemberData.getStaffMembers();
        Long totalSkillCount=getTotalSkillCount(list);
        System.out.println(totalSkillCount);
    }
    private static Long getTotalSkillCount(List<StaffMember> list){
        return list.stream().flatMap(s-> s.getSkills().stream()).distinct().count();
    }
}
