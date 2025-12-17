import org.jfree.chart.*;
import org.jfree.chart.plot.*;
import org.jfree.data.category.*;

public class GraphExample {
    public static void main(String[] args) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(14.0, "Linear", "1000");
        dataset.addValue(5404.8, "Quadratic", "1000");
        dataset.addValue(54.9, "Linear", "5000");
        dataset.addValue(20252.0, "Quadratic", "5000");
        dataset.addValue(109.3, "Linear", "10000");
        dataset.addValue(38712.8, "Quadratic", "10000");
        dataset.addValue(218.9, "Linear", "20000");
        dataset.addValue(198284.2, "Quadratic", "20000");

        // repeat for all n values
        JFreeChart chart = ChartFactory.createLineChart(
        "Linear vs Quadratic",
        "Input Size",
        "Time (ms)",
        dataset,
        PlotOrientation.VERTICAL,
        true, true, false);
        ChartFrame frame = new ChartFrame("Algorithm Comparison", chart);
        frame.pack();
        frame.setVisible(true);
    }
}