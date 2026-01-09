package lotto.dto;

import java.util.List;
import lotto.domain.result.Result;

public record ResultDto(String content) {
    static final String MESSAGE_1 = "3개 일치 (5,000원)";
    static final String MESSAGE_2 = "4개 일치 (50,000원)";
    static final String MESSAGE_3 = "5개 일치 (1,500,000원)";
    static final String MESSAGE_4 = "5개 일치, 보너스 볼 일치 (30,000,000원)";
    static final String MESSAGE_5 = "6개 일치 (2,000,000,000원)";

    static final List<String> MESSAGES = List.of(MESSAGE_1, MESSAGE_2, MESSAGE_3, MESSAGE_4, MESSAGE_5);

    public static ResultDto from(Result result) {
        StringBuilder sb = new StringBuilder();
        sb.append("당첨 통계\n").append("---\n");

        List<Integer> prizeCount = result.prizeCount();
        for (int i = 0; i < 5; i++) {
            sb.append(String.format("%s - %d개\n", MESSAGES.get(i), prizeCount.get(4 - i)));
        }
        sb.append(String.format("총 수익률은 %.1f%%입니다.\n", result.prizeRate()));

        return new ResultDto(sb.toString());
    }
}
