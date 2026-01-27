package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;

import de.tum.cit.aet.valleyday.audio.SoundEffect;
import de.tum.cit.aet.valleyday.map.item.Carrot;
import de.tum.cit.aet.valleyday.map.item.Crop;
import de.tum.cit.aet.valleyday.map.item.Fertilizer;
import de.tum.cit.aet.valleyday.map.item.Shovel;
import de.tum.cit.aet.valleyday.map.item.Soil;
import de.tum.cit.aet.valleyday.map.item.BonusTime;
import de.tum.cit.aet.valleyday.map.item.SpeedBoost;
import de.tum.cit.aet.valleyday.map.item.WateringCan;
import de.tum.cit.aet.valleyday.map.loading.Position;
import de.tum.cit.aet.valleyday.map.item.Scarecrow;
import de.tum.cit.aet.valleyday.screen.Hud;

/**
 * Central place for player interactions that are not pure movement.
 * Handles: harvesting, planting, picking up tools/boosts, and placing scarecrows.
 * Called once per frame from {@link GameMap#tick(float)}.
 */
public class Interactions {

    /**
     * Updates interactions every frame
     * Checks tool pickup, then handles the context action and planting if nothing was harvested.
     * 
     * @param map       the current map
     * @param deltaTime time passed
     */

    public static void update(GameMap map, float deltaTime, Hud hud) {
        Player player = map.getPlayer();

        handleTools(map, player, hud);
        boolean harvested = handleContextAction(map, player);
        if (!harvested) {
            handlePlantSeed(map, player);
        }
        if(player.isEncounteredAnimal()){
            if (player.getX() < 0 || player.getY() < 0 || player.getX() >= map.getDebrisTiles().length
                    || player.getY() >= map.getDebrisTiles()[0].length) {
                player.setAlreadyOutOfBounds(true);
                return;
            }
        }
    }

    /**
     * handles what happens when you press the action key
     * right now it just checks if we can harvest a mature crop in front of us.
     * 
     * @param map    where the crops are
     * @param player well, the player's character
     * 
     * @return true if a crop was harvested, otherwise false
     */

    public static boolean handleContextAction(GameMap map, Player player) {
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            for (Crop crop : map.getCrops()) {
                if (player.facingTile().getX() == crop.getX() && player.facingTile().getY() == crop.getY()
                        && crop.isReadyToCollect()) {
                    System.out.println("picked up a crop");
                    map.setPlantsHarvested(map.getPlantsHarvested() + 1);
                    SoundEffect.HARVEST.play();
                    map.getCrops().remove(crop);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Handles planting seed logic,
     * Only plants if the tile is soil, not blocked, and not already occupied by a crop/path/debris.
     * 
     * @param map    where the crops are
     * @param player well, the player's character
     */

    public static void handlePlantSeed(GameMap map, Player player) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.A) ) {
            for (Soil soil : map.getSoil()) {
                int intSoilX = Math.round(soil.getX());
                int intSoilY = Math.round(soil.getY());

                boolean isOccupiedByCrop = false;
                for (Crop crop : map.getCrops()) {
                    if (Math.round(crop.getX()) == intSoilX &&
                            Math.round(crop.getY()) == intSoilY) {
                        isOccupiedByCrop = true;
                        break;
                    }
                }
                if (player.facingTile().getX() == soil.getX() && player.facingTile().getY() == soil.getY()
                        && !isOccupiedByCrop
                        && !map.isTileBlocked(intSoilX, intSoilY, null)
                        && map.getOneDebrisTile(intSoilX, intSoilY) == null
                        && map.getOnePathTile(intSoilX, intSoilY) == null) {
                    System.out.println("planted a crop");
                    Carrot Carrot = new Carrot(intSoilX, intSoilY);
                    map.getCrops().add(Carrot);
                    break;
                }
            }
        }
    }

    /**
     * Logic for picking up tools from the ground
     * Handles shovels, watering cans, fertilizer, +30 bonus time, 1.5x speed effects when walked over,
     * And scarecrow pickup/placement when pressed R
     * 
     * @param map    map with all the items
     * @param player the player collecting stuff
     */

    public static void handleTools(GameMap map, Player player, Hud hud) {
        for (Shovel shovel : map.getShovels()) {
            Position shovelPosition = new Position(Math.round(shovel.getX()), Math.round(shovel.getY()));
            if (shovelPosition.equals(player.currentPosition())) {
                player.hasShovel(true);
                System.out.println("Picked up a Shovel!");
                // removes the shovel that player stepped on and breaks the loop
                map.getShovels().remove(shovel);
                SoundEffect.TOOL_COLLECT.play();
                break;
            }
        }

        for (WateringCan wateringCan : map.getWateringCans()) {
            Position wateringCanPosition = new Position(Math.round(wateringCan.getX()), Math.round(wateringCan.getY()));
            if (wateringCanPosition.equals(player.currentPosition())) {
                player.setCollectedWateringCan(true);
                System.out.println("Picked up a Watering can!");
                // removes the watering can that player stepped on and brakes the loop
                map.getWateringCans().remove(wateringCan);                
                SoundEffect.TOOL_COLLECT.play();
                break;
            }
        }

        if (player.collectedWateringCan()) {
            hud.showPopup("Crops restored!", Color.GREEN);
            for (Crop crop : map.getCrops()) {
                crop.setCropTimer(0);
                if (crop.getCropStage() == 3) {
                    crop.setCropStage(2);
                    crop.setReadyToCollect(true);
                }
            }
            player.setCollectedWateringCan(false);
        }

        for (Fertilizer fertilizer : map.getFertilizers()) {
            Position fertilizerPosition = new Position(Math.round(fertilizer.getX()), Math.round(fertilizer.getY()));
            if (fertilizerPosition.equals(player.currentPosition())) {
                player.setCollectedFertilizer(true);
                System.out.println("Picked up a fertilizer!");
                
                // removes the fertilizer that player stepped on and brakes the loop
                map.getFertilizers().remove(fertilizer);
                SoundEffect.TOOL_COLLECT.play();
                break;
            }
        }
        if (player.collectedFertilizer()) {
            hud.showPopup("Crop growth +1!", Color.GREEN);
            for (Crop crop : map.getCrops()) {
                crop.setCropStage(Math.min(crop.getCropStage() + 1, 2));
                if (crop.getCropStage() == 2) {
                    crop.setReadyToCollect(true);
                }
            }
            player.setCollectedFertilizer(false);
        }

        for (BonusTime bonusTime : map.getBonusTimes()) {
            Position bonusTimePosition = new Position(Math.round(bonusTime.getX()), Math.round(bonusTime.getY()));
            if (bonusTimePosition.equals(player.currentPosition())) {
                System.out.println("Picked up a bonusTime!");
                // removes the bonusTime that player stepped on and brakes the loop
                player.setCollectedBonusTime(true);
                map.getBonusTimes().remove(bonusTime);
                SoundEffect.TOOL_COLLECT.play();
                break;
            }
        }

        // increases RemainingDayLight by 30 if a bonusTime is collected
        if (player.collectedBonusTime()) {
            map.setRemainingDaylight(map.getRemainingDaylight() + 30);
        }

        for (SpeedBoost speedBoost : map.getSpeedBoosts()) {
            Position speedPosition = new Position(Math.round(speedBoost.getX()), Math.round(speedBoost.getY()));
            if (speedPosition.equals(player.currentPosition())) {
                //System.out.println("Picked up a speedBoost!");
                hud.showPopup("Picked up a speed boost!", Color.GREEN);
                // removes the speedBoost that player stepped on and brakes the loop
                player.setCollectedSpeedBoost(true);
                map.getSpeedBoosts().remove(speedBoost);
                SoundEffect.TOOL_COLLECT.play();
                break;
            }
        }

        for (Scarecrow scarecrow : map.getScarecrows()) {
            if (player.facingTile().equals(map.getChest().getPosition()) && Gdx.input.isKeyJustPressed(Input.Keys.R)) {
                map.getChest().setOpened(true);
                player.setHasScarecrow(true);
                hud.showPopup("Picked up a scarecrow!", Color.GREEN);
                map.getScarecrows().remove(scarecrow);
                SoundEffect.TOOL_COLLECT.play();
                break;
            }
        }

        if (player.hasScarecrow() && Gdx.input.isKeyJustPressed(Input.Keys.R)) {
            for (Soil soil : map.getSoil()) {
                int intSoilX = Math.round(soil.getX());
                int intSoilY = Math.round(soil.getY());

                boolean isOccupiedByCrop = false;
                for (Crop crop : map.getCrops()) {
                    if (Math.round(crop.getX()) == intSoilX &&
                            Math.round(crop.getY()) == intSoilY) {
                        isOccupiedByCrop = true;
                        break;
                    }
                }
                if (player.facingTile().getX() == soil.getX() && player.facingTile().getY() == soil.getY()
                        && !isOccupiedByCrop
                        && !map.isTileBlocked(intSoilX, intSoilY, null)
                        && map.getOneDebrisTile(intSoilX, intSoilY) == null
                        && map.getOnePathTile(intSoilX, intSoilY) == null) {
                    System.out.println("planted a scarecrow");
                    map.getScarecrows().add(new Scarecrow(intSoilX, intSoilY, true));
                    player.setHasScarecrow(false);
                    break;
                }

            }
        }
    }
}
