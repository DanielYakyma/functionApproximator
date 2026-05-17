package algebraforge.functionapproximator.main;

import algebraforge.functionapproximator.components.Point;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.util.Pair;
import org.apache.commons.math3.linear.*;

import java.util.*;
import java.util.function.Function;

class Model {
    private List<Pair<Number, Number>> getDefaultPolynomial() {
        ArrayList<Pair<Number, Number>> output = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            output.add(new Pair<>(i, 0.1d * i * i + 0.5d));
        }

        return output;
    }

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
        Point newPoint = new Point();

        newPoint.getNumberProperty().bind(Bindings.createStringBinding(
                () -> String.valueOf(pointViewChildren.indexOf(newPoint)), pointViewChildren));

        points.add(newPoint);
        pointViewChildren.add(pointViewChildren.size() - 1, newPoint);

        newPoint.addEventFilter(MouseEvent.MOUSE_CLICKED, _ -> setSelectedPointIndex(points.indexOf(newPoint)));

        return newPoint;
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
            //recreateDefaultPoint(getDefaultPolynomial());
        });
    }

    public boolean validateInputForCorrectness() {
        for (var point : points) {
            if (!point.isOk())
                return false;
        }

        return true;
    }

    public boolean validateInputForUniqueness() {
        HashSet<Number> allX = new HashSet<>();

        for (var point : points) {
            if (allX.contains(point.getX())) {
                point.setXIsWrong();
                return false;
            }

            allX.add(point.getX());
        }

        return true;
    }

    public Solution calculateSolution() {
        Solution solution = new Solution();

        solution.lagrangePolynomial = createLagrangePolynomial();
        solution.newtonPolynomial = createNewtonPolynomial();
        solution.mnkPolynomial = createMNKPolynomial();

        solution.smallestX = points.getFirst().getX();
        solution.largestX = solution.smallestX;

        solution.smallestY = points.getFirst().getY();
        solution.largestY = solution.smallestY;

        solution.originalPoints.clear();

        for (int i = 1; i < points.size(); i++) {
            double currentX = points.get(i).getX();
            double currentY = points.get(i).getY();

            solution.originalPoints.add(new Pair<>(currentX, currentY));

            if (currentX > solution.largestX)
                solution.largestX = currentX;
            if (currentX < solution.smallestX)
                solution.smallestX = currentX;

            if (currentY > solution.largestY)
                solution.largestY = currentY;
            if (currentY < solution.smallestY)
                solution.smallestY = currentY;
        }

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
        double[] output = new double[1];

        output[0] = 0;

        for (int i = 0; i < points.size(); i++) {
            output = addPolynomials(output, createNewtonBasePolynomial(i));
        }

        return output;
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

    //ax^2 + bx + c, so the order will be [c, b, a]
    private final HashMap<Integer, Function<Double, Double>> derivatives = new HashMap<>(Map.of(
            0, _ -> 1d,
            1, x -> x,
            2, x -> x * x
    ));

    private double[] createMNKPolynomial() {
        double[] output = new double[3];

        double[][] matrix = new double[derivatives.size()][];

        for (int i = 0; i < derivatives.size(); i++) {
            //[constant, c, b, a]
            double[] calculatedPolynomial = new double[4];

            for (int pointIndex = 0; pointIndex < points.size(); pointIndex++) {
                double[] newPolynomial = new double[4];

                Point point = points.get(pointIndex);
                double x = point.getX();

                newPolynomial[0] = point.getY();
                newPolynomial[1] = -1;
                newPolynomial[2] = -x;
                newPolynomial[3] = -x * x;

                newPolynomial = multiplyByConstant(newPolynomial, 2 * derivatives.get(i).apply(x));

                calculatedPolynomial = addPolynomials(calculatedPolynomial, newPolynomial);
            }

            matrix[i] = calculatedPolynomial;
        }

        double[][] coefficients = new double[3][3];
        double[] constants = new double[3];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 1; j < matrix[i].length; j++) {
                coefficients[i][j - 1] = -matrix[i][j];
            }

            constants[i] = matrix[i][0];
        }


        RealMatrix coefficientsMatrix = new Array2DRowRealMatrix(coefficients);
        DecompositionSolver solver = new LUDecomposition(coefficientsMatrix).getSolver();

        RealVector constantsVector = new ArrayRealVector(constants);
        RealVector solution = solver.solve(constantsVector);


        for (int i = 0; i < output.length; i++) {
            output[i] = solution.getEntry(i);
        }


        return output;
    }
}
