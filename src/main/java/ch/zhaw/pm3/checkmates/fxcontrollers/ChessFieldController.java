package ch.zhaw.pm3.checkmates.fxcontrollers;

import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Region;
import javafx.scene.shape.SVGPath;

import java.io.IOException;
import java.util.logging.Logger;


/**
 * Controller for ChessField
 *
 * @author nitscman
 */
public class ChessFieldController extends AnchorPane {
    private final SVGPath svg;
    @FXML
    private AnchorPane chessFieldPane;
    @FXML
    private Region svgRegion;

    public ChessFieldController(double height, double width) throws IOException {
        ViewLoader.load(this, ViewType.ChessField);
        this.setHeight(height);
        this.setWidth(width);
        svg = new SVGPath();
        chessFieldPane.setPrefSize(this.getWidth(), this.getHeight());
        double anchorSize = 15.0;
        setTopAnchor(svgRegion, anchorSize);
        setRightAnchor(svgRegion, anchorSize);
        setBottomAnchor(svgRegion, anchorSize);
        setLeftAnchor(svgRegion, anchorSize);
    }

    /**
     * Method requires SVG path as parameter of type String
     * and sets it to the SVG region
     *
     * @param svgPath svgPath
     */
    public void setSVG(String svgPath) {
        svg.setContent(svgPath);
        svgRegion.setShape(svg);
    }

    /**
     * Method requires SVG Css Class Name as parameter of type String
     * and adds it to the SVG region
     *
     * @param svgCssClass svgCssClass
     */
    public void addSvgCssClass(String svgCssClass) {
        svgRegion.getStyleClass().add(svgCssClass);
    }

    /**
     * Method requires SVG Css Class Name as parameter of type String
     * and removes it from the SVG region
     *
     * @param svgCssClass svgCssClass
     */
    public void removeSvgCssClass(String svgCssClass) {
        svgRegion.getStyleClass().remove(svgCssClass);
    }
}
