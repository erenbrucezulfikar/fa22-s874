package ngordnet.ngrams;

import java.sql.Time;
import java.util.Collection;
import java.util.HashMap;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdIn;


/**
 * An object that provides utility methods for making queries on the
 * Google NGrams dataset (or a subset thereof).
 * <p>
 * An NGramMap stores pertinent data from a "words file" and a "counts
 * file". It is not a map in the strict sense, but it does provide additional
 * functionality.
 *
 * @author Josh Hug
 */
public class NGramMap {
    /**
     * Constructs an NGramMap from WORDSFILENAME and COUNTSFILENAME.
     */
    private HashMap<String, TimeSeries> h;
    private TimeSeries history;

    public NGramMap(String wordsFilename, String countsFilename) {

        h = new HashMap<String, TimeSeries>();
        In w = new In(wordsFilename);
        String s = w.readLine();
        while (s != null) {
            String[] list = s.split("\\t");
            String word = list[0];
            int firstItem = Integer.parseInt(list[1]);
            double secondItem = Double.parseDouble(list[2]);
            if (h.get(word) == null) {
                h.put(word, new TimeSeries());
            }
            h.get(word).put(firstItem, secondItem);
            s = w.readLine();
        }

        In c = new In(countsFilename);
        String str = c.readLine();
        history = new TimeSeries();
        while (str != null) {
            String[] list = str.split(",");
            int year = Integer.parseInt(list[0]);
            double numWords = Double.parseDouble(list[1]);
            history.put(year, numWords);
            str = c.readLine();
        }
    }

    /**
     * Provides the history of WORD. The returned TimeSeries should be a copy,
     * not a link to this NGramMap's TimeSeries. In other words, changes made
     * to the object returned by this function should not also affect the
     * NGramMap. This is also known as a "defensive copy".
     */
    public TimeSeries countHistory(String word) {
        TimeSeries his = h.get(word);
        TimeSeries countHis = new TimeSeries(his, his.firstKey(), his.lastKey());
        return countHis;
    }

    /**
     * Provides the history of WORD between STARTYEAR and ENDYEAR, inclusive of both ends. The
     * returned TimeSeries should be a copy, not a link to this NGramMap's TimeSeries. In other words,
     * changes made to the object returned by this function should not also affect the
     * NGramMap. This is also known as a "defensive copy".
     */
    public TimeSeries countHistory(String word, int startYear, int endYear) {
        TimeSeries her = h.get(word);
        TimeSeries hist = new TimeSeries(her, startYear, endYear);
        return hist;
    }

    /**
     * Returns a defensive copy of the total number of words recorded per year in all volumes.
     */
    public TimeSeries totalCountHistory() {
        TimeSeries totHis = new TimeSeries(history, history.firstKey(), history.lastKey());
        return totHis;
    }

    /**
     * Provides a TimeSeries containing the relative frequency per year of WORD compared to
     * all words recorded in that year.
     */
    public TimeSeries weightHistory(String word) {
        TimeSeries newt = new TimeSeries();
        TimeSeries newData = h.get(word);
        for (int i = newData.firstKey(); i <= newData.lastKey(); i += 1) {
            if (newData.containsKey(i)) {
                newt.put(i, newData.get(i) / history.get(i));
            }
        }
        return newt;
    }


    /**
     * Provides a TimeSeries containing the relative frequency per year of WORD between STARTYEAR
     * and ENDYEAR, inclusive of both ends.
     */
    public TimeSeries weightHistory(String word, int startYear, int endYear) {
        TimeSeries n = new TimeSeries();
        TimeSeries nD = h.get(word);
        for (int i = startYear; i <= endYear; i += 1) {
            if (nD.containsKey(i)) {
                n.put(i, nD.get(i) / history.get(i));
            }
        }
        return n;
    }

    /**
     * Returns the summed relative frequency per year of all words in WORDS.
     */
    public TimeSeries summedWeightHistory(Collection<String> words) {
        TimeSeries sumWeight = new TimeSeries();
        for (String str : words) {
            TimeSeries weight = weightHistory(str);
            if (sumWeight.isEmpty()) {
                sumWeight = weight;
            } else {
                sumWeight = sumWeight.plus(weight);
            }
        }
        return sumWeight;
    }

    /**
     * Provides the summed relative frequency per year of all words in WORDS
     * between STARTYEAR and ENDYEAR, inclusive of both ends. If a word does not exist in
     * this time frame, ignore it rather than throwing an exception.
     */
    public TimeSeries summedWeightHistory(Collection<String> words, int startYear, int endYear) {
        TimeSeries sumWeight = new TimeSeries();
        for (String str : words) {
            TimeSeries weight = weightHistory(str, startYear, endYear);
            if (sumWeight.isEmpty()) {
                sumWeight = weight;
            } else {
                sumWeight = sumWeight.plus(weight);
            }
        }
        return sumWeight;
    }


}
