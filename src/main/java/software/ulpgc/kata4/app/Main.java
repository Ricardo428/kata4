package software.ulpgc.kata4.app;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.xy.IntervalXYDataset;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;
import software.ulpgc.kata4.viewmodel.Histogram;
import software.ulpgc.kata4.model.Movie;
import software.ulpgc.kata4.tasks.HistogramBuilder;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Stream;

public class Main extends JFrame {

    public Main(){
        this.setTitle("Histogram Display");
        this.setSize(500,500);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        Main m = new Main();
        m.display(histogramof(movies()));
        m.setVisible(true);
    }

    private void display(Histogram histogram) {
        this.getContentPane().add(displayof(histogram));
        this.revalidate();
    }

    private Component displayof(Histogram histogram) {
        return new ChartPanel(decorate(chartof(histogram)));
    }

    private JFreeChart decorate(JFreeChart chartof) {
        chartof.getPlot().setBackgroundPaint(Color.white);
        return chartof;
    }

    private JFreeChart chartof(Histogram histogram) {
        return ChartFactory.createHistogram(
                histogram.title(),
                histogram.x(),
                "count",
                datasetof(histogram)
        );
    }

    private XYSeriesCollection datasetof(Histogram histogram) {
        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(seriesof(histogram));
        return dataset;
    }

    private XYSeries seriesof(Histogram histogram) {
        XYSeries series = new XYSeries(histogram.legend());
        for (int bin : histogram){
            series.add(bin, histogram.count(bin));
        }
        return series;
    }

    private static Histogram histogramof(Stream<Movie> movies) {
        return HistogramBuilder.create(movies)
                .title("Peliculas por año")
                .x("Año")
                .legend("Nº Peliculas")
                .build(Movie::year);
    }

    private static Stream<Movie> movies() {
        return new RemoteMovieLoader(MovieDeserializer::fromTsv)
                .loadAll()
                .filter(m -> m.year() >= 1950)
                .filter(m -> m.year() <= 2025);
    }

}

