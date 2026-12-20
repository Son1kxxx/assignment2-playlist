# Assignment 2: Playlist

## 1. What the program does

This Java program models a small music application. An `Artist` stores immutable information about a performer. A `Song` belongs to one artist and tracks its play and like counts. A `Playlist` stores songs in a fixed-size array, keeps their order, and can share the same `Song` objects with other playlists.

The project demonstrates encapsulation, object relationships, array management, validation, and defensive copying.

## Class diagram

![UML class diagram](docs/classes.png)

## 2. How to compile and run

Requirements: Java 17 or newer.

Open a terminal in the project folder and run:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

`Main` demonstrates two artists, four songs, invalid input, two playlists sharing song objects, playback, likes, moving/removing songs, the most-played song, and a defensive array copy.

`LabTests` runs automated checks and prints the passed and failed totals.

## 3. Encapsulation and object relationships

`Song.getArtist()` may return the original `Artist` object because `Artist` is immutable: all its fields are `final`, and it has no setters. A caller cannot change the artist's stored state through that reference.

`Playlist.getSongs()` must return a new array because arrays are mutable. Returning the internal array would allow outside code to replace or remove playlist entries. The method therefore creates a new array while keeping references to the same `Song` objects.

The relationship between `Playlist` and `Song` is aggregation because a song can exist independently of a playlist and can be included in multiple playlists. Removing a song from one playlist does not destroy the song or remove it from another playlist. Each song has one artist, while one artist can be associated with many songs.

## 4. Bug, AI use, and screenshots

Example bug encountered during development: when removing a song, it is easy to shift the remaining elements but forget to set the old final occupied cell to `null`. The fix is to decrement `count` after shifting and then assign `songs[count] = null`, so the active part of the array contains no gap and the freed cell is cleared.

AI use: ChatGPT was used to help draft and explain the Java implementation, tests, UML contents, and README. The code was reviewed against the assignment requirements and compiled/tested locally. AI code completion in the IDE should remain turned off as required by the assignment.

Add your own screenshots to `docs/screenshots/`:
- `Main.png` — successful output of `java -cp out Main`
- `Tests.png` — successful output of `java -cp out LabTests`

Before submission, create at least five meaningful Git commits and push the public repository URL to Moodle. Do not make commits after the deadline if the instructor's deadline has passed.
