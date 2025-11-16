package com.michirru.testinggame.utils;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class CollisionUtils {

    private static final Vector2 tmp = new Vector2();

    public static void separate(Rectangle a, Rectangle b, Vector2 posA, Vector2 posB) {
        if (!a.overlaps(b)) return;

        // Compute the overlap on X and Y axes
        float overlapX = Math.min(a.x + a.width, b.x + b.width) - Math.max(a.x, b.x);
        float overlapY = Math.min(a.y + a.height, b.y + b.height) - Math.max(a.y, b.y);

        // Push along the smallest overlap axis
        if (overlapX < overlapY) {
            if (a.x < b.x) {
                posA.x -= overlapX / 2f;
                posB.x += overlapX / 2f;
            } else {
                posA.x += overlapX / 2f;
                posB.x -= overlapX / 2f;
            }
        } else {
            if (a.y < b.y) {
                posA.y -= overlapY / 2f;
                posB.y += overlapY / 2f;
            } else {
                posA.y += overlapY / 2f;
                posB.y -= overlapY / 2f;
            }
        }
    }
}