# Scoreboard Project

## Application Overview
This JavaFX desktop application provides a real-time digital scoreboard for a football game. Its purpose is to separate game management from public viewing by providing two synchronized windows: a clean, high-visibility **Spectator View** for audiences and an interactive **Operator Control Panel** for scorekeepers.
## Architecture and MVC
List any languages, frameworks, or tools required before installation (e.g., Java 17+, Python 3.10+, C++17).

## Design Decisions

## Testing

Provide clear commands or code snippets showing how to run the application:

```bash
# Example command to start the app
```

## CSS and Usability
```text
├── src/          # Source code
├── tests/        # Unit tests
└── README.md     # Project documentation
```

## Build and Run Instructions

### Prerequisites
* **Java Development Kit (JDK):** Version [17 / 21] or higher

1. Download this code by running the following command in the directory of your choice:
    ```bash
    git clone git@github.com:pablois0/Scoreboard.git && cd Final-Project
    ```

Open the code in your editor of choice. For instance, if you use VS Code:
    ```bash
    code .
    ```

*Note:* On OSX you may need to enable the `code` command in VS Code with <kbd>Cmd</kbd>+<kbd>Shift</kbd>+<kbd>P</kbd> and typing "shell command." You can select the option to install the command, and then the above command will work.

2. Run the following commands:
    ```bash
    * $FX = "C:<file path to JavaFX"
    * Remove-Item -Recurse -Force out\*
    * javac --module-path $FX --add-modules javafx.controls,javafx.fxml -d out src\model\*.java src\controller\*.java src\app\*.java
    * Copy-Item -Recurse -Force src\view out\
    * java -cp out model.ScoreboardTests
    * java --module-path $FX --add-modules javafx.controls,javafx.fxml -cp out app.App
    ```

## Known Limitations

## External References and AI Use
* **External Resources:**
  * [OpenJFX Documentation](https://openjfx.io) — Used for `FXMLLoader` setup and JavaFX CSS styling reference.
  * [Add any other tutorials, font sources, or libraries used.]
* **AI Assistance Disclosure:**
  * Generative AI (Google Gemini) was used during development for debugging FXML `fx:controller` package declarations, understanding `FXMLLoader` multi-window state sharing, structuring `styles.css` selectors, and formatting this README template. All core application logic, tests, and final implementation decisions were written and verified by the author.
