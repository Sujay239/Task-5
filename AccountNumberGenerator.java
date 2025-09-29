package Account_Management;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class AccountNumberGenerator {
    private static final int LIMIT = 1_000_000; // max 6 digits
    private static final Set<Integer> usedNumbers = new HashSet<>();
    private static final Random random = new Random();

    public static synchronized int generateAccountNumber() {
        if (usedNumbers.size() >= LIMIT) {
            throw new RuntimeException("All account numbers exhausted!");
        }

        int number;
        do {
            number = random.nextInt(LIMIT); // random 0 - 999999
        } while (usedNumbers.contains(number));

        usedNumbers.add(number);
        return number;
    }
}
