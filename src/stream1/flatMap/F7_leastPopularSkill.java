package stream1.flatMap;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F7_leastPopularSkill {
    public static void main(String[] args) {
        List<StaffMember> list= StaffMemberData.getStaffMembers();
        Optional<Map.Entry<String, Long>> mostPopularSkill=getMostPopularSkill(list);
        System.out.println(mostPopularSkill);
    }
    private static Optional<Map.Entry<String, Long>> getMostPopularSkill(List<StaffMember> list){
        //not recommended to use flatmap for this problem, filter will be feasible
        Optional <Map.Entry<String,Long>> result = list
                .stream()
                .flatMap(s-> s.getSkills().stream())
                .collect(Collectors.groupingBy(skill->skill,Collectors.counting()))
                .entrySet().stream()
                .min(Map.Entry.comparingByValue());
            return result;
    }
}
