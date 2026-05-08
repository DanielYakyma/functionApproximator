package algebraforge.functionapproximator;

import algebraforge.functionapproximator.main.MainController;
import devtoolsfx.gui.GUI;
import javafx.application.Application;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.stage.Stage;
import org.scilab.forge.jlatexmath.TeXConstants;
import org.scilab.forge.jlatexmath.TeXFormula;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class MainApplication extends Application {
    public static MainController main;

    @Override
    public void start(Stage stage) throws IOException {
        main = new MainController();

        Scene scene = new Scene(main.getView(), 320, 240);
        scene.getStylesheets().add(
                Objects.requireNonNull(getClass().getResource("application.css")).toExternalForm());

        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();

        scene.getAccelerators().putAll(main.getAccelerators());

        //GUI.openToolStage(stage, getHostServices());
    }

    public static void main(String[] args) {
        launch();
    }

    public static ImageView generateTexView(String formula) {
        TeXFormula tex = new TeXFormula(formula);
        java.awt.Image awtImage = tex.createBufferedImage(TeXConstants.STYLE_TEXT, 20, java.awt.Color.BLACK, null);
        WritableImage fxImage = SwingFXUtils.toFXImage((BufferedImage) awtImage, null);
        return new ImageView(fxImage);
    }

    public static <T extends Number> String convertToString(T number) {
        if (number instanceof Double doubleValue) {
            if (Math.floor(doubleValue) == doubleValue) {
                return String.format("%.0f", doubleValue);
            }

            return String.format("%.4f", doubleValue);
        }

        return number.toString();
    }


    public static ImageView convertToImage(double[] polynomial) {
        String formula = "f(x) = ";
        final String plus = " + ";
        for (int i = polynomial.length - 1; i >= 0; i--) {
            if (polynomial[i] == 0)
                continue;

            String x = i == 0 ? "" : " x^" + i;

            double constant = polynomial[i];

            String operator = i == polynomial.length - 1 ? "" : plus;

            if (constant > 0) {
                formula += operator + convertToString(constant) + x;
                continue;
            }

            formula += convertToString(constant) + x;

        }

        return generateTexView(formula);
    }
}