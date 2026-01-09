package lotto.domain.result;

import java.util.List;
import java.util.stream.IntStream;
import lotto.domain.lotto.AnswerLotto;
import lotto.domain.lotto.BoughtLottos;

public record Result(List<Integer> prizeCount, int price) {

    static final int FIRST = 2_000_000_000;
    static final int SECOND = 30_000_000;
    static final int THIRD = 1_500_000;
    static final int FOURTH = 50_000;
    static final int FIFTH = 5_000;

    public static Result from(BoughtLottos boughtLottos, AnswerLotto answerLotto) {
        List<Integer> prizeCount = boughtLottos.countPrize(answerLotto);
        int price = boughtLottos.lottoPrice();

        return new Result(prizeCount, price);
    }

    static final List<Integer> PRIZE = List.of(FIRST, SECOND, THIRD, FOURTH, FIFTH);

    public double prizeRate() {
        int totalPrize = IntStream.range(0, 5)
                .map(i -> PRIZE.get(i) * prizeCount.get(i))
                .sum();
        return ((double) totalPrize / (double) price) * 100;
    }

}
