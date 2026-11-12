package stream1.filter;

import java.util.List;

import stream1.StaffMember;
import stream1.StaffMemberData;

public class F2_EarningMoreThan70k {
    public static void main(String[] args) {
        List<StaffMember> list= StaffMemberData.getStaffMembers();
        List<StaffMember> StaffEarningMoreThan70K=getStaffEarningMoreThan70K(list);
        StaffEarningMoreThan70K.stream().forEach(System.out::println);
    }

    private static List<StaffMember> getStaffEarningMoreThan70K(List<StaffMember> list){
        List<StaffMember> StaffEarningMoreThan70K=list.stream().
            filter(s->s.getSalary()>70000).toList();
            return StaffEarningMoreThan70K;
    }
}
