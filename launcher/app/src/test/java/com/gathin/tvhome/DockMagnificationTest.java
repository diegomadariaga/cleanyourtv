package com.gathin.tvhome;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class DockMagnificationTest {

    @Test
    public void waveScalesDropSymmetricallyFromFocusedTile() {
        assertEquals(DockMagnification.FOCUS_SCALE, DockMagnification.scaleFor(2, 2), 0.0001f);
        assertEquals(DockMagnification.NEIGHBOR_1_SCALE, DockMagnification.scaleFor(1, 2), 0.0001f);
        assertEquals(DockMagnification.NEIGHBOR_1_SCALE, DockMagnification.scaleFor(3, 2), 0.0001f);
        assertEquals(DockMagnification.NEIGHBOR_2_SCALE, DockMagnification.scaleFor(0, 2), 0.0001f);
        assertEquals(DockMagnification.NEIGHBOR_2_SCALE, DockMagnification.scaleFor(4, 2), 0.0001f);
        assertEquals(1f, DockMagnification.scaleFor(5, 2), 0.0001f);
    }

    @Test
    public void neighborsShiftOutwardAwayFromFocusedTile() {
        assertEquals(0f, DockMagnification.shiftDpFor(2, 2), 0.0001f);
        assertEquals(-DockMagnification.NEIGHBOR_1_SHIFT_DP, DockMagnification.shiftDpFor(1, 2), 0.0001f);
        assertEquals(DockMagnification.NEIGHBOR_1_SHIFT_DP, DockMagnification.shiftDpFor(3, 2), 0.0001f);
        assertEquals(-DockMagnification.NEIGHBOR_2_SHIFT_DP, DockMagnification.shiftDpFor(0, 2), 0.0001f);
        assertEquals(DockMagnification.NEIGHBOR_2_SHIFT_DP, DockMagnification.shiftDpFor(4, 2), 0.0001f);
        assertEquals(DockMagnification.NEIGHBOR_3_SHIFT_DP, DockMagnification.shiftDpFor(5, 2), 0.0001f);
        assertEquals(0f, DockMagnification.shiftDpFor(5, 0), 0.0001f);
    }

    @Test
    public void liftAndZOrderPeakAtFocusedTile() {
        assertEquals(-DockMagnification.FOCUS_LIFT_DP, DockMagnification.liftDpFor(2, 2), 0.0001f);
        assertEquals(-DockMagnification.NEIGHBOR_1_LIFT_DP, DockMagnification.liftDpFor(1, 2), 0.0001f);
        assertEquals(-DockMagnification.NEIGHBOR_2_LIFT_DP, DockMagnification.liftDpFor(0, 2), 0.0001f);
        assertEquals(0f, DockMagnification.liftDpFor(5, 2), 0.0001f);

        assertEquals(DockMagnification.FOCUS_Z_DP, DockMagnification.zDpFor(2, 2), 0.0001f);
        assertEquals(DockMagnification.NEIGHBOR_1_Z_DP, DockMagnification.zDpFor(3, 2), 0.0001f);
        assertEquals(DockMagnification.NEIGHBOR_2_Z_DP, DockMagnification.zDpFor(4, 2), 0.0001f);
        assertEquals(0f, DockMagnification.zDpFor(5, 2), 0.0001f);
    }

    @Test
    public void unfocusedDockResetsAllTransforms() {
        for (int pos = 0; pos < 6; pos++) {
            assertEquals(1f, DockMagnification.scaleFor(pos, -1), 0.0001f);
            assertEquals(0f, DockMagnification.shiftDpFor(pos, -1), 0.0001f);
            assertEquals(0f, DockMagnification.liftDpFor(pos, -1), 0.0001f);
            assertEquals(0f, DockMagnification.zDpFor(pos, -1), 0.0001f);
        }
    }
}
