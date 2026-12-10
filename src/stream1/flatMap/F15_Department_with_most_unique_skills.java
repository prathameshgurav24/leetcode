package stream1.flatMap;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F15_Department_with_most_unique_skills {
    public static void main(String[] args) {
        List<StaffMember> list = StaffMemberData.getStaffMembers();
        Optional<Map.Entry<String, Long>> Department_with_most_unique_skills = getDepartment_with_most_unique_skills(list);
        System.out.println(Department_with_most_unique_skills);
    }

    private static Optional<Map.Entry<String, Long>> getDepartment_with_most_unique_skills(List<StaffMember> list) {
        Optional<Map.Entry<String, Long>> result = list.stream()
                                                        .collect(Collectors.groupingBy(StaffMember::getDepartment,
                                                            Collectors.flatMapping(s->s.getSkills().stream(),
                                                        Collectors.collectingAndThen(s->s, null))
                                                        ))
        throw new UnsupportedOperationException("Unimplemented method 'getDepartment_with_most_unique_skills'");
    }
}
