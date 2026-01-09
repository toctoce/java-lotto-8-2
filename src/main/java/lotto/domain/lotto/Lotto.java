package lotto.domain.lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Arrays;
import java.util.List;
import lotto.common.LottoException;

public class Lotto {
    private final List<Integer> numbers;

    public static final String LOTTO_NUMBER_REGEX = "([1-9]|[1-3][0-9]|4[0-5])";
    public static final String LOTTO_REGEX = LOTTO_NUMBER_REGEX + ("," + LOTTO_NUMBER_REGEX).repeat(5);

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        List<Integer> sortedNumbers = numbers.stream().sorted().toList();
        this.numbers = sortedNumbers;
    }

    public static Lotto from(String input) {
        validate(input);
        String[] split = input.split(",");
        List<Integer> numbers = Arrays.stream(split)
                .map(Integer::parseInt)
                .toList();

        return new Lotto(numbers);
    }

    private static void validate(String input) {
        if (!input.matches(LOTTO_REGEX)) {
            throw new LottoException("올바르지 않은 형식입니다.");
        }
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new LottoException("로또 번호는 6개여야 합니다.");
        }

        for (Integer number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException("로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }

        long count = numbers.stream()
                .distinct()
                .count();
        if (count != numbers.size()) {
            throw new IllegalArgumentException("번호가 중복되었습니다.");
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public static Lotto of(List<Integer> numbers) {
        return new Lotto(numbers);
    }

    public static Lotto randomGenerate() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(numbers);
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
