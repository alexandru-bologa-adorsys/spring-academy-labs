package academy.testing.lab3;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SignupService {

    private final MemberRepository members;
    private final ApplicationEventPublisher events;

    public SignupService(MemberRepository members, ApplicationEventPublisher events) {
        this.members = members;
        this.events = events;
    }

    @Transactional
    public Member signup(String email) {
        Member member = members.save(new Member(email));
        events.publishEvent(new MemberSignedUp(email));
        return member;
    }
}
