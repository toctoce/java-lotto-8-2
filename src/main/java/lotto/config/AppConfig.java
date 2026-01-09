package lotto.config;

import lotto.controller.Controller;
import lotto.service.Service;
import lotto.view.InputView;
import lotto.view.OutputView;

public class AppConfig {
    public OutputView outputView() {
        return new OutputView();
    }

    public InputView inputView() {
        return new InputView();
    }

    public Controller controller() {
        // 주의: Controller에 생성자가 정의되어 있어야 합니다.
        return new Controller(inputView(), outputView(), service());
    }

    public Service service() {
        return new Service();
    }
}
