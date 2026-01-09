package lotto.service;

import lotto.domain.lotto.AnswerLotto;
import lotto.domain.lotto.BoughtLottos;
import lotto.domain.result.Result;
import lotto.dto.ResultDto;

public class Service {

    public ResultDto createResult(BoughtLottos boughtLottos, AnswerLotto answerLotto) {
        Result result = Result.from(boughtLottos, answerLotto);
        return ResultDto.from(result);
    }
}
