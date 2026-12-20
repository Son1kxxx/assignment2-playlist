public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Aru Nova", "pop", 2018);

        // Artist: normal, boundary and invalid cases.
        check("Artist stores a valid name", artist.getName().equals("Aru Nova"));
        check("Artist is active in debut year", artist.isActiveIn(2018));
        check("Artist is not active before debut", !artist.isActiveIn(2017));
        check("Unknown artist name for blank input",
                new Artist(" ", "rock", 2000).getName().equals("Unknown artist"));
        check("Invalid debut year becomes zero",
                new Artist("Test", "rock", 1899).getDebutYear() == 0);
        check("Year 1900 is accepted",
                new Artist("Test", "rock", 1900).getDebutYear() == 1900);

        // Song: normal, boundary and invalid cases.
        Song song = new Song("Midnight Road", artist, 185);
        check("Song starts with zero plays and likes",
                song.getPlays() == 0 && song.getLikes() == 0);
        song.play();
        check("play increases plays", song.getPlays() == 1);
        check("like succeeds when a play is available", song.like());
        check("second like without another play is rejected", !song.like());
        check("like rate is calculated as a double", song.likeRate() == 1.0);
        check("Duration formats minutes and seconds", song.duration().equals("3:05"));
        check("Null artist becomes unknown artist",
                new Song("Test", null, 60).getArtist().getName().equals("Unknown artist"));
        check("Invalid song duration becomes zero",
                new Song("Test", artist, 3601).getSeconds() == 0);
        check("Unknown duration is formatted correctly",
                new Song("Test", artist, 0).duration().equals("-:--"));

        // Playlist: normal, boundary and invalid cases.
        Playlist playlist = new Playlist("Test list", 2);
        Song second = new Song("Second", artist, 60);
        check("Playlist accepts first song", playlist.add(song));
        check("Playlist rejects the same object twice", !playlist.add(song));
        check("Playlist accepts second song", playlist.add(second));
        check("Playlist rejects song when full",
                !playlist.add(new Song("Third", artist, 30)));
        check("Playlist rejects null", !playlist.add(null));
        check("get returns null for invalid index", playlist.get(-1) == null);
        check("moveUp swaps adjacent songs", playlist.moveUp(1) && playlist.get(0) == second);
        check("moveUp rejects first index", !playlist.moveUp(0));
        check("remove returns removed song", playlist.remove(0) == second);
        check("remove shifts remaining songs", playlist.get(0) == song && playlist.getCount() == 1);
        check("remove clears freed array cell through count",
                playlist.remove(0) == song && playlist.getCount() == 0);
        check("mostPlayed is null for empty playlist", playlist.mostPlayed() == null);

        Playlist copySource = new Playlist("Copy test", 3);
        Song copySong = new Song("Copy song", artist, 90);
        copySource.add(copySong);
        Song[] returned = copySource.getSongs();
        returned[0] = null;
        check("getSongs returns a separate array", copySource.get(0) == copySong);
        check("getSongs array length equals count", copySource.getSongs().length == 1);
        check("Capacity below one is changed to one", new Playlist("Small", 0).getCapacity() == 1);
        check("Capacity above 100 is changed to 100",
                new Playlist("Large", 101).getCapacity() == 100);
        check("Blank playlist name gets default",
                new Playlist(" ", 2).getName().equals("New playlist"));

        System.out.println("\\n========== TEST SUMMARY ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
}
