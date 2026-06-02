public class HistoryPlayback {

    static class GenreNode {
        String genreName;
        GenreNode prev;
        GenreNode next;

        GenreNode(String genreName) {
            this.genreName = genreName;
        }
    }

    public static void main(String[] args) {
        GenreNode rock = new GenreNode("Indie Rock");
        GenreNode alt = new GenreNode("Alternate Indie");
        GenreNode pop = new GenreNode("Pop Indie");

        rock.next = alt;
        alt.prev = rock;

        alt.next = pop;
        pop.prev = alt;

        GenreNode tail = pop;

        System.out.print("Song history (Last played to first): ");
        GenreNode current = tail;
        while (current != null) {
            System.out.print(current.genreName + (current.prev != null ? " <-> " : ""));
            current = current.prev;
        }
        System.out.println();
    }
}