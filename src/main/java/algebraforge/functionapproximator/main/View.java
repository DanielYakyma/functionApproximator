package algebraforge.functionapproximator.main;

import algebraforge.functionapproximator.MainApplication;
import algebraforge.functionapproximator.components.*;
import algebraforge.functionapproximator.util.Style;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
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


    public NormalText getErrorMessage() {
        return errorMessage;
    }

    private final NormalText errorMessage = new NormalText();

    {
        errorMessage.setFill(Style.red800);
    }


    private final HBox startButtonWrapper = new HBox(errorMessage, new Filler(), startButton);

    {
        startButtonWrapper.setAlignment(Pos.CENTER_LEFT);
    }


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
        functionGraph.getData().clear();

        double xDelta = Math.abs(solution.largestX - solution.smallestX) / 5d;
        double yDelta = Math.abs(solution.largestY - solution.smallestY) / 5d;

        xAxis.setLowerBound(solution.smallestX - xDelta);
        xAxis.setUpperBound(solution.largestX + xDelta);

        yAxis.setLowerBound(solution.smallestY - yDelta);
        yAxis.setUpperBound(solution.largestY + yDelta);


        lagrangePolynomial.updatePolynomial(solution.lagrangePolynomial);

        newtonPolynomial.updatePolynomial(solution.newtonPolynomial);

        mnkPolynomial.updatePolynomial(solution.mnkPolynomial);


        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        Platform.runLater(()->{
            series.getNode().setStyle("-fx-stroke: transparent;");
        });

        series.setName("Вхідні точки");

        for (var pair : solution.originalPoints) {
            XYChart.Data<Number, Number> point = new XYChart.Data<>(pair.getKey(), pair.getValue());

            series.getData().add(point);
        }

        functionGraph.getData().add(series);
    }


    private XYChart.Series<Number, Number> displayPolynomial(double[] polynomial, String label) {
        XYChart.Series<Number, Number> series = new XYChart.Series<>();

        series.setName(label);

        double step = Math.abs(xAxis.getLowerBound() - xAxis.getUpperBound()) / 1000d;

        for (double delta = xAxis.getLowerBound(); delta < xAxis.getUpperBound(); delta += step) {
            XYChart.Data<Number, Number> point = new XYChart.Data<>(delta, calculateY(delta, polynomial));
            Platform.runLater(() -> {
                point.getNode().setVisible(false);
            });

            series.getData().add(point);
        }

        functionGraph.getData().add(series);

        return series;
    }

    private double calculateY(double x, double[] polynomial) {
        double output = 0;

        for (int i = 0; i < polynomial.length; i++) {
            output += polynomial[i] * Math.pow(x, i);
        }

        return output;
    }

    class PolynomialManager extends VBox {
        private final Check check = new Check();

        private final HeadlineText heading = new HeadlineText();

        private final HBox headingWrapper = new HBox(check, heading);

        {
            headingWrapper.setSpacing(16);
            headingWrapper.setAlignment(Pos.CENTER_LEFT);

        }

        private final VBox wrapper = new VBox();

        public PolynomialManager(String heading) {
            check.setChecked(true);

            this.heading.setText(heading);
            this.heading.updateStyle();

            getChildren().addAll(headingWrapper, wrapper);

            setSpacing(16);
        }

        public void updatePolynomial(double[] polynomial) {
            wrapper.getChildren().clear();
            wrapper.getChildren().add(MainApplication.convertToImage(polynomial));
            XYChart.Series<Number, Number> series = displayPolynomial(polynomial, heading.getText());

            series.getNode().visibleProperty().bind(check.checkedProperty());
        }
    }


    private final PolynomialManager lagrangePolynomial = new PolynomialManager("Форма Лагранжа");

    private final PolynomialManager newtonPolynomial = new PolynomialManager("Форма Ньютона");

    private final PolynomialManager mnkPolynomial = new PolynomialManager("Параболічна апроксимація МНК");


    private final NumberAxis xAxis = new NumberAxis();

    {
        xAxis.setAutoRanging(false);
    }

    private final NumberAxis yAxis = new NumberAxis();

    {
        yAxis.setAutoRanging(false);
    }

    private final LineChart<Number, Number> functionGraph = new LineChart<>(xAxis, yAxis);

    {
        Platform.runLater(()-> functionGraph.setMaxWidth(functionGraph.getHeight()));
    }


    private final VBox functionContent = new VBox(lagrangePolynomial, newtonPolynomial, mnkPolynomial,
            functionGraph);

    {
        functionContent.setSpacing(16);
        functionContent.setPadding(Style.largePadding);
    }


    private final ScrollPane scrollPane = new ScrollPane(functionContent);

    {
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    }

    public View() {
        getChildren().addAll(pointPanel, scrollPane);

        HBox.setHgrow(scrollPane, Priority.ALWAYS);
    }
}
