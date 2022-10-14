package ngordnet.main;

import ngordnet.hugbrowsermagic.NgordnetQuery;
import ngordnet.hugbrowsermagic.NgordnetQueryHandler;
import ngordnet.ngrams.NGramMap;
import ngordnet.ngrams.TimeSeries;
import ngordnet.plotting.Plotter;
import org.knowm.xchart.XYChart;


import java.util.ArrayList;
import java.util.List;

public class HistoryHandler extends NgordnetQueryHandler {
    private NGramMap map;

    public HistoryHandler(NGramMap map) {
        super();
        this.map = map;
    }

    public String handle(NgordnetQuery q) {
        List<TimeSeries> list = new ArrayList<>();
        List<String> w = q.words();
        int startYear = q.startYear();
        int endYear = q.endYear();
        for (String word : w) {
            list.add(map.weightHistory(word, startYear, endYear));
        }
        XYChart chart = Plotter.generateTimeSeriesChart(w, list);
        String str = Plotter.encodeChartAsString(chart);
        return str;

    }


}
