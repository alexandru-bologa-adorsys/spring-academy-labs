package academy.data.lab2;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Solution (TODO 1): without a transaction around the method, findById runs in its own short transaction, the
 * persistence context closes when it returns, and the member is detached. Changes to a detached entity are not
 * tracked. With @Transactional the member stays managed until commit, and dirty checking flushes an UPDATE.
 */
@Service
public class MemberService {

    private final MemberRepository members;

    public MemberService(MemberRepository members) {
        this.members = members;
    }

    @Transactional
    public void changeEmail(long memberId, String newEmail) {
        Member member = members.findById(memberId).orElseThrow();
        member.changeEmail(newEmail);
    }
}
