# Jordle

A five-letter guessing game built for Georgia Tech’s CS 1331 JavaFX module. Each round gives you six guesses. A green tile marks an exact match, gold means the letter belongs elsewhere, and gray means there are no more copies to find.

## Run

Use JDK 21 and Maven 3.9 with a desktop display. Check that `mvn -version` reports the intended JDK, then run these commands from the repository root.

```sh
mvn test
mvn javafx:run
```

Maven downloads JavaFX for your operating system on the first build. The partial JavaFX 11 SDK in the archive is unused.

## Play

Type five letters, use Backspace to edit and press Enter to submit. **Instructions** opens the rules. **Restart** clears the board and picks a random answer.

The game accepts any five alphabetic characters. The answer pool lives in [Words.java](src/main/java/Words.java). When a guess repeats a letter, exact matches take priority. For example, guessing `ALLEE` against `APPLE` gives green, gold, gray, gray, green.

[WordsTest.java](src/test/java/WordsTest.java) checks the answer pool and repeated-letter scoring without opening a window.
