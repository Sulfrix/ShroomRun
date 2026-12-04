package com.sulfrix.shroomrun.entities.item;

import com.sulfrix.shroomrun.entities.Projectile;
import com.sulfrix.sulfur.lib.animation.AtlasSprite;
import processing.core.PGraphics;
import processing.core.PVector;

public class TestPistol extends Item {

    public double lastShot = 0;

    public TestPistol(PVector pos) {
        super(pos, AtlasSprite.use("shroomgibs.png", 6).images[0]);
    }

    @Override
    public void updateHeld(double timescale) {
        if (holder.world.input.getActionPressed("fire") && holder.world.time > lastShot+10) {
            holder.velocity.add(new PVector(-3, -1));
            holder.world.AddEntity(new Projectile(holder.position.copy(), 3, 90, new PVector(30, 0), 50, holder.team, holder, 0.6f), "util");
            lastShot = holder.world.time;
        }
    }

    @Override
    public void drawHeld(double timescale, PGraphics g) {
        g.circle(0, 0, 5);
    }
}
