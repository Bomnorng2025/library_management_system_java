package co.istad.libraryManagementSystem;

import java.util.List;
import java.util.Optional;

public class MemberServiceImpl implements MemberService {

    private final MemberDatabase memberDatabase;

    public MemberServiceImpl() {
        this.memberDatabase = new MemberDatabase();
    }

    @Override
    public void addMember(String name, String gender, String phoneNumber) {
        Member newMember = new Member(name, gender, phoneNumber);
        memberDatabase.addMember(newMember);
    }

    @Override
    public List<Member> getAllMembers() {
        return memberDatabase.getMembers();
    }

    @Override
    public Member findMemberById(int id) {
        return memberDatabase.getMembers().stream()
                .filter(member -> member.getId() == id)
                .findFirst().orElse(null);
    }

    @Override
    public List<Member> findMemberByName(String name) {
        return memberDatabase.getMembers().stream()
                .filter(member -> member.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    @Override
    public List<Member> findMemberByGender(String gender) {
        return memberDatabase.getMembers().stream()
                .filter(member -> member.getGender().equalsIgnoreCase(gender))
                .toList();
    }

    @Override
    public List<Member> findMemberByPhone(String phoneNumber) {
        return memberDatabase.getMembers().stream()
                .filter(member -> member.getPhoneNumber() != null && member.getPhoneNumber().equals(phoneNumber))
                .toList();
    }

    @Override
    public boolean updateMember(int id, String newName, String newGender, String newPhoneNumber) {
        Optional<Member> memberOpt = memberDatabase.getMembers().stream()
                .filter(member -> member.getId() == id)
                .findFirst();

        if (memberOpt.isPresent()) {
            Member member = memberOpt.get();
            // update if the new value is not null
            if (newName != null) member.setName(newName);
            if (newGender != null) member.setGender(newGender);
            if (newPhoneNumber != null) member.setPhoneNumber(newPhoneNumber);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteMember(int id) {
        return memberDatabase.getMembers().removeIf(member -> member.getId() == id);
    }
}