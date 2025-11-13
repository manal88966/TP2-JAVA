import java.util.*;

public class Member {
    
    private String name;
    private Email email;
    private Date membershipDate;

    public Member(String name, Email email, Date membershipDate) {
        this.name = name;
        this.email = email;
        this.membershipDate = membershipDate;
    }

    public String getName() {
        return name;
    }

    public Email getEmail() {
        return email;
    }

    public Date getMembershipDate() {
        return membershipDate;
    }

    @Override
    public String toString() {
        return "Member{" +
                "name='" + name + '\'' +
                ", email=" + email +
                ", membershipDate=" + membershipDate +
                '}';
    }







}
