package stream1.flatMap;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F13_FindTop_3_PopularSkills {
    public static void main(String[] args) {
        List<StaffMember> list= StaffMemberData.getStaffMembers();
        List<Map.Entry<String, Long>> Top_3_PopularSkills=getTop_3_PopularSkills(list);
        System.out.println(Top_3_PopularSkills);
    }

    private static List<Entry<String, Long>> getTop_3_PopularSkills(List<StaffMember> list) {
        List<Entry<String, Long>> result = list.stream()
                                                .flatMap(s->s.getSkills().stream())
                                                .collect(Collectors.groupingBy(Skills->Skills,Collectors.counting()))
                                                .entrySet().stream()
                                                .sorted(Map.Entry.<String,Long>comparingByValue().reversed())
                                                .limit(3)
                                                .toList();
                return result;
    }
}
