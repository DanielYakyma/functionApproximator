module algebraforge.functionapproximator {
    requires javafx.controls;
    requires javafx.fxml;
    requires devtoolsfx.gui;
    requires org.girod.javafx.svgimage;
    requires jlatexmath;
    requires java.desktop;
    requires javafx.swing;
    requires commons.math3;


    opens algebraforge.functionapproximator to javafx.fxml;
    exports algebraforge.functionapproximator;
}