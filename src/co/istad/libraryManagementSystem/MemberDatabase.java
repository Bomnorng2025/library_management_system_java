package co.istad.libraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class MemberDatabase {
    private List<Member> members;

    public MemberDatabase() {
        members = new ArrayList<>();

        // Reset ID counter for predictable initial data
        Member.nextId = 1;

        Member member1 = new Member();
        member1.setId(1);
        member1.setName("kola");
        member1.setGender("Male");
        member1.setPhoneNumber("012345678");

        Member member2 = new Member();
        member2.setId(2);
        member2.setName("Sokha");
        member2.setGender("Female");
        member2.setPhoneNumber("0987654321");

        Member.nextId = 3;
        // Ensure next new member starts at ID 3

        members.add(member1);
        members.add(member2);
    }

    public List<Member> getMembers() {
        return members;
    }

    public void addMember(Member member) {
        members.add(member);
    }
}