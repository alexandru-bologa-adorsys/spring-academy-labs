package academy.testing.lab1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;

/** The simplest possible web slice: a controller without dependencies. If this can't start, nothing can. */
@WebMvcTest(PingController.class)
class PingControllerTest {

    @Autowired MockMvcTester mvc;

    @Test
    @DisplayName("TODO 1: the web slice starts")
    void ping() {
        assertThat(mvc.get().uri("/ping")).hasStatus(HttpStatus.OK).hasBodyTextEqualTo("pong");
    }
}
