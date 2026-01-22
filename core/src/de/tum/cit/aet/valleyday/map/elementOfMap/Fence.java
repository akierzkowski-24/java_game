package de.tum.cit.aet.valleyday.map.elementOfMap;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

public class Fence extends ElementWithHitbox {

    private final int MapX;
    private final int MapY;

    public Fence(World world, int x, int y, int MapX, int MapY) {
        super(world, x, y);
        this.MapX = MapX;
        this.MapY = MapY;
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        int x = (int) (super.getX());
        int y = (int) (super.getY());
        if (x == 0 && y == 0) {
            return Textures.FENCE_BL;
        }
        if (x == 0 && y == MapY - 1) {
            return Textures.FENCE_TL;
        }
        if (x == MapX - 1 && y == MapY - 1) {
            return Textures.FENCE_TR;
        }
        if (x == MapX - 1 && y == 0) {
            return Textures.FENCE_BR;
        }
        if (x == 0) {
            return Textures.FENCE_MR;
        }
        if (x == MapX - 1) {
            return Textures.FENCE_ML;
        }

        return Textures.FENCE_MM;
    }

}
