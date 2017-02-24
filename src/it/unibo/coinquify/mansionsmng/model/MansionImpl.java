package it.unibo.coinquify.mansionsmng.model;

import java.io.Serializable;
import java.time.DayOfWeek;

import it.unibo.coinquify.utils.Time;

/**
 * mansion implementation.
 */
public class MansionImpl implements Mansion, Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private Time startTime;
    private Time endTime;
    private final String name;
    private final DayOfWeek dayOfWeek;

    // POSSIBILI MANSIONI:
    // Pulizia di “tutto”, rifacimento di letti, approvvigionamento di
    // provviste, di abiti e medicine, cucina, riordino, assistenza di ogni di
    // ogni tipo, abbellimenti (fiori, arredamento…), lavaggi vari, stiratura,
    // aiuto a compiti, commissioni, pagamento bollette
    /**
     * 
     * @param name
     *            of mansion
     * @param startTime
     *            of mansion
     * @param endTime
     *            of mansion
     * @param dayOfWeek
     *            of mansion
     */
    public MansionImpl(final String name, final Time startTime, final Time endTime, final DayOfWeek dayOfWeek) {
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
        this.dayOfWeek = dayOfWeek;
    }

    @Override
    public Time getStartTime() {
        return startTime;
    }

    @Override
    public Time getEndTime() {
        return endTime;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setStartTime(final Time startTime) {
        this.startTime = startTime;
    }

    @Override
    public void setEndTime(final Time endTime) {
        this.endTime = endTime;
    }

    @Override
    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }
}
