module algebraforge.functionapproximator {
    requires javafx.controls;
    requires javafx.fxml;
    requires devtoolsfx.gui;
    requires org.girod.javafx.svgimage;


    opens algebraforge.functionapproximator to javafx.fxml;
    exports algebraforge.functionapproximator;
}