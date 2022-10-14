package ngordnet.main;

import ngordnet.hugbrowsermagic.NgordnetQuery;
import ngordnet.hugbrowsermagic.NgordnetQueryHandler;
import ngordnet.ngrams.NGramMap;

import java.util.List;

public class HistoryTextHandler extends NgordnetQueryHandler {

    private NGramMap mapp;

    public HistoryTextHandler(NGramMap map) {
        super();
        this.mapp = map;
    }

    public String handle(NgordnetQuery q) {
        List<String> words = q.words();
        String response = "";
        int startYear = q.startYear();
        int endYear = q.endYear();
        for (String s : words) {
            response += s + ": " + mapp.weightHistory(s, startYear, endYear).toString() + "\n";
        }
        return response;
    }


}
