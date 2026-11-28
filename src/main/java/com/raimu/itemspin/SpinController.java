package com.raimu.itemspin;

/** Client-only animation state shared by the key handler and held-item renderer. */
public final class SpinController {
    private static float angle;
    private static boolean keyWasDown;
    private static boolean finishingTap;
    private static int heldTicks;
    private static boolean spinning;

    private SpinController() {}

    public static void tick(boolean keyDown) {
        if (keyDown && !keyWasDown) {
            angle = 0.0f;
            heldTicks = 0;
            finishingTap = false;
            spinning = true;
        }

        if (keyDown) {
            heldTicks++;
            spinning = true;
            angle += 30.0f;
            if (angle >= 360.0f) angle %= 360.0f;
        } else if (keyWasDown) {
            // A quick tap completes exactly one full turn after the key is released.
            // A longer hold stops at the current rotation when released.
            if (heldTicks <= 2) {
                finishingTap = true;
                spinning = true;
            } else {
                finishingTap = false;
                spinning = false;
            }
        } else if (finishingTap) {
            angle += 30.0f;
            if (angle >= 360.0f) {
                angle = 0.0f;
                finishingTap = false;
                spinning = false;
            }
        }

        keyWasDown = keyDown;
    }

    public static float getAngle() {
        return angle;
    }
}
