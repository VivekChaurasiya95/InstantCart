package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.e2;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.k1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.source.c0;
import com.google.android.exoplayer2.source.m1;
import com.google.android.exoplayer2.x0;
import com.google.android.exoplayer2.z0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface c {
    default void onAudioAttributesChanged(a aVar, com.google.android.exoplayer2.audio.g gVar) {
    }

    default void onAudioCodecError(a aVar, Exception exc) {
    }

    default void onAudioDecoderInitialized(a aVar, String str, long j2) {
    }

    default void onAudioDecoderReleased(a aVar, String str) {
    }

    default void onAudioDisabled(a aVar, com.google.android.exoplayer2.decoder.d dVar) {
    }

    default void onAudioEnabled(a aVar, com.google.android.exoplayer2.decoder.d dVar) {
    }

    default void onAudioInputFormatChanged(a aVar, o0 o0Var) {
    }

    default void onAudioPositionAdvancing(a aVar, long j2) {
    }

    default void onAudioSinkError(a aVar, Exception exc) {
    }

    default void onAudioUnderrun(a aVar, int i2, long j2, long j3) {
    }

    default void onAvailableCommandsChanged(a aVar, k1 k1Var) {
    }

    default void onBandwidthEstimate(a aVar, int i2, long j2, long j3) {
    }

    default void onCues(a aVar, List list) {
    }

    default void onDecoderDisabled(a aVar, int i2, com.google.android.exoplayer2.decoder.d dVar) {
    }

    default void onDecoderEnabled(a aVar, int i2, com.google.android.exoplayer2.decoder.d dVar) {
    }

    default void onDecoderInitialized(a aVar, int i2, String str, long j2) {
    }

    default void onDecoderInputFormatChanged(a aVar, int i2, o0 o0Var) {
    }

    default void onDeviceInfoChanged(a aVar, com.google.android.exoplayer2.l lVar) {
    }

    default void onDeviceVolumeChanged(a aVar, int i2, boolean z) {
    }

    default void onDownstreamFormatChanged(a aVar, c0 c0Var) {
    }

    default void onDroppedVideoFrames(a aVar, int i2, long j2) {
    }

    default void onEvents(o1 o1Var, b bVar) {
    }

    default void onIsLoadingChanged(a aVar, boolean z) {
    }

    default void onIsPlayingChanged(a aVar, boolean z) {
    }

    default void onLoadCanceled(a aVar, com.google.android.exoplayer2.source.u uVar, c0 c0Var) {
    }

    void onLoadCompleted(a aVar, com.google.android.exoplayer2.source.u uVar, c0 c0Var);

    void onLoadError(a aVar, com.google.android.exoplayer2.source.u uVar, c0 c0Var, IOException iOException, boolean z);

    default void onLoadStarted(a aVar, com.google.android.exoplayer2.source.u uVar, c0 c0Var) {
    }

    default void onLoadingChanged(a aVar, boolean z) {
    }

    default void onMediaItemTransition(a aVar, x0 x0Var, int i2) {
    }

    default void onMediaMetadataChanged(a aVar, z0 z0Var) {
    }

    default void onMetadata(a aVar, Metadata metadata) {
    }

    default void onPlayWhenReadyChanged(a aVar, boolean z, int i2) {
    }

    default void onPlaybackParametersChanged(a aVar, j1 j1Var) {
    }

    default void onPlaybackStateChanged(a aVar, int i2) {
    }

    default void onPlaybackSuppressionReasonChanged(a aVar, int i2) {
    }

    default void onPlayerError(a aVar, PlaybackException playbackException) {
    }

    default void onPlayerErrorChanged(a aVar, PlaybackException playbackException) {
    }

    default void onPlayerReleased(a aVar) {
    }

    default void onPlayerStateChanged(a aVar, boolean z, int i2) {
    }

    default void onPositionDiscontinuity(a aVar, int i2) {
    }

    default void onRenderedFirstFrame(a aVar, Object obj, long j2) {
    }

    default void onRepeatModeChanged(a aVar, int i2) {
    }

    default void onSeekProcessed(a aVar) {
    }

    default void onSeekStarted(a aVar) {
    }

    default void onShuffleModeChanged(a aVar, boolean z) {
    }

    default void onSkipSilenceEnabledChanged(a aVar, boolean z) {
    }

    default void onSurfaceSizeChanged(a aVar, int i2, int i3) {
    }

    default void onTimelineChanged(a aVar, int i2) {
    }

    default void onTrackSelectionParametersChanged(a aVar, com.google.android.exoplayer2.trackselection.w wVar) {
    }

    default void onTracksChanged(a aVar, m1 m1Var, com.google.android.exoplayer2.trackselection.s sVar) {
    }

    default void onTracksInfoChanged(a aVar, e2 e2Var) {
    }

    default void onUpstreamDiscarded(a aVar, c0 c0Var) {
    }

    default void onVideoCodecError(a aVar, Exception exc) {
    }

    default void onVideoDecoderInitialized(a aVar, String str, long j2) {
    }

    default void onVideoDecoderReleased(a aVar, String str) {
    }

    default void onVideoDisabled(a aVar, com.google.android.exoplayer2.decoder.d dVar) {
    }

    default void onVideoEnabled(a aVar, com.google.android.exoplayer2.decoder.d dVar) {
    }

    default void onVideoFrameProcessingOffset(a aVar, long j2, int i2) {
    }

    default void onVideoInputFormatChanged(a aVar, o0 o0Var) {
    }

    default void onVideoSizeChanged(a aVar, int i2, int i3, int i4, float f2) {
    }

    default void onVolumeChanged(a aVar, float f2) {
    }

    default void onAudioDecoderInitialized(a aVar, String str, long j2, long j3) {
    }

    default void onAudioInputFormatChanged(a aVar, o0 o0Var, com.google.android.exoplayer2.decoder.g gVar) {
    }

    default void onPositionDiscontinuity(a aVar, n1 n1Var, n1 n1Var2, int i2) {
    }

    default void onVideoDecoderInitialized(a aVar, String str, long j2, long j3) {
    }

    default void onVideoInputFormatChanged(a aVar, o0 o0Var, com.google.android.exoplayer2.decoder.g gVar) {
    }

    default void onVideoSizeChanged(a aVar, com.google.android.exoplayer2.video.u uVar) {
    }
}
