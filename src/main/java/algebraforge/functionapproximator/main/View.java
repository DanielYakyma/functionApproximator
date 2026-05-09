package algebraforge.functionapproximator.main;

import algebraforge.functionapproximator.MainApplication;
import algebraforge.functionapproximator.components.*;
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

        pointView.setContent(pointContent);
        pointView.setFitToWidth(true);
    }


    public SecondaryButton getStartButton() {
        return startButton;
    }

    private final SecondaryButton startButton = new SecondaryButton("Обчислити");

    private final HBox startButtonWrapper = new HBox(new Filler(), startButton);

    private final VBox pointPanel = new VBox(pointView, startButtonWrapper);

    {
        VBox.setVgrow(pointView, Priority.ALWAYS);

        pointPanel.setFillWidth(true);

        pointPanel.setSpacing(16);
        pointPanel.setPadding(Style.largePadding);

        pointPanel.setBackground(Style.surfaceBackground);
        pointPanel.setBorder(Style.normalBorder);
    }

    public void displaySolution(Solution solution) {
        lagrangeWrapper.getChildren().clear();
        lagrangeWrapper.getChildren().add(MainApplication.convertToImage(solution.lagrangePolynomial));

        newtonWrapper.getChildren().clear();
        newtonWrapper.getChildren().add(MainApplication.convertToImage(solution.newtonPolynomial));

        mnkWrapper.getChildren().clear();
        mnkWrapper.getChildren().add(MainApplication.convertToImage(solution.mnkPolynomial));
    }


    private final HeadlineText lagrangeHeading = new HeadlineText("Форма Лагранжа");

    private final VBox lagrangeWrapper = new VBox();


    private final HeadlineText newtonHeading = new HeadlineText("Форма Ньютона");

    private final VBox newtonWrapper = new VBox();


    private final HeadlineText mnkHeading = new HeadlineText("Параболічна апроксимація МНК");

    private final VBox mnkWrapper = new VBox();


    private final VBox functionContent = new VBox(lagrangeHeading, lagrangeWrapper, newtonHeading, newtonWrapper, mnkHeading, mnkWrapper);

    {
        functionContent.setSpacing(16);
        functionContent.setPadding(Style.largePadding);
    }

    public View() {
        getChildren().addAll(pointPanel, functionContent);

        HBox.setHgrow(functionContent, Priority.ALWAYS);
    }
}
