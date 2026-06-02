public class ScoreFinder {

    static class ScoreNode {
        int score;
        ScoreNode next;

        ScoreNode(int score) {
            this.score = score;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        ScoreNode head = new ScoreNode(80);
        head.next = new ScoreNode(95);
        head.next.next = new ScoreNode(75);

        if (head == null) {
            System.out.println("No scores available.");
            return;
        }

        int maxScore = head.score;
        ScoreNode current = head.next;

        while (current != null) {
            if (current.score > maxScore) {
                maxScore = current.score;
            }
            current = current.next;
        }

        System.out.println("The winning maximum score is: " + maxScore);
    }
}