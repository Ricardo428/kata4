package software.ulpgc.kata4.tasks;

import software.ulpgc.kata4.viewmodel.Histogram;
import software.ulpgc.kata4.model.Movie;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;

public class HistogramBuilder {
    private final Stream<Movie> stream;
    private final Map<String,String> labels;

    public HistogramBuilder(Stream<Movie> stream) {
        this.stream = stream;
        this.labels = new HashMap<>();
    }

    public static HistogramBuilder create(Stream<Movie> stream) {
        return new HistogramBuilder(stream);
    }

    public HistogramBuilder title(String title) {
        this.labels.put("title", title);
        return this;
    }

    public HistogramBuilder x(String x){
        this.labels.put("x", x);
        return this;
    }


    public HistogramBuilder legend(String legend) {
        this.labels.put("legend", legend);
        return this;
    }

    public Histogram build (Function<Movie,Integer> function){
        Histogram histogram = new Histogram(labels);
        stream.map(function).forEach(histogram::add);
        return histogram;
    }

}
