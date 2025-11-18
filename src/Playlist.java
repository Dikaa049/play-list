public class Playlist {
    private class Song {
        String title;
        Song next;

        Song(String title) {
            this.title = title;
        }
    }

    private Song head;

    public void addSong(String title) {
        Song newSong = new Song(title);

        if (head == null) {
            head = newSong;
            return;
        }

        Song current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newSong;
    }

    public void displayPlaylist() {
        if (head == null) {
            System.out.println("Playlist kosong.");
            return;
        }

        Song current = head;
        while (current != null) {
            System.out.println(current.title);
            current = current.next;
        }
    }
    public static void main(String[] args) {
        Playlist playlist = new Playlist();

        playlist.addSong("Lagu A");
        playlist.addSong("Lagu B");
        playlist.addSong("Lagu C");

        playlist.displayPlaylist();
    }
}
