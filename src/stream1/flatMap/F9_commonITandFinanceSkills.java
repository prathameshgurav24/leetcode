package stream1.flatMap;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F9_commonITandFinanceSkills {
    public static void main(String[] args) {
        List<StaffMember> list= StaffMemberData.getStaffMembers();
        Set<String> uniqueITemployeeSkills=getITandFinanceComonSkills(list);
        System.out.println(uniqueITemployeeSkills);
    }

    private static Set<String> getITandFinanceComonSkills(List<StaffMember> list) {
        
        Set<String> itSkills = list
            .stream()
            .filter(s->s.getDepartment().equals("IT"))
            .flatMap(s->s.getSkills().stream())
            .collect(Collectors.toSet());

        Set<String> financeSkills = list
            .stream()
            .filter(s->s.getDepartment().equals("Finance"))
            .flatMap(s->s.getSkills().stream())
            .collect(Collectors.toSet());

            // Retain only the ones present in financeSkills 
            // (Returns boolean, but modifies itSkills in-place)
            itSkills.retainAll(financeSkills);
            return itSkills;
    }


}
