package lotto.domain.lotto;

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
}
