package lotto.domain.lotto;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class AnswerLottoTest {

    @Test
    void calculatePrize() {
        AnswerLotto answerLotto = new AnswerLotto(Lotto.from("1,2,3,4,5,6"), 7);
        Assertions.assertThat(answerLotto.calculatePrize(Lotto.from("1,2,3,4,5,6"))).isEqualTo(1);
        Assertions.assertThat(answerLotto.calculatePrize(Lotto.from("1,2,3,4,5,7"))).isEqualTo(2);
        Assertions.assertThat(answerLotto.calculatePrize(Lotto.from("1,2,3,4,5,8"))).isEqualTo(3);
        Assertions.assertThat(answerLotto.calculatePrize(Lotto.from("1,2,3,4,8,9"))).isEqualTo(4);
        Assertions.assertThat(answerLotto.calculatePrize(Lotto.from("1,2,3,8,9,10"))).isEqualTo(5);
        Assertions.assertThat(answerLotto.calculatePrize(Lotto.from("1,2,8,9,10,11"))).isEqualTo(0);
        Assertions.assertThat(answerLotto.calculatePrize(Lotto.from("1,8,9,10,11,12"))).isEqualTo(0);
    }
}