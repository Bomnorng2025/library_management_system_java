package co.istad.libraryManagementSystem;

import java.util.List;

public interface MemberService {
    void addMember(String name, String gender, String phoneNumber);
    List<Member> getAllMembers();
    Member findMemberById(int id);

    // Search methods
    List<Member> findMemberByName(String name);
    List<Member> findMemberByGender(String gender);
    List<Member> findMemberByPhone(String phoneNumber);

    boolean updateMember(int id, String newName, String newGender, String newPhoneNumber);
    boolean deleteMember(int id);
}