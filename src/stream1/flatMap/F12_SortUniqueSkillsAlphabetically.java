package stream1.flatMap;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F12_SortUniqueSkillsAlphabetically {
    public static void main(String[] args) {
        List<StaffMember> list= StaffMemberData.getStaffMembers();
        List<String> SortedUniqueSkillsAlphabetically=getSortedUniqueSkillsAlphabetically(list);
        System.out.println(SortedUniqueSkillsAlphabetically);
    }

    private static List<String> getSortedUniqueSkillsAlphabetically(List<StaffMember> list) {
        List<String> result = list.stream()
                                .flatMap(s->s.getSkills().stream())
                                .distinct()
                                .sorted()
                                .collect(Collectors.toList());
                return result;
    }
}
