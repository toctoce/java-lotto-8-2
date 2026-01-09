package lotto.domain.lotto;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class BoughtLottosTest {

    @Test
    void countPrize() {

        List<Lotto> lottos = List.of(Lotto.from("1,2,3,4,5,6"), Lotto.from("3,4,5,6,7,8"));
        BoughtLottos boughtLottos = new BoughtLottos(lottos);

        AnswerLotto answerLotto1 = new AnswerLotto(Lotto.from("1,2,3,4,5,6"), 7);
        AnswerLotto answerLotto2 = new AnswerLotto(Lotto.from("1,2,3,4,5,7"), 6);
        AnswerLotto answerLotto3 = new AnswerLotto(Lotto.from("3,4,5,6,7,45"), 44);

        Assertions.assertThat(boughtLottos.countPrize(answerLotto1)).isEqualTo(List.of(1, 0, 0, 1, 0));
        Assertions.assertThat(boughtLottos.countPrize(answerLotto2)).isEqualTo(List.of(0, 1, 0, 1, 0));
        Assertions.assertThat(boughtLottos.countPrize(answerLotto3)).isEqualTo(List.of(0, 0, 1, 1, 0));
    }
}