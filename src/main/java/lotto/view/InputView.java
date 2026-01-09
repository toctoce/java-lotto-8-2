package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.lotto.AnswerLotto;
import lotto.domain.lotto.BoughtLottos;
import lotto.domain.lotto.Lotto;

public class InputView {

    public String read() {
        return Console.readLine();
    }

    public BoughtLottos readPrice() {
        return BoughtLottos.from(read());
    }

    public Lotto readLotto() {
        return Lotto.from(read());
    }

    public AnswerLotto readBonusNumber(Lotto lotto) {
        return new AnswerLotto(lotto, Integer.parseInt(read()));
    }

}
