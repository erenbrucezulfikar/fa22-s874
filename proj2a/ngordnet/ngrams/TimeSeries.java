package ngordnet.ngrams;

import org.w3c.dom.html.HTMLImageElement;

import java.util.*;

/**
 * An object for mapping a year number (e.g. 1996) to numerical data. Provides
 * utility methods useful for data analysis.
 *
 * @author Josh Hug
 */
public class TimeSeries extends TreeMap<Integer, Double> {
    /**
     * Constructs a new empty TimeSeries.
     */
    public TimeSeries() {
        super();
        clear();

    }

    /**
     * Creates a copy of TS, but only between STARTYEAR and ENDYEAR,
     * inclusive of both end points.
     */
    public TimeSeries(TimeSeries ts, int startYear, int endYear) {
        super();
        for (int k = startYear; k <= endYear; k += 1) {
            if (ts.containsKey(k)) {
                this.put(k, ts.get(k));
            }
        }
    }

    /**
     * Returns all years for this TimeSeries (in any order).
     */
    public List<Integer> years() {
        List<Integer> lst = new ArrayList<Integer>();
        for (int k : this.keySet()) {
            lst.add(k);
        }
        return lst;
    }

    /**
     * Returns all data for this TimeSeries (in any order).
     * Must be in the same order as years().
     */
    public List<Double> data() {
        List<Double> lst = new ArrayList<Double>();
        for (int k : this.keySet()) {
            lst.add(this.get(k));
        }
        return lst;
    }

    /**
     * Returns the yearwise sum of this TimeSeries with the given TS. In other words, for
     * each year, sum the data from this TimeSeries with the data from TS. Should return a
     * new TimeSeries (does not modify this TimeSeries).
     */
    public TimeSeries plus(TimeSeries ts) {
        TimeSeries time = new TimeSeries();
        for (int x : this.keySet()) {
            if (ts.containsKey(x)) {
                time.put(x, (this.get(x) + ts.get(x)));
            } else {
                time.put(x, this.get(x));
            }
        }
        for (int y : ts.keySet()) {
            if (!time.containsKey(y)) {
                time.put(y, ts.get(y));
            }
        }
        return time;
    }

    /**
     * Returns the quotient of the value for each year this TimeSeries divided by the
     * value for the same year in TS. If TS is missing a year that exists in this TimeSeries,
     * throw an IllegalArgumentException. If TS has a year that is not in this TimeSeries, ignore it.
     * Should return a new TimeSeries (does not modify this TimeSeries).
     */
    public TimeSeries dividedBy(TimeSeries ts) {
        TimeSeries time = new TimeSeries();
        for (int x : this.keySet()) {
            if (ts.containsKey(x)) {
                time.put(x, (this.get(x) / ts.get(x)));
            } else {
                throw new IllegalArgumentException();
            }
        }
        return time;
    }
}






