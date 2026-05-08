package algebraforge.functionapproximator.main;

import algebraforge.functionapproximator.MainApplication;
import algebraforge.functionapproximator.components.*;
import algebraforge.functionapproximator.util.Style;
import javafx.geometry.Pos;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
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


    private final HeadlineText lagrangeHeading = new HeadlineText("Форма Лагранжа");

    public void displayLagrange(Solution solution) {
        String formula = "f(x) = ";
        final String plus = " + ";
        for (int i = solution.lagrangePolynomial.length - 1; i >= 0; i--) {
            if (solution.lagrangePolynomial[i] == 0)
                continue;

            String x = i == 0 ? "" : " x^" + i;

            double constant = solution.lagrangePolynomial[i];

            String operator = i == solution.lagrangePolynomial.length - 1 ? "" : plus;

            if (constant > 0) {
                formula += operator + MainApplication.convertToString(constant) + x;
                continue;
            }

            formula += MainApplication.convertToString(constant) + x;

        }

        ImageView view = MainApplication.generateTexView(formula);

        lagrangeWrapper.getChildren().clear();
        lagrangeWrapper.getChildren().add(view);
    }

    private final VBox lagrangeWrapper = new VBox();

    private final HeadlineText newtonHeading = new HeadlineText("Форма Ньютона");

    private final HeadlineText mnkHeading = new HeadlineText("Параболічна апроксимація МНК");


    private final VBox functionContent = new VBox(lagrangeHeading, lagrangeWrapper, newtonHeading, mnkHeading);

    {
        functionContent.setSpacing(16);
        functionContent.setPadding(Style.largePadding);
    }

    public View() {
        getChildren().addAll(pointPanel, functionContent);

        HBox.setHgrow(functionContent, Priority.ALWAYS);
    }
}
