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
import java.util.List;

class Model {
    private final List<Pair<Number, Number>> vector = new ArrayList<>(List.of(
            new Pair<>(7, 12),
            new Pair<>(3, 14),
            new Pair<>(5, 3),
            new Pair<>(2, 11),
            new Pair<>(4, 9),
            new Pair<>(4, 12),
            new Pair<>(2, 11),
            new Pair<>(4, 11)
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
}
