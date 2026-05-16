package algebraforge.functionapproximator.main;

import javafx.util.Pair;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    final List<Pair<Number, Number>> originalPoints = new ArrayList<>();

    double[] lagrangePolynomial;
    double[] newtonPolynomial;
    double[] mnkPolynomial;

    double smallestX = 0;
    double largestX = 0;
    double smallestY = 0;
    double largestY = 0;
}
