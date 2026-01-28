package de.tum.cit.aet.valleyday.map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.ValleyDayGame;
import de.tum.cit.aet.valleyday.audio.SoundEffect;
import de.tum.cit.aet.valleyday.map.animals.Animal;
import de.tum.cit.aet.valleyday.map.animals.Birdy;
import de.tum.cit.aet.valleyday.map.animals.Chicken;
import de.tum.cit.aet.valleyday.map.animals.Snail;
import de.tum.cit.aet.valleyday.map.elementOfMap.Chest;
import de.tum.cit.aet.valleyday.map.elementOfMap.Debris;
import de.tum.cit.aet.valleyday.map.elementOfMap.Fence;
import de.tum.cit.aet.valleyday.map.elementOfMap.Rock;
import de.tum.cit.aet.valleyday.map.item.BonusTime;
import de.tum.cit.aet.valleyday.map.item.Crop;
import de.tum.cit.aet.valleyday.map.item.Entrance;
import de.tum.cit.aet.valleyday.map.item.Exit;
import de.tum.cit.aet.valleyday.map.item.Fertilizer;
import de.tum.cit.aet.valleyday.map.item.PathTile;
import de.tum.cit.aet.valleyday.map.item.Scarecrow;
import de.tum.cit.aet.valleyday.map.item.Shovel;
import de.tum.cit.aet.valleyday.map.item.Soil;
import de.tum.cit.aet.valleyday.map.item.SpeedBoost;
import de.tum.cit.aet.valleyday.map.item.WateringCan;
import de.tum.cit.aet.valleyday.map.loading.ItemUnderDebris;
import de.tum.cit.aet.valleyday.map.loading.MapBlueprint;
import de.tum.cit.aet.valleyday.map.loading.Position;

/**
 * Represents the game map.
 * Holds all the objects and entities in the game.
 */
public class GameMap {

    // A static block is executed once when the class is referenced for the first
    // time.
    static {
        // Initialize the Box2D physics engine.
        com.badlogic.gdx.physics.box2d.Box2D.init();
    }

    // Box2D physics simulation parameters (you can experiment with these if you
    // want, but they work well as they are)
    /**
     * The time step for the physics simulation.
     * This is the amount of time that the physics simulation advances by in each
     * frame.
     * It is set to 1/refreshRate, where refreshRate is the refresh rate of the
     * monitor, e.g., 1/60 for 60 Hz.
     */
    private static final float TIME_STEP = 1f / Gdx.graphics.getDisplayMode().refreshRate;
    /** The number of velocity iterations for the physics simulation. */
    private static final int VELOCITY_ITERATIONS = 6;
    /** The number of position iterations for the physics simulation. */
    private static final int POSITION_ITERATIONS = 2;
    /**
     * The accumulated time since the last physics step.
     * We use this to keep the physics simulation at a constant rate even if the
     * frame rate is variable.
     */
    private float physicsTime = 0;

    /** The game, in case the map needs to access it. */
    private final ValleyDayGame game;
    /** The Box2D world for physics simulation. */
    private final World world;

    // Game objects
    private final Player player;

    private final Chest chest;
    private final Entrance entrance;
    private final List<Crop> crops = new ArrayList<>();

    private final Soil[][] soil;
    // The map blueprint
    private final MapBlueprint blueprint;

    private final List<Animal> animals = new ArrayList<>();

    // debris tiles array contains positions of debrises on X x Y
    private Debris[][] debrisTiles;
    // debris Rock tiles array contains positions of Rocks(types of debris) on X x Y
    private Rock[][] rockTiles;
    // fence tiles array contains positions of fences on X x Y
    private Fence[][] fenceTiles;
    // patht tiles array contains boolean of where our generated pathTiles are
    private PathTile[][] pathTiles;
    // Saves an int which indicates how many plants have been harvested;
    private int plantsHarvested = 0;
    // Amount of crops needed to be harvested by the end of day
    private int harvestQuota = 1;
    // if the player has planted the carrot seed
    private boolean carrotSeed = false;
    private boolean music = false;

    // lists containing items under debris (not visible at first)
    private final List<Fertilizer> fertilizers = new ArrayList<>();
    private final List<WateringCan> wateringCans = new ArrayList<>();
    private Shovel shovel;
    private Exit exit;
    private final List<BonusTime> bonusTimes = new ArrayList<>();
    private final List<SpeedBoost> speedBoosts = new ArrayList<>();
    private final List<Scarecrow> scarecrows = new ArrayList<>();

    // how much time is remaining to finish the game
    private float remainingDaylight = 300f;

    // counter for animal Despawning after being shooed
    private final java.util.Map<Animal, Float> shooDespawnTimers = new java.util.HashMap<>();
    private static final float SHOO_DESPAWN_TIME = 5f;

    /**
     * Creates a new game map from a parsed map blueprint.
     * The blueprint defines entrance, fences, debris, animals and hidden items.
     * This constructor initializes all map tiles, spawns entities,
     * generates debris and rocks, and ensures the shovel is reachable.
     *
     * @param game the main game instance
     * @param blueprint the parsed map data from the properties file
     * @throws IllegalStateException if no entrance tile is defined
     */
    public GameMap(ValleyDayGame game, MapBlueprint blueprint) {
        this.game = game;
        this.world = new World(Vector2.Zero, true);
        this.blueprint = blueprint;
        System.out.println("--- Hidden Items Locations ---");
        blueprint.getItemsUnderDebris().forEach((position, item) -> {
            System.out.println("Item: " + item + " located at X: " + position.getX() + ", Y: " + position.getY());
        });

        Position start = blueprint.getEntrance();
        if (start == null) {
            throw new IllegalStateException("Entrance does not exist");
        }
        this.player = new Player(this.world, start.getX(), start.getY());
        this.chest = new Chest(world, start.getX() + 1, start.getY());
        this.entrance = new Entrance(start.getX(), start.getY());
        this.scarecrows.add(new Scarecrow(chest.getX(), chest.getY(), false));

        List<Position> animalPositions = blueprint.getAnimalSpawnPositions();

        int n = animalPositions.size();
        int index = 0;

        // make sure each animal exists at least once (if possible)
        if (n > 0)
            animals.add(new Snail(world, animalPositions.get(index++).getX(), animalPositions.get(index - 1).getY(),
                    player));
        if (n > 1)
            animals.add(new Birdy(world, animalPositions.get(index++).getX(), animalPositions.get(index - 1).getY(),
                    player));
        if (n > 2)
            animals.add(new Chicken(world, animalPositions.get(index++).getX(), animalPositions.get(index - 1).getY(),
                    player));

        // remaining positions random animals
        for (; index < n; index++) {
            Position p = animalPositions.get(index);
            Animal animal;

            switch ((int) (Math.random() * 3)) {
                case 0 -> animal = new Snail(world, p.getX(), p.getY(), player);
                case 1 -> animal = new Birdy(world, p.getX(), p.getY(), player);
                default -> animal = new Chicken(world, p.getX(), p.getY(), player);
            }

            animals.add(animal);
        }

        int w = blueprint.getWidth();
        int h = blueprint.getHeight();
        // Creates boolean array of widths and heights of the whole map size
        this.debrisTiles = new Debris[w][h];
        this.fenceTiles = new Fence[w][h];
        this.rockTiles = new Rock[w][h];
       
        
        for (Position p : blueprint.getFences()) {
            fenceTiles[p.getX()][p.getY()] = new Fence(world, p.getX(), p.getY(), blueprint.getWidth(),
                    blueprint.getHeight());
        }
        Position shovelPos = findShovelPos(blueprint);
        // Generates rocks and debris while ensuring the shovel is always reachable.
        // Falls back to no rocks if needed.
        final int MAX_ATTEMPTS = 30;
        for (int attempt = 0; attempt < MAX_ATTEMPTS; attempt++) {

            // 1) clear previous attempt (arrays + bodies)
            for (Position p : blueprint.getDebris()) {
                int x = p.getX();
                int y = p.getY();

                if (rockTiles[x][y] != null) {
                    rockTiles[x][y].destroyBody(world);
                    rockTiles[x][y] = null;
                }
                if (debrisTiles[x][y] != null) {
                    debrisTiles[x][y].destroyBody(world);
                    debrisTiles[x][y] = null;
                }
            }

            // 2) generate rocks/debris ONCE
           for (Position p : blueprint.getDebris()) {
            int x = p.getX();
            int y = p.getY();

            ItemUnderDebris item = blueprint.getItemsUnderDebris().get(p);

            // 🚨 ABSOLUTE RULE: shovel tile + neighbors are ALWAYS sand
            if (isOnOrNextTo(shovelPos, x, y)) {
                debrisTiles[x][y] = new Debris(world, x, y, item);
                continue;
            }

            // everything else may randomize
            if (Math.random() < 0.25) {
                rockTiles[x][y] = new Rock(world, x, y, item);
            } else {
                debrisTiles[x][y] = new Debris(world, x, y, item);
            }
        }
            // 3) extra safety: remove any rock near shovel (in case anything slipped)
            forceNoRocksNearShovel(shovelPos);

            // 4) accept layout if reachable
            if (isShovelReachable(blueprint, rockTiles, fenceTiles)) {
                break;
            }

            // 5) last fallback: no rocks at all
            if (attempt == MAX_ATTEMPTS - 1) {
                for (Position p : blueprint.getDebris()) {
                    int x = p.getX();
                    int y = p.getY();

                    if (rockTiles[x][y] != null) {
                        rockTiles[x][y].destroyBody(world);
                        rockTiles[x][y] = null;
                    }
                    if (debrisTiles[x][y] != null) {
                        debrisTiles[x][y].destroyBody(world);
                        debrisTiles[x][y] = null;
                    }

                    ItemUnderDebris item = blueprint.getItemsUnderDebris().get(p);
                    debrisTiles[x][y] = new Debris(world, x, y, item);
                }
            }
        }

        this.soil = new Soil[w][h];
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                this.soil[x][y] = new Soil(x, y, this);
            }
        }
        // rough estimate for a quota
        harvestQuota = (w*h) / 20;
        generatePaths();


    }

    /**
     * Updates the game state. This is called once per frame.
     * Every dynamic object in the game should update its state here.
     * 
     * @param frameTime the time that has passed since the last update
     */
    public void tick(float frameTime) {
        remainingDaylight -= frameTime;

        this.player.tick(frameTime);

        for (Crop crop : crops) {
            crop.tick(frameTime);
        }

        for (Animal animal : animals) {

            animal.tick(frameTime, this);
            animal.animalShooCheck();
            animal.animalDestroyCrop(this);

            // if collide change the flag
            if (isColliding(player, animal)) {
                // System.out.println("Collision with " + animal.getClass().getSimpleName());
                player.setEncounteredAnimal(true);
            }
        }
        // fancy lambda that removes dead animals after the function - if some animal is
        // dead it is removed
        animals.removeIf(animal -> !animal.isAlive());

        for (Animal animal : animals) {
            // Start + run despawn timer once the animal is "shooed" (not alive)
            if (!animal.isAlive()) {
                shooDespawnTimers.putIfAbsent(animal, SHOO_DESPAWN_TIME);
                shooDespawnTimers.put(animal, shooDespawnTimers.get(animal) - frameTime);

                if (shooDespawnTimers.get(animal) <= 0f) {
                    animal.destroyBody(world);
                }
            }
        }

        // Remove animals that finished their timer
        animals.removeIf(a -> shooDespawnTimers.containsKey(a) && shooDespawnTimers.get(a) <= 0f);

        if (this.player.isRemovingDebris()) {
            interactWithDebris(this.player.facingTile());
        }

       

        doPhysicsStep(frameTime);

    }

    /**
     * Performs as many physics steps as necessary to catch up to the given frame
     * time.
     * This will update the Box2D world by the given time step.
     * 
     * @param frameTime Time since last frame in seconds
     */
    private void doPhysicsStep(float frameTime) {
        this.physicsTime += frameTime;
        while (this.physicsTime >= TIME_STEP) {
            this.world.step(TIME_STEP, VELOCITY_ITERATIONS, POSITION_ITERATIONS);
            this.physicsTime -= TIME_STEP;
        }
    }

    /**
     * Checks whether the player is colliding with an animal.
     *
     * @param p the player
     * @param a the animal
     * @return true if the player and animal overlap
     */
    private boolean isColliding(Player p, Animal a) {
        if (!a.isAlive())
            return false; // Don't collide with dead animals

        float dx = p.getX() - a.getX();
        float dy = p.getY() - a.getY();

        float distSquared = dx * dx + dy * dy;

        // the radius of the player is 0.3 and animal 0.48 -> square ~ 0.6
        float collisionThresholdSquared = 0.6f;

        return distSquared < collisionThresholdSquared;
    }

    /**
     * Removes debris or rocks on the tile the player is facing.
     * Sand can always be removed, rocks require a shovel.
     * Hidden items are spawned when the tile is cleared.
     *
     * @param pos tile position the player interacts with
     */
    public void interactWithDebris(Position pos) {
        int x = pos.getX();
        int y = pos.getY();

        Debris debris = debrisTiles[x][y];
        Rock rock = rockTiles[x][y];

        // 1. Logic WHILE holding the key
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            // Sounds for removing sand debris (with shovel vs without shovel)
            if (debris != null) {

                if (!music && player.hasShovel()) {
                    System.out.println("play sand_shovel");
                    SoundEffect.SHOVEL_SAND_REMOVE.play();
                    music = true; // Mark as playing

                }

                else if (!music) {
                    System.out.println("play sand");
                    SoundEffect.SAND_REMOVE.play();
                    music = true; // Mark as playing
                }

            }
            // Sounds for removing rock debris

            else if (rock != null) {

                if (!music && player.hasShovel()) {
                    System.out.println("play rock_shovel");
                    SoundEffect.SHOVEL_ROCK_REMOVE.play();
                    music = true; // Mark as playing

                }

            } else {
                // 2. Logic when key is RELEASED (NOT holding D)
                if (music) {
                    // Only stop if it WAS playing
                    SoundEffect.DEBRIS_REMOVE.stop();
                    SoundEffect.SHOVEL_SAND_REMOVE.stop();
                    SoundEffect.SHOVEL_ROCK_REMOVE.stop();
                    music = false; // Reset flag so it can play again next press
                }
            }

        }

        // check if there is anything to remove at all
        if (debris == null) {
            // there was no sand debris
        } else {
            ItemUnderDebris item = debris.getItemUnderDebris();
            if (item != null) {
                switch (item) {
                    case EXIT:
                        if (this.exit == null) {
                            this.exit = new Exit(x, y);
                        }
                        break;
                    case FERTILIZER:
                        this.fertilizers.add(new Fertilizer(x, y));
                        break;
                    case SHOVEL:
                        if (this.shovel == null) {
                        this.shovel = new Shovel(x, y);
                        };
                        break;
                    case WATERING_CAN:
                        this.wateringCans.add(new WateringCan(x, y));
                        break;
                    case BONUS_TIME:
                        this.bonusTimes.add(new BonusTime(x, y));
                        break;
                    case SPEED_BOOST:
                        this.speedBoosts.add(new SpeedBoost(x, y));
                        break;
                    default:
                        break;
                }
            }
            debris.destroyBody(world);
            debrisTiles[x][y] = null;
            music = false;
        }
        // rock remove logic (only allows when player has a shovel)
        if (player.hasShovel()) {

            if (rock == null) {
                // there was no rock debris
            } else {
                ItemUnderDebris item2 = rock.getItemUnderDebris();
                if (item2 != null) {
                    switch (item2) {
                        case EXIT:
                            if (this.exit == null) {
                                this.exit = new Exit(x, y);

                            }
                            break;
                        case FERTILIZER:
                            this.fertilizers.add(new Fertilizer(x, y));
                            break;
                        case SHOVEL:
                            if (this.shovel == null) {
                            this.shovel = new Shovel(x, y);
                            };
                            break;
                        case WATERING_CAN:
                            this.wateringCans.add(new WateringCan(x, y));
                            break;
                        case BONUS_TIME:
                            this.bonusTimes.add(new BonusTime(x, y));
                            break;
                        case SPEED_BOOST:
                            this.speedBoosts.add(new SpeedBoost(x, y));
                            break;
                        default:
                            break;
                    }

                }

                rock.destroyBody(world);
                rockTiles[x][y] = null;
                music = false;
            }
        }

    }

    /**
     * Checks whether a tile is blocked for movement (fences, chest, debris/rocks,
     * animals).
     *
     * @param x    tile x
     * @param y    tile y
     * @param self the asking animal (so animals can ignore themselves)
     * @return true if the tile cannot be entered
     */
    public boolean isTileBlocked(int x, int y, Animal self) {
        if (isFenceOnTile(x, y)) {
            return true;
        }
        if (chest.getX() == x && chest.getY() == y) {
            return true;
        }
        // other check for other classes
        if (debrisTiles[x][y] != null) {
            return true;
        }

        if (rockTiles[x][y] != null) {
            return true;
        }
        /*
         * for (Crop crop : crops){
         * if (Math.round(crop.getX()) == x && Math.round(crop.getY()) == y){
         * return true;
         * }
         * }
         */
        if (isAnimalOnTile(x, y, self)) {
            return true;
        }

        return false;
    }

    /**
     * Checks whether a tile is currently occupied by any animal.
     *
     * @param x    tile x
     * @param y    tile y
     * @param self the asking animal (optional self-ignore)
     * @return true if an animal is on that tile
     */
    public boolean isAnimalOnTile(int x, int y, Animal self) {
        for (Animal animal : animals) {
            if (animal != null && Math.round(animal.getX()) == x && Math.round(animal.getY()) == y) {
                return true;
            }
        }

        return false;
    }

    /**
     * Checks whether a fence exists at the given tile position.
     * Also treats out of bounds as blocked.
     *
     * @param x tile x
     * @param y tile y
     * @return true if a fence blocks this tile (or tile is outside the map)
     */
    public boolean isFenceOnTile(int x, int y) {

        if (fenceTiles == null)
            return true;

        if (x < 0 || x >= fenceTiles.length)
            return true;

        Fence[] col = fenceTiles[x];
        if (col == null)
            return true;

        if (y < 0 || y >= col.length)
            return true;

        return col[y] != null;
    }

    /**
     * Generates path tiles by choosing a few fence-light rows/columns and filling
     * them.
     */
    public void generatePaths() {
        int w = blueprint.getWidth();
        int h = blueprint.getHeight();

        pathTiles = new PathTile[w][h];

        // Saves all available columns for paths
        List<Integer> okCols = new ArrayList<>();
        for (int x = 0; x < w; x++) {
            int fenceCount = 0;
            for (int y = 0; y < h; y++) {
                if (fenceTiles[x][y] != null)
                    fenceCount++;
            }
            if (fenceCount <= 8)
                okCols.add(x);
        }

        // Saves all available rows for paths
        List<Integer> okRows = new ArrayList<>();
        for (int y = 0; y < h; y++) {
            int fenceCount = 0;
            for (int x = 0; x < w; x++) {
                if (fenceTiles[x][y] != null)
                    fenceCount++;
            }
            if (fenceCount <= 8)
                okRows.add(y);
        }

        // Pick indices: smallest, middle, largest
        int[] chosenCols = pick3(okCols);
        int[] chosenRows = pick3(okRows);

        // Spawn paths on chosen columns
        for (int i = 0; i < chosenCols.length; i++) {
            int x = chosenCols[i];
            if (x == -1)
                continue;
            for (int y = 0; y < h; y++) {
                if (fenceTiles[x][y] == null) {
                    pathTiles[x][y] = new PathTile(x, y);
                }
            }
        }

        // Spawn paths on chosen rows
        for (int i = 0; i < chosenRows.length; i++) {
            int y = chosenRows[i];
            if (y == -1)
                continue;
            for (int x = 0; x < w; x++) {
                if (fenceTiles[x][y] == null) {
                    pathTiles[x][y] = new PathTile(x, y);
                }
            }
        }
    }

    /**
     * Checks if the harvest quota has been reached.
     *
     * @return true if harvested crops >= quota
     */
    public boolean isQuotaReached() {
        return plantsHarvested >= harvestQuota;
    }

    /**
     * Checks if the exit has already been revealed (spawned from debris).
     *
     * @return true if at least one exit tile exists
     */
    public boolean isExitFound() {
        return exit != null;
    }

    /**
     * Returns up to 3 indices spread out: [smallest, middle, largest]
     * If list has <3 items, it returns what it can and fills the rest with -1.
     */
    private int[] pick3(List<Integer> list) {
        int[] res = new int[] { -1, -1, -1 };
        if (list == null || list.isEmpty())
            return res;

        int n = list.size();
        if (n == 1) {
            res[0] = list.get(0);
            return res;
        }
        if (n == 2) {
            res[0] = list.get(0);
            res[2] = list.get(1);
            return res;
        }

        res[0] = list.get(0);
        res[1] = list.get(n / 2);
        res[2] = list.get(n - 1);
        return res;
    }

    /**
     * Checks whether the player
     * is on an exit tile that is free from debris
     */
    public boolean isPlayerOnFreeExitTile() {
        if (exit == null) return false;

        int px = Math.round(player.getX());
        int py = Math.round(player.getY());

        int ex = Math.round(exit.getX());
        int ey = Math.round(exit.getY());

        return px == ex && py == ey && getOneDebrisTile(px, py) == null;
    }
    /**
     * Returns the shovel's tile position from the blueprint.
     * Throws if the map has zero or multiple shovels.
     */
    private Position findShovelPos(MapBlueprint blueprint) {
        Position found = null;

        for (Map.Entry<Position, ItemUnderDebris> e : blueprint.getItemsUnderDebris().entrySet()) {
            if (e.getValue() == ItemUnderDebris.SHOVEL) {
                if (found != null) {
                    throw new IllegalStateException(
                        "Map has MORE THAN ONE shovel (ItemUnderDebris.SHOVEL). Fix the .properties file!"
                        + " First at " + found.getX() + "," + found.getY()
                        + " second at " + e.getKey().getX() + "," + e.getKey().getY()
                    );
                }
                found = e.getKey();
            }
        }

        if (found == null) {
            throw new IllegalStateException("Map has NO shovel (ItemUnderDebris.SHOVEL).");
        }

        return found;
    }

    /**
     * Checks whether the shovel can be reached from the entrance
     * without removing rocks.
     * Used to prevent soft-lock maps.
     *
     * @param blueprint map blueprint
     * @param rockTiles generated rock layout
     * @param fenceTiles fence layout
     * @return true if the shovel is reachable
     */
    private boolean isShovelReachable(MapBlueprint blueprint, Rock[][] rockTiles, Fence[][] fenceTiles) {
        Position start = blueprint.getEntrance();
        if (start == null) return true;

        Position shovelPos = findShovelPos(blueprint);
        if (shovelPos == null) return true;

        int w = blueprint.getWidth();
        int h = blueprint.getHeight();

        // Goal tiles = neighbors of shovel tile (where player can stand to clear it)
        List<Position> goals = new ArrayList<>();
        int sx = shovelPos.getX();
        int sy = shovelPos.getY();

        int[] dx = { 1, -1, 0, 0 };
        int[] dy = { 0, 0, 1, -1 };

        for (int i = 0; i < 4; i++) {
            int gx = sx + dx[i];
            int gy = sy + dy[i];

            if (gx < 0 || gy < 0 || gx >= w || gy >= h) continue;
            if (fenceTiles[gx][gy] != null) continue;
            if (rockTiles[gx][gy] != null) continue;

            goals.add(new Position(gx, gy));
        }

        // If all 4 neighbors are fenced/rocked -> impossible
        if (goals.isEmpty()) return false;

        boolean[][] visited = new boolean[w][h];
        java.util.ArrayDeque<Position> q = new java.util.ArrayDeque<>();
        q.add(start);
        visited[start.getX()][start.getY()] = true;

        while (!q.isEmpty()) {
            Position cur = q.removeFirst();

            // reached a valid neighbor tile next to shovel
            for (Position goal : goals) {
                if (cur.equals(goal)) return true;
            }

            for (int i = 0; i < 4; i++) {
                int nx = cur.getX() + dx[i];
                int ny = cur.getY() + dy[i];

                if (nx < 0 || ny < 0 || nx >= w || ny >= h) continue;
                if (visited[nx][ny]) continue;

                if (fenceTiles[nx][ny] != null) continue;
                if (rockTiles[nx][ny] != null) continue;

                visited[nx][ny] = true;
                q.add(new Position(nx, ny));
            }
        }

        return false;
    }
    /**
     * Ensures there are no rocks on the shovel tile or its 4-neighbors.
     */
    private void forceNoRocksNearShovel(Position shovelPos) {
        if (shovelPos == null) return;

        int w = blueprint.getWidth();
        int h = blueprint.getHeight();

        int sx = shovelPos.getX();
        int sy = shovelPos.getY();

        // shovel tile + 4 neighbors
        int[] dx = {0, 1, -1, 0, 0};
        int[] dy = {0, 0, 0, 1, -1};

        for (int i = 0; i < dx.length; i++) {
            int x = sx + dx[i];
            int y = sy + dy[i];

            if (x < 0 || y < 0 || x >= w || y >= h) continue;

            // If a rock exists here, destroy + remove it
            if (rockTiles[x][y] != null) {
                rockTiles[x][y].destroyBody(world);
                rockTiles[x][y] = null;
            }
        }
    }

    /**
     * Returns true if (x,y) is the same as position a or directly adjacent (4-neighborhood).
     */
    private static boolean isOnOrNextTo(Position a, int x, int y) {
        if (a == null) return false;
        int dx = Math.abs(x - a.getX());
        int dy = Math.abs(y - a.getY());
        return (dx + dy) <= 1; // same tile OR directly adjacent
    }
    /** Returns the player on the map. */
    public Player getPlayer() {
        return player;
    }

    /** Returns the chest on the map. */
    public Chest getChest() {
        return this.chest;
    }

    /** Returns all the Soil on the map. */
    public List<Soil> getSoil() {
        return Arrays.stream(soil).flatMap(Arrays::stream).toList();
    }

    public Debris[][] getDebrisTiles() {
        return debrisTiles;
    }

    public Fence[][] getFenceTiles() {
        return this.fenceTiles;
    }

    public List<Fertilizer> getFertilizers() {
        return fertilizers;
    }

    public List<WateringCan> getWateringCans() {
        return wateringCans;
    }

    public Shovel getShovel() {
        return shovel;
    }

    public void setShovel(Shovel shovel) {
        this.shovel = shovel;
    }

    public Exit getExit() {
        return exit;
    }

    public void setExit(Exit exit) {
        this.exit = exit;
    }


    public List<Crop> getCrops() {
        return crops;
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    public float getRemainingDaylight() {
        return remainingDaylight;
    }

    public void setRemainingDaylight(float remainingDaylight) {
        this.remainingDaylight = remainingDaylight;
    }

    public PathTile[][] getPathTiles() {
        return pathTiles;
    }

    public int getPlantsHarvested() {
        return plantsHarvested;
    }

    public void setPlantsHarvested(int plantsHarvested) {
        this.plantsHarvested = plantsHarvested;
    }

    public int getHarvestQuota() {
        return harvestQuota;
    }

    public boolean isCarrotSeed() {
        return carrotSeed;
    }

    public void setCarrotSeed(boolean carrotSeed) {
        this.carrotSeed = carrotSeed;
    }
    /** 
     * Returns the debris object at the given tile, or null if none exists.
     */
    public Debris getOneDebrisTile(int x, int y) {
        return debrisTiles[x][y];
    }
    /**
    * Returns the path tile at the given position, or null if no path exists there.
    */
    public PathTile getOnePathTile(int x, int y) {
        return pathTiles[x][y];
    }

    public Rock[][] getRockTiles() {
        return rockTiles;
    }

    public List<BonusTime> getBonusTimes() {
        return bonusTimes;
    }

    public List<SpeedBoost> getSpeedBoosts() {
        return speedBoosts;
    }

    public List<Scarecrow> getScarecrows() {
        return scarecrows;
    }

    public World getWorld() {
        return world;
    }

    public Entrance getEntrance() {
        return entrance;
    }
    
}
