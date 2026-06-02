public class MusicPlaylist{

    static class SongNode {
        String title;
        SongNode next;

        SongNode(String title) {
            this.title = title;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        SongNode head = new SongNode("Song A");
        head.next = new SongNode("Song B");
        head.next.next = new SongNode("Song C");

        if (head != null) {
            if (head.next == null) {
                head = null; 
            } else {
                SongNode current = head;
                while (current.next.next != null) {
                    current = current.next;
                }
                current.next = null;
            }
        }

        System.out.print("Remaining Playlist: ");
        SongNode current = head;
        while (current != null) {
            System.out.print(current.title + (current.next != null ? " -> " : ""));
            current = current.next;
        }
        System.out.println();
    }
}