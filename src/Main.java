public class Main {
    public static void main(String[] args) {
        System.out.println("========== PLAYLIST APP ==========");

        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("The Northern Lights", "indie", 2012);

        Song song1 = new Song("Midnight Road", artist1, 185);
        Song song2 = new Song("Paper Planes", artist1, 210);
        Song song3 = new Song("Winter Sky", artist2, 242);
        Song song4 = new Song("Vlad", artist2, 195);

        Artist invalidArtist = new Artist(" ", null, 1800);
        Song invalidSong = new Song(null, null, -5);

        System.out.println("\\n--- Artists and invalid values ---");
        System.out.println(artist1);
        System.out.println(artist2);
        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        Playlist favorites = new Playlist("Favorites", 5);
        Playlist roadTrip = new Playlist("Road Trip", 5);

        favorites.add(song1);
        favorites.add(song2);
        favorites.add(song3);

        roadTrip.add(song3); // The same song object is shared by both playlists.
        roadTrip.add(song4);
        roadTrip.add(song1);

        System.out.println("\\n--- Playback and likes ---");
        favorites.playAll();
        favorites.playAll();
        roadTrip.playAll();

        song1.like();
        song1.like();
        song3.like();
        song4.like();

        System.out.println("Shared song plays in Favorites: " + favorites.get(0).getPlays());
        System.out.println("Shared song plays in Road Trip: " + roadTrip.get(2).getPlays());
        System.out.println("Song1 like rate: " + song1.likeRate());

        System.out.println("\\n--- Playlist reports ---");
        favorites.printReport();
        roadTrip.printReport();

        System.out.println("\\n--- moveUp, remove, mostPlayed ---");
        System.out.println("moveUp(2): " + favorites.moveUp(2));
        System.out.println("Removed: " + favorites.remove(1));
        System.out.println("Most played in Favorites: " + favorites.mostPlayed());
        favorites.printReport();

        System.out.println("\\n--- getSongs() defensive array copy ---");
        Song[] copy = favorites.getSongs();
        if (copy.length > 0) {
            copy[0] = null;
        }
        System.out.println("Playlist first song is still present: " + (favorites.get(0) != null));

        System.out.println("\\n--- Final summaries ---");
        System.out.println(favorites);
        System.out.println(roadTrip);
    }
}
