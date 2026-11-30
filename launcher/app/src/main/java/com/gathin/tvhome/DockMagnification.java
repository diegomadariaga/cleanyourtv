package com.gathin.tvhome;

/**
 * macOS-style dock magnification wave math (pure static methods, JVM-testable).
 */
final class DockMagnification {

    static final float FOCUS_SCALE = 1.38f;
    static final float NEIGHBOR_1_SCALE = 1.15f;
    static final float NEIGHBOR_2_SCALE = 1.04f;

    static final float FOCUS_LIFT_DP = 14f;
    static final float NEIGHBOR_1_LIFT_DP = 6f;
    static final float NEIGHBOR_2_LIFT_DP = 1.5f;

    static final float NEIGHBOR_1_SHIFT_DP = 19f;
    static final float NEIGHBOR_2_SHIFT_DP = 17f;
    static final float NEIGHBOR_3_SHIFT_DP = 6f;

    static final float FOCUS_Z_DP = 16f;
    static final float NEIGHBOR_1_Z_DP = 8f;
    static final float NEIGHBOR_2_Z_DP = 2f;

    private DockMagnification() {}

    static float scaleFor(int pos, int focusedDockPos) {
        if (focusedDockPos < 0 || pos < 0) return 1f;
        int dist = Math.abs(pos - focusedDockPos);
        if (dist == 0) return FOCUS_SCALE;
        if (dist == 1) return NEIGHBOR_1_SCALE;
        if (dist == 2) return NEIGHBOR_2_SCALE;
        return 1f;
    }

    /** Horizontal offset in dp: neighbors slide gently outward to make room for the magnified tile. */
    static float shiftDpFor(int pos, int focusedDockPos) {
        if (focusedDockPos < 0 || pos < 0 || pos == focusedDockPos) return 0f;
        int diff = pos - focusedDockPos;
        int dist = Math.abs(diff);
        float sign = diff < 0 ? -1f : 1f;
        if (dist == 1) return sign * NEIGHBOR_1_SHIFT_DP;
        if (dist == 2) return sign * NEIGHBOR_2_SHIFT_DP;
        if (dist == 3) return sign * NEIGHBOR_3_SHIFT_DP;
        return 0f;
    }

    /** Vertical translation in dp (negative lifts upward, anchoring growth near the dock bottom). */
    static float liftDpFor(int pos, int focusedDockPos) {
        if (focusedDockPos < 0 || pos < 0) return 0f;
        int dist = Math.abs(pos - focusedDockPos);
        if (dist == 0) return -FOCUS_LIFT_DP;
        if (dist == 1) return -NEIGHBOR_1_LIFT_DP;
        if (dist == 2) return -NEIGHBOR_2_LIFT_DP;
        return 0f;
    }

    /** Z-elevation in dp so the focused tile draws above its neighbors inside RecyclerView. */
    static float zDpFor(int pos, int focusedDockPos) {
        if (focusedDockPos < 0 || pos < 0) return 0f;
        int dist = Math.abs(pos - focusedDockPos);
        if (dist == 0) return FOCUS_Z_DP;
        if (dist == 1) return NEIGHBOR_1_Z_DP;
        if (dist == 2) return NEIGHBOR_2_Z_DP;
        return 0f;
    }
}
