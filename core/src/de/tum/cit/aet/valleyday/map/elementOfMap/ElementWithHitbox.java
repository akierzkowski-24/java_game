package de.tum.cit.aet.valleyday.map.elementOfMap;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.map.loading.Position;
import de.tum.cit.aet.valleyday.texture.Drawable;

/**
 * Base class for map elements that occupy a tile and have a Box2D hitbox.
 * 
 * Used for static objects like chests, debris, rocks, fences, etc.
 * These elements block movement and are rendered at a fixed tile position.
 */
public abstract class ElementWithHitbox implements Drawable {

    private final int x;
    private final int y;
    // stores the body as a variable so we can access (delete) it later for Debris subclass
    protected Body body;

    /**
     * Creates a static map element with a hitbox at the given tile position.
     *
     * @param world Box2D world used for physics and collisions
     * @param x     x tile coordinate
     * @param y     y tile coordinate
     */
    public ElementWithHitbox(World world, int x, int y) {
        this.x = x;
        this.y = y;
        createHitbox(world);
    }
    /**
     * Creates a static Box2D hitbox aligned to the tile grid.
     * The hitbox is a 1x1 square centered on the tile.
     */
    private void createHitbox(World world) {
        // BodyDef is like a blueprint for the movement properties of the body.
        BodyDef bodyDef = new BodyDef();
        // Static bodies never move, but static bodies can collide with them.
        bodyDef.type = BodyDef.BodyType.StaticBody;
        // Set the initial position of the body.
        bodyDef.position.set(this.x, this.y);
        // Create the body in the world using the body definition.
        this.body = world.createBody(bodyDef);
        // Now we need to give the body a shape so the physics engine knows how to
        // collide with it.
        // We'll use a polygon shape for the chest.
        PolygonShape box = new PolygonShape();
        // Make the polygon a square with a side length of 1 tile.
        box.setAsBox(0.5f, 0.5f);
        // Attach the shape to the body as a fixture.
        body.createFixture(box, 1.0f);
        // We're done with the shape, so we should dispose of it to free up memory.
        box.dispose();
        // Set the chest as the user data of the body so we can look up the chest from
        // the body later.
        body.setUserData(this);
    }

    /**
     * Returns the texture that should be rendered for this element.
     * Implemented by concrete subclasses.
     *
     * @return texture region for rendering
     */
    @Override
    public abstract TextureRegion getCurrentAppearance();

    @Override
    public float getX() {
        return x;
    }

    @Override
    public float getY() {
        return y;
    }

    /**
     * Returns the logical tile position of this element.
     *
     * @return tile position as a Position object
     */
    public Position getPosition(){
        return new Position(x, y);
    }

}
