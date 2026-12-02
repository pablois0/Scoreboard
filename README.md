# Scoreboard Project

## Application Overview
This JavaFX desktop application provides a scoreboard for a football game. Its purpose is to separate game management from public viewing by providing two synchronized windows: a clean, high-visibility **Spectator View** for audiences and an interactive **Operator Control Panel** for scorekeepers.
## Architecture and MVC
The architecture that was used to implement this project was Model-View-Controller (MVC). 

* **Model (`Scoreboard.java, ScoringEvent.java, ScoreType.java, Side.java, ScoreboardListener.java`):** Encapsulates all core game state, including team names, scores. It contains no references to JavaFX UI components.
* **Views (`spectator.fxml` & `operator.fxml`):** Define the visual layout for each window using FXML and are styled via `styles.css`.
* **Controllers (`SpectatorController.java` & `OperatorController.java`):** Handle user input from the Operator view and update the UI labels in both windows.
* **Shared State Across Windows:** In `App.java`, a single instance of the `Scoreboard` model is instantiated and injected into both controllers after loading each window with separate `FXMLLoader` instances. Both views stay synchronized via an observer/listener pattern. Scoreboard keeps a lost of the ScoreboardListeners and calls onScoreboardChanged() after every change, and each controller re-reads the getters it needs. 

## Design Decisions

## Testing
Testing was done in the `ScoreboardTests.java` file. A scoreboard is initialized and team names are set. There are different functions each to test different cases. In each of the functions we use a helper function called checks(), which is used to determine is the test case failed or passed and is displayed to the user. The command required to run the test Java file is:
    ```powershell
    java -cp out model.ScoreboardTests
    ```
## CSS and Usability
All visual styling is centralized in `styles.css` to maintain consistency while tailoring each interface to its specific user:

* **Spectator View:** Uses high-contrast colors, large bold typography, and minimal clutter so scores and team names are easily readable from a distance.
* **Operator View:** Uses clearly grouped controls, distinct button colors for primary actions (e.g., scoring points) versus destructive actions (e.g., resetting the game).

## Build and Run Instructions
### Prerequisites
* **Java Development Kit (JDK):** Version 27 downloaded from gluonhq.com. $FX must point to its lib folder.

1. Download this code by running the following command in the directory of your choice:
    ```powershell
    git clone git@github.com:pablois0/Scoreboard.git && cd Final-Project
    ```

Open the code in your editor of choice. For instance, if you use VS Code:
    ```powershell
    code .
    ```

*Note:* On OSX you may need to enable the `code` command in VS Code with <kbd>Cmd</kbd>+<kbd>Shift</kbd>+<kbd>P</kbd> and typing "shell command." You can select the option to install the command, and then the above command will work.

2. Run the following commands:
    ```powershell
    $FX = "C:<file path to JavaFX"
    Remove-Item -Recurse -Force out\*
    javac --module-path $FX --add-modules javafx.controls,javafx.fxml -d out src\model\*.java src\controller\*.java src\app\*.java
    Copy-Item -Recurse -Force src\view out\
    java -cp out model.ScoreboardTests
    java --module-path $FX --add-modules javafx.controls,javafx.fxml -cp out app.App
    ```

## Known Limitations
There is no confirmation button for clearing a game, there is also not a timer or a quarter counter. Also one thing that could cause a little confusion would be the status and the last-action labels as they share one line.

## External References and AI Use
* **External Resources:**
  * [OpenJFX Documentation](https://openjfx.io) — Used for `FXMLLoader` setup and JavaFX CSS styling reference.
  * [Add any other tutorials, font sources, or libraries used.]
* **AI Assistance Disclosure:**
  * Generative AI (Google Gemini) was used during development for debugging FXML `fx:controller` package declarations, understanding `FXMLLoader` multi-window state sharing, structuring `styles.css` selectors, and formatting this README template. Clause was also used throughout this project for the following: planning, code reviews, debugging, the listener explanation. All core application logic, tests, and final implementation decisions were written and verified by the author.
