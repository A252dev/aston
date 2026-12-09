package ru.aston.hometask.modulethree.adapter;

import java.util.Objects;

public class AudioPlayerAdapter implements AudioPlayer {

    private final AdvancedAudioPlayer advancedAudioPlayer;

    public AudioPlayerAdapter(final AdvancedAudioPlayer advancedAudioPlayer) {
        this.advancedAudioPlayer = Objects.requireNonNull(
                advancedAudioPlayer,
                "Advanced audio player cannot be null"
        );
    }

    @Override
    public void play(String filename) {
        advancedAudioPlayer.playMp4(filename);
    }
}
