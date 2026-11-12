package stream1.flatMap;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Optional;
import java.util.Set;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F8_uniqueITemployeeSkills {
    public static void main(String[] args) {
        List<StaffMember> list= StaffMemberData.getStaffMembers();
        Set<String> uniqueITemployeeSkills=getUniqueITemployeeSkills(list);
        System.out.println(uniqueITemployeeSkills);
    }

    private static Set<String> getUniqueITemployeeSkills(List<StaffMember> list) {
        Set<String> result = list
                .stream()
                .filter(s->s.getDepartment().equals("IT"))
                .flatMap(s->s.getSkills().stream())
                .collect(Collectors.toSet());
        return result;
    }
}
