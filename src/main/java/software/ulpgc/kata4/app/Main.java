package software.ulpgc.kata4.app;

import software.ulpgc.kata4.viewmodel.Histogram;
import software.ulpgc.kata4.model.Movie;
import software.ulpgc.kata4.tasks.HistogramBuilder;

import java.util.List;

public class Main {

    private static final String url =

    public static void main(String[] args) {
        List<Movie> movies = new RemoteMovieLoader(url, str -> MovieDeserializer.fromTsv(str)).loadAll();
        display(new HistogramBuilder(Movie::year).build(movies));
        display(new HistogramBuilder(m -> m.duration() / 60).build(movies));
    }

    private static void display(Histogram histogram) {
        for (int key : histogram)
            System.out.println(key + " " + histogram.count(key));
    }
}

