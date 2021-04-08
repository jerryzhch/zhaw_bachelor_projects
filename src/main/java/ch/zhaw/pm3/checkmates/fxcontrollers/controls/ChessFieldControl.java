package ch.zhaw.pm3.checkmates.fxcontrollers.controls;

import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Region;
import javafx.scene.shape.SVGPath;

import java.io.IOException;


/**
 * Controller for ChessField
 *
 * @author nitscman
 */
public class ChessFieldControl extends AnchorPane {
    private final SVGPath svg;
    @FXML
    private Region svgRegion;

    public ChessFieldControl() throws IOException {
        ViewLoader.load(this, ViewType.ChessField);
        this.setHeight(40);
        this.setWidth(40);
        svg = new SVGPath();
        svgRegion.setMinSize(this.getWidth() * 1.9, this.getHeight() * 1.9);
        svgRegion.setMaxSize(this.getWidth() * 1.9, this.getHeight() * 1.9);
    }

    public void setSVG(String svgPath) {
        svg.setContent(svgPath);
        svgRegion.setShape(svg);
    }

    public void addSvgCssClass(String svgCssClass) {
        svgRegion.getStyleClass().add(svgCssClass);
    }

    public void removeSvgCssClass(String svgCssClass) {
        svgRegion.getStyleClass().remove(svgCssClass);
    }
}
