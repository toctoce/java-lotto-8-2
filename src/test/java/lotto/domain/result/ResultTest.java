package lotto.domain.result;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class ResultTest {

    @Test
    void prizeRate() {
        Result result1 = new Result(List.of(0, 0, 0, 0, 1), 5000);
        Result result2 = new Result(List.of(0, 0, 0, 0, 1), 8000);
        Result result3 = new Result(List.of(0, 0, 0, 1, 1), 10000);
        Result result4 = new Result(List.of(0, 0, 1, 0, 0), 10000);
        Result result5 = new Result(List.of(0, 1, 0, 0, 0), 10000);
        Result result6 = new Result(List.of(1, 0, 0, 0, 0), 10000);

        Assertions.assertThat(result1.prizeRate()).isEqualTo(100d);
        Assertions.assertThat(result2.prizeRate()).isEqualTo(62.5d);
        Assertions.assertThat(result3.prizeRate()).isEqualTo(550d);
        Assertions.assertThat(result4.prizeRate()).isEqualTo(15000d);
        Assertions.assertThat(result5.prizeRate()).isEqualTo(300000d);
        Assertions.assertThat(result6.prizeRate()).isEqualTo(20000000d);
    }
}