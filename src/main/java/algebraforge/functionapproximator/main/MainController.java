package algebraforge.functionapproximator.main;

import javafx.beans.binding.Bindings;
import javafx.scene.Parent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.MouseEvent;

import java.util.HashMap;
import java.util.Map;

public class MainController {
    public Parent getView() {
        return view;
    }

    private final View view = new View();
    private final Model model = new Model();


    public Map<KeyCombination, Runnable> getAccelerators() {
        return accelerators;
    }

    private final Map<KeyCombination, Runnable> accelerators = new HashMap<>(Map.of(
            new KeyCodeCombination(KeyCode.DELETE), model::deleteSelectedPoint
    ));


    public MainController() {
        model.pointViewChildrenProperty().add(view.getCreatePointButton());

        Bindings.bindContent(view.getPointContent().getChildren(), model.pointViewChildrenProperty());

        view.getCreatePointButton().setOnMouseClicked(_ -> model.createPoint());
        view.getStartButton().setOnMouseClicked(this::calculateSolution);
    }

    private void calculateSolution(MouseEvent e) {
        if (!model.validateInputForUniqueness()) {
            view.getErrorMessage().setVisible(true);
            view.getErrorMessage().setText("Абциси точок не можуть співпадати");
            return;
        }

        if(!model.validateInputForCorrectness()){
            view.getErrorMessage().setVisible(true);
            view.getErrorMessage().setText("Введені значення є неправильними");
            return;
        }


        Solution solution = model.calculateSolution();

        view.displaySolution(solution);
        view.getErrorMessage().setVisible(false);
    }
}
