# Stadium Scoreboard System Project - CSCE 314

## Application Overview
This JavaFX desktop application provides a scoreboard for a football game. Its purpose is to separate game management from public viewing by providing two synchronized windows: a clean, high-visibility **Spectator View** for audiences and an interactive **Operator Control Panel** for scorekeepers.
## Architecture and MVC
The architecture that was used to implement this project was Model-View-Controller (MVC). 

* **Model (`Scoreboard.java, ScoringEvent.java, ScoreType.java, Side.java, ScoreboardListener.java`):** Encapsulates all core game state, including team names, scores, handles undo history, validation, trimming, and the last-action description.
* **Views (`spectator.fxml` & `operator.fxml`):** Define the visual layout for each window using FXML and are styled via `styles.css`.
* **Controllers (`SpectatorController.java` & `OperatorController.java`):** Each of the controllers updates their corresponding window through the listener. 
* **Shared State Across Windows:** In `App.java`, a single instance of the `Scoreboard` model is instantiated and injected into both controllers after loading each window with separate `FXMLLoader` instances. Both views stay synchronized via an observer/listener pattern. Scoreboard keeps a list of the ScoreboardListeners and calls onScoreboardChanged() after every change, and each controller re-reads the getters it needs.

## Design Decisions
One of the decisions that I made was make ScoreType.java be the only place were point values are validated, also another thing I did was store side in history so that renaming a team would not break the undo. History also helped out when building the last-action so that it cant go out of date after an undo or clear. Initially I had made the spectator.fxml on a pane and inserted the labels in a way that looked centered and correct, but when testing and inserting values the names and scores would not remain centered, so I switched it to use VBox and HBox. A trade-off that I did was the listener design. The model only signals when something has changed, each controller pulls what it needs from the getters.
## Testing
Testing was done in the `ScoreboardTests.java` file. For each group of test a scoreboard is initialized and team names are set. There are different functions each to test different cases, these are the groups. In each of the functions we use a helper function called check(), which is used to determine if the test case failed or passed and is displayed to the user. The command required to run the test Java file is:
```powershell
javac -cp out model.ScoreboardTests.java
java -cp out model.ScoreboardTests
```

## CSS and Usability
All visual styling is located in `styles.css`. Learned that general CSS rules should be placed before specific ones.

* **Spectator View:** Uses a dark background with large, bold golden numbers, and minimal clutter so scores and team names are easily readable for the spectators.
* **Operator View:** Uses clearly grouped controls, different button colors for primary actions like scoring versus destructive actions like clearing the game.

## Build and Run Instructions
### Prerequisites
* **Java Development Kit (JDK):** Version 25
* **JavaFX SDK**: version 27 downloaded from gluonhq.com. **For this folder, if running on WindowsOS there is no need to download it as it is included in the ZIP.**

* Unzip folder
* Open powershell in the Final-Project folder
* Run the commands below

$FX must point to its lib folder.
2. Run the following commands:
```powershell
$FX = "lib\javafx-sdk-27\lib"
javac --module-path $FX --add-modules javafx.controls,javafx.fxml -d out src\model\*.java src\controller\*.java src\app\*.java
Copy-Item -Recurse -Force src\view out\
java -cp out model.ScoreboardTests
java --module-path $FX --add-modules javafx.controls,javafx.fxml -cp out app.App
```

## Known Limitations
There is no confirmation button for clearing a game, there is also not a timer or a quarter counter. Also one thing that could cause a little confusion would be the status and the last-action labels as they share one line. The JavaFX SDK is for Windows OS, so people who use Linux or Mac would need to download their version.

## External References and AI Use
* **External Resources:**
  * [OpenJFX Documentation](https://openjfx.io) — Used for `FXMLLoader` setup and JavaFX CSS styling reference.
* **AI Assistance Disclosure:**
  * Generative AI (Google Gemini) was used during development for debugging FXML `fx:controller` package declarations, understanding `FXMLLoader` multi-window state sharing, structuring `styles.css` selectors, and formatting this README template. Claude was also used throughout this project for the following: planning, code reviews, debugging, the listener explanation. All core application logic, tests, and final implementation decisions were written and verified by the author.
