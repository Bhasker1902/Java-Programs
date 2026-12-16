import java.util.Arrays;

public class Case {
    static void rankPlayers(String[] players, int[] scores) {
        if (players.length != scores.length) {
            throw new IllegalArgumentException("Arrays must have equal length");
        }

        Integer[] indexes = new Integer[players.length];
        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }

        Arrays.sort(indexes, (i, j) -> {
            int scoreOrder = Integer.compare(scores[j], scores[i]);
            if (scoreOrder != 0) {
                return scoreOrder;
            }
            return String.CASE_INSENSITIVE_ORDER.compare(players[i], players[j]);
        });

        String[] sortedPlayers = new String[players.length];
        int[] sortedScores = new int[scores.length];

        for (int i = 0; i < indexes.length; i++) {
            sortedPlayers[i] = players[indexes[i]];
            sortedScores[i] = scores[indexes[i]];
        }

        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
        System.arraycopy(sortedScores, 0, scores, 0, scores.length);
    }

    public static void main(String[] args) {
        String[] players = {"zara", "Arun", "bala", "ARUN"};
        int[] scores = {90, 95, 90, 95};

        rankPlayers(players, scores);
        System.out.println(Arrays.toString(players));
        System.out.println(Arrays.toString(scores));
    }
}
