module algebraforge.functionapproximator {
    requires javafx.controls;
    requires javafx.fxml;
    requires devtoolsfx.gui;
    requires org.girod.javafx.svgimage;
    requires jlatexmath;
    requires java.desktop;
    requires javafx.swing;


    opens algebraforge.functionapproximator to javafx.fxml;
    exports algebraforge.functionapproximator;
}