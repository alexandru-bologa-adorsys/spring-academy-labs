package academy.data.lab2;

import org.springframework.stereotype.Service;

@Service
public class MemberService {

    private final MemberRepository members;

    public MemberService(MemberRepository members) {
        this.members = members;
    }

    /**
     * TODO 1: The new email is never stored. The author expected dirty checking to save it, as it does elsewhere.
     *         Why doesn't it here? Fix it without calling save().
     */
    public void changeEmail(long memberId, String newEmail) {
        Member member = members.findById(memberId).orElseThrow();
        member.changeEmail(newEmail);
    }
}
