package com.doubletuck.gym.common.model;

import lombok.Getter;
import org.apache.commons.lang3.Strings;

@Getter
public enum AcademicYear {

    FR("Freshman", "Fr.", "Fy."),
    REDSHIRT_FR("Redshirt Freshman", "R-Fr.", "RS Fr.", "R-Freshman", "RS-Freshman"),
    SO("Sophomore", "So."),
    REDSHIRT_SO("Redshirt Sophomore", "R-So.", "RS So.", "R-Sophomore", "RS-Sophomore"),
    JR("Junior", "Jr."),
    REDSHIRT_JR("Redshirt Junior", "R-Jr.", "RS Jr.", "R-Junior", "RS-Junior"),
    SR("Senior", "Sr."),
    REDSHIRT_SR("Redshirt Senior", "R-Sr.", "RS Sr.", "R-Senior", "RS-Senior"),
    REDSHIRT_FIFTH_YR("Redshirt Fifth Year"),
    GR("Graduate Student", "Graduate", "Gr.", "Grad."),
    REDSHIRT("Redshirt", "Rs.", "Medical Redshirt"),
    FIRST_YR("First Year", "1st"),
    SECOND_YR("Second Year", "2nd"),
    THIRD_YR("Third Year", "3rd"),
    FOURTH_YR("Fourth Year", "4th"),
    FIFTH_YR("Fifth Year", "5th-Year Senior", "5th", "Fifth", "5th Year"),
    SIXTH_YR("Sixth Year", "6th");

    private final String longName;
    private final String[] otherNames;

    AcademicYear(String longName, String... otherNames) {
        this.longName = longName;
        this.otherNames = otherNames;
    }

    /**
     * Returns the academic year enum that matches the given text.
     *
     * @param   text The academic year code or name.
     * @return  The AcademicYear enum that matches the given text or
     *          null if no matches are found.
     */
    public static AcademicYear find(String text) {
        if (text != null && !text.isBlank()) {
            text = text.trim();
            for (AcademicYear AcademicYear : values()) {
                if (AcademicYear.name().equalsIgnoreCase(text) ||
                        AcademicYear.longName.equalsIgnoreCase(text) ||
                        Strings.CI.equalsAny(text, AcademicYear.otherNames)) {
                    return AcademicYear;
                }
            }
        }
        return null;
    }
}
