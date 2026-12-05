package com.google.android.exoplayer2;

import com.google.android.exoplayer2.metadata.Metadata;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface m1 {
    default void onAudioAttributesChanged(com.google.android.exoplayer2.audio.g gVar) {
    }

    default void onAvailableCommandsChanged(k1 k1Var) {
    }

    default void onCues(List list) {
    }

    default void onDeviceInfoChanged(l lVar) {
    }

    default void onDeviceVolumeChanged(int i2, boolean z) {
    }

    default void onEvents(o1 o1Var, l1 l1Var) {
    }

    default void onIsLoadingChanged(boolean z) {
    }

    default void onIsPlayingChanged(boolean z) {
    }

    default void onLoadingChanged(boolean z) {
    }

    default void onMediaItemTransition(x0 x0Var, int i2) {
    }

    default void onMediaMetadataChanged(z0 z0Var) {
    }

    default void onMetadata(Metadata metadata) {
    }

    default void onPlayWhenReadyChanged(boolean z, int i2) {
    }

    default void onPlaybackParametersChanged(j1 j1Var) {
    }

    default void onPlaybackStateChanged(int i2) {
    }

    default void onPlaybackSuppressionReasonChanged(int i2) {
    }

    default void onPlayerError(PlaybackException playbackException) {
    }

    default void onPlayerErrorChanged(PlaybackException playbackException) {
    }

    default void onPlayerStateChanged(boolean z, int i2) {
    }

    default void onPositionDiscontinuity(int i2) {
    }

    default void onRenderedFirstFrame() {
    }

    default void onRepeatModeChanged(int i2) {
    }

    default void onSeekProcessed() {
    }

    default void onShuffleModeEnabledChanged(boolean z) {
    }

    default void onSkipSilenceEnabledChanged(boolean z) {
    }

    default void onSurfaceSizeChanged(int i2, int i3) {
    }

    default void onTimelineChanged(c2 c2Var, int i2) {
    }

    default void onTrackSelectionParametersChanged(com.google.android.exoplayer2.trackselection.w wVar) {
    }

    default void onTracksChanged(com.google.android.exoplayer2.source.m1 m1Var, com.google.android.exoplayer2.trackselection.s sVar) {
    }

    default void onTracksInfoChanged(e2 e2Var) {
    }

    default void onVideoSizeChanged(com.google.android.exoplayer2.video.u uVar) {
    }

    default void onVolumeChanged(float f2) {
    }

    default void onPositionDiscontinuity(n1 n1Var, n1 n1Var2, int i2) {
    }
}
