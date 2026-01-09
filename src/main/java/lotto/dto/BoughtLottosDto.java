package lotto.dto;

import java.util.List;
import lotto.domain.lotto.BoughtLottos;
import lotto.domain.lotto.Lotto;

public record BoughtLottosDto(String content) {

    public static BoughtLottosDto from(BoughtLottos boughtLottos) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%d개를 구매했습니다.\n", boughtLottos.size()));

        List<Lotto> lottos = boughtLottos.lottos();
        for (Lotto lotto : lottos) {
            sb.append(lotto.toString() + "\n");
        }

        return new BoughtLottosDto(sb.toString());
    }
}
