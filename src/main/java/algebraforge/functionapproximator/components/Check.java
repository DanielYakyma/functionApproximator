package algebraforge.functionapproximator.components;

import algebraforge.functionapproximator.util.Interactable;
import algebraforge.functionapproximator.util.StateManager;
import algebraforge.functionapproximator.util.Style;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Check extends Rectangle implements Interactable {
    public BooleanProperty checkedProperty() {
        return isChecked;
    }

    private final BooleanProperty isChecked = new SimpleBooleanProperty(false);

    public Check() {
        setArcWidth(4 * 2);
        setArcHeight(4 * 2);
        setStrokeWidth(1);

        setWidth(16);
        setHeight(16);

        setOnMouseClicked(_ -> setChecked(!isChecked.get()));
        StateManager.attachInteraction(this);
        setDefaultState();

        isChecked.addListener(_ -> {
            if (isHover())
                setHoverState();
            else
                setDefaultState();
        });
    }

    @Override
    public void setDefaultState() {
        if (isChecked.get()) {
            setFill(Style.blue200);
            setStroke(Color.TRANSPARENT);
        } else {
            setFill(Style.grey0);
            setStroke(Style.grey5);
        }
    }

    @Override
    public void setHoverState() {
        if (isChecked.get()) {
            setFill(Style.blue300);
            setStroke(Color.TRANSPARENT);
        } else {
            setFill(Style.blue50);
            setStroke(Style.blue300);
        }
    }

    @Override
    public void setActiveState() {

    }

    @Override
    public void setDisabledState() {

    }

    public void setChecked(boolean isChecked) {
        this.isChecked.set(isChecked);
    }
}
