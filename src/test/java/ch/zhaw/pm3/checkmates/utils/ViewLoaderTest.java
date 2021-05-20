package ch.zhaw.pm3.checkmates.utils;

import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.fxcontrollers.ChessBoardController;
import ch.zhaw.pm3.checkmates.fxcontrollers.GameConfiguratorController;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.Mock;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ViewLoaderTest {

    @Mock
    ViewLoader<GameConfiguratorController> gameConfiguratorControllerViewLoader;

    @Test
    void constructorThrowsException() {
        assertThrows(IOException.class, () -> {
            gameConfiguratorControllerViewLoader = new ViewLoader<>("");
        });
    }

    @Test
    void loadTest() {
        try {
            ChessBoardController chessBoardController = new ChessBoardController();
            ViewLoader.load(chessBoardController, ViewType.ChessBoard);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
