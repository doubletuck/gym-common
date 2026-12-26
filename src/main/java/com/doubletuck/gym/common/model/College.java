package com.doubletuck.gym.common.model;

/**
 * A college with a women's gymnastics program.
 *
 * <p>A season is named by its spring year: {@code 2027} is the 2026-27
 * season. Each college may record the first and last seasons its program
 * competed. A null first season means the program started before the
 * seasons on record, or the start is not known; a null last season means
 * the program is still active, or the end is not known.
 */
public enum College {

    AIRFORCE,
    ALABAMA,
    ALASKA,
    ARIZONA,
    ARIZONASTATE,
    ARKANSAS,
    AUBURN,
    BALLSTATE,
    BOISESTATE,
    BOWLINGGREENSTATE,
    BRIDGEPORT,
    BRIGHAMYOUNG,
    BROCKPORT,
    BROWN,
    CENTENARY,
    CENTRALMICHIGAN,
    CLEMSON(2024, null),
    CORNELL,
    DENVER,
    EASTERNMICHIGAN,
    FISK(2023, 2026),
    FLORIDA,
    GEORGEWASHINGTON,
    GEORGIA,
    GREENVILLE,
    GUSTAVUSADOLPHUS,
    HAMLINE,
    ILLINOIS,
    ILLINOISSTATE,
    IOWA,
    IOWASTATE(null, 2026),
    ITHACA,
    KENTSTATE,
    KENTUCKY,
    LIU,
    LSU,
    MASSACHUSETTS(null, 2002),
    MICHIGAN,
    MICHIGANSTATE,
    MINNESOTA,
    MISSOURI,
    NCSTATE,
    NEBRASKA,
    NEWHAMPSHIRE,
    NORTHERNILLINOIS,
    OHIOSTATE,
    OKLAHOMA,
    OREGONSTATE,
    PENNSTATE,
    PITTSBURGH,
    RHODEISLAND,
    RUTGERS,
    SACRAMENTOSTATE,
    SANJOSESTATE,
    SIMPSON,
    SOUTHEASTMISSOURI,
    SOUTHERNCONN,
    SOUTHERNUTAH,
    SPRINGFIELD,
    STANFORD,
    SUNYCORTLAND,
    TEMPLE,
    TEXASSTATE(2028, null),
    TEXASWOMANS,
    TOWSON,
    UCBERKELEY,
    UCDAVIS,
    UCLA,
    UMDCOLLEGEPARK,
    UNCCHAPELHILL,
    UPENN,
    URSINUS,
    UTAH,
    UTAHSTATE,
    UTICA,
    UWEAUCLAIRE,
    UWLACROSSE,
    UWOSHKOSH,
    UWSTOUT,
    UWWHITEWATER,
    WASHINGTON,
    WESTCHESTER,
    WESTERNMICHIGAN,
    WESTVIRGINIA,
    WILBERFORCE,
    WILLIAMMARY,
    WINONASTATE,
    YALE;

    /** The spring year of the program's first season, or null if not known. */
    private final Integer firstSeason;

    /** The spring year of the program's last season, or null if it is still active or not known. */
    private final Integer lastSeason;

    College() {
        this(null, null);
    }

    College(Integer firstSeason, Integer lastSeason) {
        this.firstSeason = firstSeason;
        this.lastSeason = lastSeason;
    }

    /**
     * Returns the spring year of the program's first season.
     *
     * @return  The first season, or null if it is not known.
     */
    public Integer getFirstSeason() {
        return firstSeason;
    }

    /**
     * Returns the spring year of the program's last season.
     *
     * @return  The last season, or null if the program is still active
     *          or its end is not known.
     */
    public Integer getLastSeason() {
        return lastSeason;
    }

    /**
     * Tells whether the college had a team in the given season, as far as
     * its first and last seasons are known. A season is outside the
     * program only if it is before a known first season or after a known
     * last season.
     *
     * @param   season The season, named by its spring year (2027 is the
     *          2026-27 season).
     * @return  False if the season is before the first season or after
     *          the last season; true otherwise.
     */
    public boolean hasTeamIn(int season) {
        return (firstSeason == null || season >= firstSeason)
                && (lastSeason == null || season <= lastSeason);
    }

    /**
     * Finds the enum that whose name is equivalent to the given text
     * value irrespective of casing.
     *
     * @param   text The string name of the enum constant.
     * @return  The enum that has a name that matches the given text
     *          input regardlenss of casing. Returns null if no matches
     *          are found.
     */
    public static College find(String text) {

        if (text != null && !text.isBlank()) {
            text = text.trim();
            for (College college : College.values()) {
                if (college.name().equalsIgnoreCase(text)) {
                    return college;
                }
            }
        }

        return null;
    }
}
