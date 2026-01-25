package de.tum.cit.aet.valleyday.audio; 

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;

/**
 * enum for SFX
 */
public enum SoundEffect {

    // different SFXs
    HARVEST("harvestedCrop.mp3", 0.2f),
    DEBRIS_REMOVE("removeDebris.wav", 0.2f),
    CROP_STOLEN("stolenCrop.mp3", 0.2f),
    TOOL_COLLECT("collectWoodenItem.mp3", 0.2f),
    WON_GAME("wonGame.mp3", 0.2f),
    LOST_GAME("lostGame.mp3", 0.2f),
    SHOVEL_SAND_REMOVE("removeSandShovel.mp3", 0.2f),
    SAND_REMOVE("removeSand.mp3", 0.2f),
    SHOVEL_ROCK_REMOVE("removeRockShovel.ogg", 0.2f);

    private final Sound sound;
    private final float volume;

    SoundEffect(String fileName, float volume) {
        this.sound = Gdx.audio.newSound(Gdx.files.internal("audio/" + fileName));
        this.volume = volume;
    }

    /**
     * Plays the sound effect once.
     */
    public void play() {
        this.sound.play(this.volume);
    }
    public void stop(){
        this.sound.stop();
    }
}
