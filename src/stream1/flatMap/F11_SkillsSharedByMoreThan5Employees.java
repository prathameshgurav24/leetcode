package stream1.flatMap;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F11_SkillsSharedByMoreThan5Employees {
    public static void main(String[] args) {
        List<StaffMember> list = StaffMemberData.getStaffMembers();
        Set<String> skillsSharedByMoreThan5Employees = getSkillsSharedByMoreThan5Employees(list);
        System.out.println(skillsSharedByMoreThan5Employees);
    }

    private static Set<String> getSkillsSharedByMoreThan5Employees(List<StaffMember> list) {
        Set<String> result = list.stream()
                            .flatMap(s->s.getSkills().stream())
                            .collect(Collectors.groupingBy(Skill->Skill,Collectors.counting()))
                            .entrySet().stream()
                            .filter(entry -> entry.getValue()>5)
                            .map(Map.Entry::getKey)
                            .collect(Collectors.toSet());

        return result;
    }
}
