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
import java.text.DecimalFormat;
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

    private static final DecimalFormat format = new DecimalFormat("0.####");

    public static <T extends Number> String convertToString(T number) {
        return format.format(number);
    }


    public static ImageView convertToImage(double[] polynomial) {
        String formula = "f(x) = ";
        final String plus = " + ";
        boolean firstTime = true;
        for (int i = polynomial.length - 1; i >= 0; i--) {
            double constant = polynomial[i];

            if (constant < 0.0001d)
                continue;

            String x = i == 0 ? "" : " x^{" + i + "}";

            String operator = "";

            if (firstTime) {
                firstTime = false;
            } else {
                operator = plus;
            }

            if (constant > 0) {
                formula += operator + convertToString(constant) + x;
                continue;
            }

            formula += convertToString(constant) + x;

        }

        return generateTexView(formula);
    }
}