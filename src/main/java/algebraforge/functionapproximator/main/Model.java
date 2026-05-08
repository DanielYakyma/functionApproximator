package algebraforge.functionapproximator.main;

import algebraforge.functionapproximator.components.Point;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.util.Pair;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Model {
    private final List<Pair<Number, Number>> vector = new ArrayList<>(List.of(
            new Pair<>(0, 1),
            new Pair<>(1, 2),
            new Pair<>(2, 4),
            new Pair<>(3, 8),
            new Pair<>(4, 16),
            new Pair<>(5, 32),
            new Pair<>(6, 64),
            new Pair<>(7, 128),
            new Pair<>(8, 256)
    ));

    private void recreateDefaultPoint(List<Pair<Number, Number>> vector) {
        for (var pair : vector) {
            Point newPoint = createPoint();

            newPoint.setX(pair.getKey());
            newPoint.setY(pair.getValue());
        }
    }


    public Point createPoint() {
        Point newItem = new Point();

        newItem.getNumberProperty().bind(Bindings.createStringBinding(
                () -> String.valueOf(pointViewChildren.indexOf(newItem)), pointViewChildren));

        points.add(newItem);
        pointViewChildren.add(pointViewChildren.size() - 1, newItem);

        newItem.addEventFilter(MouseEvent.MOUSE_CLICKED, _ -> setSelectedPointIndex(points.indexOf(newItem)));

        return newItem;
    }

    public void deleteSelectedPoint() {
        if (selectedPointIndex == -1)
            return;

        pointViewChildren.remove(points.remove(selectedPointIndex));
        selectedPointIndex = -1;
    }

    public List<Point> getPoints() {
        return points;
    }

    private final List<Point> points = new ArrayList<>();


    private int selectedPointIndex = -1;

    public void setSelectedPointIndex(int index) {
        if (index >= points.size())
            return;
        if (index < 0)
            return;

        if (selectedPointIndex != -1) {
            points.get(selectedPointIndex).setActive(false);
        }


        selectedPointIndex = index;
        points.get(index).setActive(true);
    }


    public ObservableList<Node> pointViewChildrenProperty() {
        return pointViewChildren;
    }

    private final ObservableList<Node> pointViewChildren = FXCollections.observableArrayList();

    public Model() {
        Platform.runLater(() -> {
            setSelectedPointIndex(0);
            deleteSelectedPoint();

            recreateDefaultPoint(vector);
        });
    }

    public Solution calculateSolution() {
        Solution solution = new Solution();

        solution.lagrangePolynomial = createLagrangePolynomial();
        solution.newtonPolynomial = createNewtonPolynomial();

        return solution;
    }

    //first element corresponds to constant, the last to the highest power
    private double[] createLagrangePolynomial() {
        double[] output = new double[1];

        output[0] = 0;

        for (int i = 0; i < points.size(); i++) {
            output = addPolynomials(
                    output,
                    multiplyByConstant(
                            createLagrangeBasePolynomial(i),
                            points.get(i).getY()));
        }

        return output;
    }

    private double[] createLagrangeBasePolynomial(int i) {
        double[] polynomial = new double[1];

        Arrays.fill(polynomial, 1);

        for (int j = 0; j < points.size(); j++) {
            if (j == i)
                continue;

            double difference = points.get(i).getX() - points.get(j).getX();
            double constant = -points.get(j).getX() / difference;

            double[] multiplier = new double[]{constant, 1 / difference};

            polynomial = multiplyPolynomials(polynomial, multiplier);
        }

        return polynomial;
    }

    private double[] addPolynomials(double[] A, double[] B) {
        int maxSize = Math.max(A.length, B.length);
        double[] output = new double[maxSize];

        Arrays.fill(output, 0);

        for (int i = 0; i < maxSize; i++) {
            double value = 0;
            if (i < A.length)
                value += A[i];
            if (i < B.length)
                value += B[i];

            output[i] = value;
        }


        return output;
    }

    private double[] multiplyByConstant(double[] input, double constant) {
        double[] output = new double[input.length];

        Arrays.fill(output, 0);

        for (int i = 0; i < input.length; i++) {
            output[i] += input[i] * constant;
        }

        return output;
    }

    private double[] multiplyPolynomials(double[] A, double[] B) {
        double[] output = new double[A.length + B.length - 1];

        Arrays.fill(output, 0);

        for (int a = 0; a < A.length; a++) {
            for (int b = 0; b < B.length; b++) {
                output[a + b] += A[a] * B[b];
            }
        }

        return output;
    }

    private double[] createNewtonPolynomial() {
        double[] polynomial = new double[1];

        polynomial[0] = 0;

        for (int i = 0; i < points.size(); i++) {
            polynomial = addPolynomials(polynomial, createNewtonBasePolynomial(i));
        }

        return polynomial;
    }

    private double[] createNewtonBasePolynomial(int order) {
        double[] output = new double[1];

        output[0] = 1;

        for (int i = 0; i < order; i++) {
            output = multiplyPolynomials(output, new double[]{-points.get(i).getX(), 1});
        }

        return multiplyByConstant(output, calculateDividedDifference(0, order));
    }

    private double calculateDividedDifference(int start, int end) {
        if (start == end) {
            return points.get(start).getY();
        }

        return (calculateDividedDifference(start + 1, end) - calculateDividedDifference(start, end - 1))
                / (points.get(end).getX() - points.get(start).getX());
    }
}
