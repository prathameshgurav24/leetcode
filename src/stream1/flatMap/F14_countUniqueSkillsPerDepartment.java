package stream1.flatMap;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F14_countUniqueSkillsPerDepartment {
    public static void main(String[] args) {
        List<StaffMember> list = StaffMemberData.getStaffMembers();
        Map<String, Long> uniqueSkillsPerDepartmen = getUniqueSkillsPerDepartment(list);
        System.out.println(uniqueSkillsPerDepartmen);
    }

    private static Map<String, Long> getUniqueSkillsPerDepartment(List<StaffMember> list) {
        Map<String, Long> result = list.stream()
                .collect(Collectors.groupingBy(StaffMember::getDepartment,
                        Collectors.flatMapping(s -> s.getSkills().stream(),
                                Collectors.collectingAndThen(Collectors.toSet(), s -> (long) s.size()))))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,(s1,s2)->s1,LinkedHashMap::new));

        return result;
    }
}
