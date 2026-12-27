package arrays;

import java.util.*;

public class FarmerLottery {
    public static void main(String[] args) {

        List<String> farmers = Arrays.asList(
                "F1", "F2", "F3", "F4", "F5"
        );

        int winnersCount = 2;

        Set<String> previousWinners = new HashSet<>();

        for (int round = 1; round <= 3; round++) {

            // Exclude previous round winners
            List<String> eligibleFarmers = new ArrayList<>(farmers);

            eligibleFarmers.removeAll(previousWinners);

            // Randomize eligible farmers
            Collections.shuffle(eligibleFarmers);

            // Select winners
            List<String> currentWinners =
                    eligibleFarmers.subList(0, winnersCount);

            System.out.println(
                    "Round " + round + " Winners: " + currentWinners
            );

            // Update previous round winners
            previousWinners = new HashSet<>(currentWinners);
        }
    }
}
