package algebraforge.functionapproximator.main;

import algebraforge.functionapproximator.components.IconButton;
import algebraforge.functionapproximator.components.NormalIconButton;
import algebraforge.functionapproximator.util.Style;
import javafx.geometry.Pos;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

class View extends HBox {
    public IconButton getCreatePointButton() {
        return createPointButton;
    }

    private final NormalIconButton createPointButton = new NormalIconButton("Add", "createButton");


    public VBox getPointContent() {
        return pointContent;
    }

    private final VBox pointContent = new VBox();

    {
        pointContent.setAlignment(Pos.CENTER);
    }


    private final ScrollPane pointView = new ScrollPane();

    {
        pointView.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        pointView.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        VBox.setVgrow(pointView, Priority.ALWAYS);

        pointView.setContent(pointContent);
        pointView.setFitToWidth(true);
    }

    private final VBox pointPanel = new VBox(pointView);

    {
        pointPanel.setFillWidth(true);

        pointPanel.setSpacing(16);
        pointPanel.setPadding(Style.largePadding);

        pointPanel.setBackground(Style.surfaceBackground);
        pointPanel.setBorder(Style.normalBorder);
    }

    public View() {
        getChildren().add(pointPanel);
    }
}
