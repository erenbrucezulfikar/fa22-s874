package ngordnet.main;

import ngordnet.hugbrowsermagic.NgordnetQuery;
import ngordnet.hugbrowsermagic.NgordnetQueryHandler;

import java.util.ArrayList;
import java.util.List;

public class HyponymHandler extends NgordnetQueryHandler {

    private WordNet wordN;
    public HyponymHandler(WordNet worN){
        this.wordN =  worN;
    }
    @Override
    public String handle(NgordnetQuery q) {
        List<String> words = q.words();
        int startYear = q.startYear();
        int endYear = q.endYear();

        return wordN.getHyponyms(words);
    }
}