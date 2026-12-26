package com.doubletuck.gym.common.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CollegeTest {

    @Test
    public void findInputIsBlank () {
        assertNull(College.find(""), "Empty string");
        assertNull(College.find("      "), "Multiple blanks in string");
    }

    @Test
    public void findInputIsNull() {
        assertNull(College.find(null));
    }

    @Test
    public void findMatchingEnumDoesNotExist() {
        assertNull(College.find("BOGUS"));
    }

    @Test
    public void findCaseInsensitiveMatching() {
        assertEquals(College.GEORGEWASHINGTON, College.find("GEORGEWASHINGTON"), "All upper case");
        assertEquals(College.GEORGEWASHINGTON, College.find("georgewashington"), "All lower case");
        assertEquals(College.GEORGEWASHINGTON, College.find("GeorgeWashington"), "Mixed case");
    }

    @Test
    public void firstSeasonIsNotAfterLastSeason() {
        for (College college : College.values()) {
            if (college.getFirstSeason() != null && college.getLastSeason() != null) {
                assertTrue(college.getFirstSeason() <= college.getLastSeason(), college.name());
            }
        }
    }

    @Test
    public void seasonsDefaultToUnknown() {
        assertNull(College.YALE.getFirstSeason());
        assertNull(College.YALE.getLastSeason());
        assertTrue(College.YALE.hasTeamIn(1970));
        assertTrue(College.YALE.hasTeamIn(2100));
    }

    @Test
    public void hasTeamInFromFirstSeason() {
        assertEquals(2024, College.CLEMSON.getFirstSeason());
        assertNull(College.CLEMSON.getLastSeason());
        assertFalse(College.CLEMSON.hasTeamIn(2023), "Before the first season");
        assertTrue(College.CLEMSON.hasTeamIn(2024), "First season");
        assertTrue(College.CLEMSON.hasTeamIn(2100), "No last season");
    }

    @Test
    public void hasTeamInUntilLastSeason() {
        assertNull(College.IOWASTATE.getFirstSeason());
        assertEquals(2026, College.IOWASTATE.getLastSeason());
        assertTrue(College.IOWASTATE.hasTeamIn(1970), "No first season");
        assertTrue(College.IOWASTATE.hasTeamIn(2026), "Last season");
        assertFalse(College.IOWASTATE.hasTeamIn(2027), "After the last season");
    }

    @Test
    public void hasTeamInBetweenFirstAndLastSeasons() {
        assertFalse(College.FISK.hasTeamIn(2022));
        assertTrue(College.FISK.hasTeamIn(2023));
        assertTrue(College.FISK.hasTeamIn(2026));
        assertFalse(College.FISK.hasTeamIn(2027));
    }

    @Test
    public void findCollegesWithoutRosterScrapers() {
        assertEquals(College.MASSACHUSETTS, College.find("massachusetts"));
        assertEquals(College.TEXASSTATE, College.find("texasstate"));
        assertFalse(College.TEXASSTATE.hasTeamIn(2027));
        assertTrue(College.TEXASSTATE.hasTeamIn(2028));
    }
}
