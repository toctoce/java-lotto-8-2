package lotto.view;

public class OutputView {

    public void write(String message) {
        System.out.println(message);
    }

    public void writePrice() {
        write("구입금액을 입력해 주세요.");
    }

    public void writeNumbers() {
        write("당첨 번호를 입력해 주세요.");
    }

    public void writeBonusNumber() {
        write("보너스 번호를 입력해 주세요.");
    }
}
