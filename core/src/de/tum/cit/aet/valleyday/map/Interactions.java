package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

import de.tum.cit.aet.valleyday.map.item.Carrot;
import de.tum.cit.aet.valleyday.map.item.Crop;
import de.tum.cit.aet.valleyday.map.item.Fertilizer;
import de.tum.cit.aet.valleyday.map.item.Shovel;
import de.tum.cit.aet.valleyday.map.item.Soil;
import de.tum.cit.aet.valleyday.map.item.WateringCan;
import de.tum.cit.aet.valleyday.ValleyDayGame;

public class Interactions {

    /**
     * updates interactions every frame
     * checks if we need to handle tool pickups or other actions
     * 
     * @param map       the current map
     * @param deltaTime time passed
     */

    public static void update(GameMap map, float deltaTime) {
        Player player = map.getPlayer();

        handleTools(map, player);
        handleContextAction(map, player);
        handlePlantSeed(map, player);

    }

    /**
     * handles what happens when you press the action key
     * right now it just checks if we can harvest a mature crop in front of us.
     * 
     * @param map    where the crops are
     * @param player well, the player's character
     */

    public static void handleContextAction(GameMap map, Player player) {
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            for (Crop crop : map.getCrops()) {
                if (player.facingTile().getX() == crop.getX() && player.facingTile().getY() == crop.getY()
                        && crop.getCropStage() == 4) {
                    System.out.println("picked up a crop");
                    map.setPlantsHarvested(map.getPlantsHarvested() + 1);
                    map.getCrops().remove(crop);
                    break;
                }
            }
        }
    }
    /**
     * handles planting seed logic
     * 
     * @param map    where the crops are
     * @param player well, the player's character
     */

    public static void handlePlantSeed(GameMap map, Player player){
        if (Gdx.input.isKeyJustPressed(Input.Keys.A) && map.getSeedsCount() > 0) {
                for (Soil soil : map.getSoil()) {
                    int intSoilX = Math.round(soil.getX());
                    int intSoilY = Math.round(soil.getY());

                    for (Crop crop : map.getCrops()) {
                        if (Math.round(crop.getX()) == intSoilX &&
                            Math.round(crop.getY()) == intSoilY) {
                            break;
                        }
                    }
                    if (player.facingTile().getX() == soil.getX() && player.facingTile().getY() == soil.getY()
                            && !map.isFenceOnTile(intSoilX, intSoilY)
                            && map.getOneDebrisTile(intSoilX, intSoilY) == null
                            && map.getOnePathTile(intSoilX, intSoilY) == null)
                            {
                        System.out.println("planted a crop");
                        Carrot Carrot = new Carrot(Math.round(soil.getX()), Math.round(soil.getY()));
                        map.getCrops().add(Carrot);
                        map.setSeedsCount(map.getSeedsCount() - 1);
                        break;
                    }
            }
        }
    }

    /**
     * logic for picking up tools from the ground
     * handles shovels, watering cans and fertilizer effects when walked over
     * 
     * @param gameMap map with all the items
     * @param player  the player collecting stuff
     */

    public static void handleTools(GameMap gameMap, Player player) {

        for (Shovel shovel : gameMap.getShovels()) {
            Position shovelPosition = new Position(Math.round(shovel.getX()), Math.round(shovel.getY()));
            if (shovelPosition.equals(player.currentPosition())) {
                player.hasShovel(true);
                System.out.println("Picked up a Shovel!");
                // removes the shovel that player stepped on and brakes the loop
                gameMap.getShovels().remove(shovel);
                break;
            }
        }

        for (WateringCan wateringCan : gameMap.getWateringCans()) {
            Position wateringCanPosition = new Position(Math.round(wateringCan.getX()), Math.round(wateringCan.getY()));
            if (wateringCanPosition.equals(player.currentPosition())) {
                player.setCollectedWateringCan(true);
                System.out.println("Picked up a Watering can!");
                // removes the watering can that player stepped on and brakes the loop
                gameMap.getWateringCans().remove(wateringCan);
                break;
            }
        }

        if (player.collectedWateringCan()) {
            for (Crop crop : gameMap.getCrops()) {
                crop.setCropTimer(0);
            }
            player.setCollectedWateringCan(false);
        }

        for (Fertilizer fertilizer : gameMap.getFertilizers()) {
            Position fertilizerPosition = new Position(Math.round(fertilizer.getX()), Math.round(fertilizer.getY()));
            if (fertilizerPosition.equals(player.currentPosition())) {
                player.setCollectedFertilizer(true);
                System.out.println("Picked up a fertilizer!");
                // removes the fertilizer that player stepped on and brakes the loop
                gameMap.getFertilizers().remove(fertilizer);
                break;
            }
        }
        if (player.collectedFertilizer()) {
            for (Crop crop : gameMap.getCrops()) {
                crop.setCropStage(Math.min(crop.getCropStage() + 1, 3));
            }
            player.setCollectedFertilizer(false);
        }
    }
}
