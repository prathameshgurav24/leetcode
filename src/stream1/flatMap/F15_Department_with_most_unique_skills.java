package stream1.flatMap;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F15_Department_with_most_unique_skills {
    public static void main(String[] args) {
        List<StaffMember> list = StaffMemberData.getStaffMembers();
        Optional<Map.Entry<String, Long>> Department_with_most_unique_skills = getDepartment_with_most_unique_skills(list);
        System.out.println(Department_with_most_unique_skills);
    }

    private static Optional<Map.Entry<String, Long>> getDepartment_with_most_unique_skills(List<StaffMember> list) {
        
        throw new UnsupportedOperationException("Unimplemented method 'getDepartment_with_most_unique_skills'");
    }
}
