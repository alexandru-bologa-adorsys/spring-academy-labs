package academy.data.lab2;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

/** A registered member of the shop, with a generated id. */
@Entity
public class Member {

    @Id
    @GeneratedValue
    private Long id;

    private String email;

    protected Member() {
    }

    public Member(String email) {
        this.email = email;
    }

    public Long getId() { return id; }

    public String getEmail() { return email; }

    public void changeEmail(String email) { this.email = email; }
}
