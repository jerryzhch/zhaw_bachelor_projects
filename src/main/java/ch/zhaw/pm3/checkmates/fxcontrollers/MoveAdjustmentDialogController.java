package ch.zhaw.pm3.checkmates.fxcontrollers;

import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.properties.Direction;
import ch.zhaw.pm3.checkmates.models.piece.properties.DirectionAndRange;
import ch.zhaw.pm3.checkmates.models.piece.properties.Range;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class MoveAdjustmentDialogController extends GridPane {
    @FXML
    public GridPane movementTable;
    @FXML
    public GridPane alternateMovementTable;
    @FXML
    public GridPane attackTable;

    private GameConfiguratorController gameConfiguratorController;
    private Stage newWindow;
    private PieceConfigModel pieceConfig;

    public void setMainWindow(GameConfiguratorController gameConfiguratorController) {
        this.gameConfiguratorController = gameConfiguratorController;
    }

    public void setStage(Stage newWindow) {
        this.newWindow = newWindow;
    }

    public void setPieceConfig(PieceConfigModel pieceConfig) {
        this.pieceConfig = pieceConfig;

        createMoveTable(movementTable, pieceConfig.getMovementProperties().getDirectionsAndRanges());
        createMoveTable(alternateMovementTable, pieceConfig.getAlternativeFirstMoves().getDirectionsAndRanges());
        createMoveTable(attackTable, pieceConfig.getAttackProperties().getDirectionsAndRanges());
    }

    @FXML
    public void initialize() {
    }


    public GridPane createMoveTable(GridPane table, List<DirectionAndRange> directionAndRanges) {
        GridPane headerRow = new GridPane();
        ColumnConstraints cc = new ColumnConstraints();
        cc.setPercentWidth(25);
        headerRow.getColumnConstraints().addAll(cc, cc, cc, cc);
        headerRow.addColumn(0, new Label("Dir X"));
        headerRow.addColumn(1, new Label("Dir Y"));
        headerRow.addColumn(2, new Label("Range Min"));
        headerRow.addColumn(3, new Label("Range Max"));
        table.addRow(table.getRowCount(), headerRow);

        directionAndRanges.forEach(directionAndRange -> {
            addEntryToTable(table, directionAndRange);
        });
        return table;
    }

    private void addEntryToTable(GridPane table, DirectionAndRange directionAndRange) {
        GridPane row = new GridPane();

        ColumnConstraints cc = new ColumnConstraints();
        cc.setPercentWidth(25);
        row.getColumnConstraints().addAll(cc, cc, cc, cc);

        TextField dirX = new TextField();
        dirX.setText(String.valueOf(directionAndRange.getDirection().getX()));
        dirX.setTextFormatter(createIntOnlyTextFormatter());
        row.addColumn(0, dirX);


        TextField dirY = new TextField();
        dirY.setText(String.valueOf(directionAndRange.getDirection().getY()));
        dirY.setTextFormatter(createIntOnlyTextFormatter());
        row.addColumn(1, dirY);


        TextField rangeMin = new TextField();
        rangeMin.setText(String.valueOf(directionAndRange.getRange().getMin()));
        rangeMin.setTextFormatter(createIntOnlyTextFormatter());
        row.addColumn(2, rangeMin);

        TextField rangeMax = new TextField();
        rangeMax.setText(String.valueOf(directionAndRange.getRange().getMax()));
        rangeMax.setTextFormatter(createIntOnlyTextFormatter());
        row.addColumn(3, rangeMax);

        table.addRow(table.getRowCount(), row);
    }

    private TextFormatter<String> createIntOnlyTextFormatter() {
        return new TextFormatter<>((change) -> {
            if (change.getControlNewText().matches("-?\\d*")) {
                return change;
            } else {
                return null;
            }
        });
    }

    public void saveEdit(MouseEvent mouseEvent) {
        //TODO cancel needs service and pieceConfigModel copy
        this.pieceConfig.getMovementProperties().setDirectionsAndRange(tableToMoves(movementTable));
        this.pieceConfig.getAlternativeFirstMoves().setDirectionsAndRange(tableToMoves(alternateMovementTable));
        this.pieceConfig.getAttackProperties().setDirectionsAndRange(tableToMoves(attackTable));
        newWindow.close();
    }

    private List<DirectionAndRange> tableToMoves(GridPane table) {
        List<DirectionAndRange> directionAndRanges = new ArrayList<>();

        for (int i = 1; i < table.getRowCount(); i++) {
            GridPane row = (GridPane) table.getChildren().get(i);
            try {
                int dirX = Integer.parseInt(((TextField) row.getChildren().get(0)).getText());
                int dirY = Integer.parseInt(((TextField) row.getChildren().get(1)).getText());
                int rangeMin = Integer.parseInt(((TextField) row.getChildren().get(2)).getText());
                int rangeMax = Integer.parseInt(((TextField) row.getChildren().get(3)).getText());
                directionAndRanges.add(new DirectionAndRange(new Direction(dirX, dirY), new Range(rangeMin, rangeMax)));
            } catch (NumberFormatException e) {
                System.out.println("At least one value is NAN");
            }
        }

        return directionAndRanges;
    }

    public void addAttack(MouseEvent mouseEvent) {
        addEntryToTable(attackTable, new DirectionAndRange(new Direction(0, 0), new Range(0, 0)));
    }

    public void addAlternateMovement(MouseEvent mouseEvent) {
        addEntryToTable(alternateMovementTable, new DirectionAndRange(new Direction(0, 0), new Range(0, 0)));
    }

    public void addMovement(MouseEvent mouseEvent) {
        addEntryToTable(movementTable, new DirectionAndRange(new Direction(0, 0), new Range(0, 0)));
    }
}
