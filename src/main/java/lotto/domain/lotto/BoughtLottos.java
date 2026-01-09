package lotto.domain.lotto;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import lotto.common.LottoException;

public record BoughtLottos(List<Lotto> lottos) {

    public static BoughtLottos from(String input) {
        validate(input);
        return BoughtLottos.from(Integer.parseInt(input));
    }

    private static void validate(String input) {
        if (!input.matches("^[0-9]+$")) {
            throw new LottoException("올바르지 않은 형식입니다.");
        }
    }

    public static BoughtLottos from(int price) {
        validate(price);

        List<Lotto> lottos = IntStream.range(0, price / 1000)
                .mapToObj(i -> Lotto.randomGenerate())
                .toList();

        return new BoughtLottos(lottos);
    }

    private static void validate(int price) {
        if (price % 1000 != 0) {
            throw new LottoException("1000원 단위로 지불할 수 있습니다.");
        }
    }

    public List<Integer> countPrize(AnswerLotto answerLotto) {
        List<Integer> prizeHistory = Arrays.asList(new Integer[]{0, 0, 0, 0, 0});

        for (Lotto lotto : lottos) {
            int prize = answerLotto.calculatePrize(lotto);
            if (prize == 0) {
                continue;
            }
            int index = prize - 1;
            prizeHistory.set(index, prizeHistory.get(index) + 1);
        }
        return prizeHistory;
    }

    public int lottoPrice() {
        return lottos.size() * 1000;
    }

    public int size() {
        return lottos.size();
    }
}
