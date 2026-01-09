package lotto.domain.lotto;

import java.util.HashSet;
import lotto.common.LottoException;

public record AnswerLotto(Lotto lotto, int bonusNumber) {

    public AnswerLotto(Lotto lotto, int bonusNumber) {
        validate(lotto, bonusNumber);
        this.lotto = lotto;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto lotto, int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new LottoException("[ERROR] 로또 번호는 1 ~ 45여야 합니다.");
        }

        if (lotto.contains(bonusNumber)) {
            throw new LottoException("[ERROR] 보너스 번호가 로또 번호와 겹칩니다.");
        }
    }

    public int calculatePrize(Lotto compareLotto) {
        HashSet<Integer> lottoNumbers = new HashSet<>(lotto.getNumbers());
        HashSet<Integer> compareLottoNumbers = new HashSet<>(compareLotto.getNumbers());

        HashSet<Integer> intersection = new HashSet<>(lottoNumbers);
        intersection.retainAll(compareLottoNumbers);
        int matchCount = intersection.size();

        if (matchCount == 6) {
            return 1;
        }
        if (matchCount == 5) {
            if (compareLotto.contains(bonusNumber)) {
                return 2;
            }
            return 3;
        }
        if (matchCount == 4) {
            return 4;
        }
        if (matchCount == 3) {
            return 5;
        }
        return 0;
    }
}
