package lotto.domain.lotto;

import java.util.List;
import java.util.stream.IntStream;
import lotto.common.LottoException;

public record BoughtLottos(List<Lotto> lottos) {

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
}
