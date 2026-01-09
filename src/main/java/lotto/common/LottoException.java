package lotto.common;

public class LottoException extends IllegalArgumentException {
    public LottoException(String message) {
        super("[ERROR] " + message);
    }
}