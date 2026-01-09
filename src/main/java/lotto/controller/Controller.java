package lotto.controller;


import lotto.common.LottoException;
import lotto.domain.lotto.AnswerLotto;
import lotto.domain.lotto.BoughtLottos;
import lotto.domain.lotto.Lotto;
import lotto.dto.BoughtLottosDto;
import lotto.dto.ResultDto;
import lotto.service.Service;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Controller {

    OutputView outputView = new OutputView();
    InputView inputView = new InputView();
    Service service = new Service();

    public Controller(InputView inputView, OutputView outputView, Service service) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.service = service;
    }

    public void run() {
        BoughtLottos boughtLottos = createBoughtLottos();

        BoughtLottosDto boughtLottosDto = BoughtLottosDto.from(boughtLottos);
        outputView.write("\n" + boughtLottosDto.content());

        Lotto lotto = createLotto();
        AnswerLotto answerLotto = createAnswerLotto(lotto);

        ResultDto resultDto = service.createResult(boughtLottos, answerLotto);
        outputView.write("\n" + resultDto.content());
    }

    private BoughtLottos createBoughtLottos() {
        while (true) {
            try {
                outputView.writePrice();
                return inputView.readPrice();
            } catch (LottoException e) {
                outputView.write(e.getMessage());
            }
        }
    }

    private Lotto createLotto() {
        while (true) {
            try {
                outputView.writeNumbers();
                return inputView.readLotto();
            } catch (LottoException e) {
                outputView.write(e.getMessage());
            }
        }
    }

    private AnswerLotto createAnswerLotto(Lotto lotto) {
        while (true) {
            try {
                outputView.writeBonusNumber();
                return inputView.readBonusNumber(lotto);
            } catch (LottoException e) {
                outputView.write(e.getMessage());
            }
        }
    }
}
