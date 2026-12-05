package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;

/* JADX INFO: loaded from: classes3.dex */
public abstract class x {
    public static void a(AudioTrack audioTrack, com.google.android.exoplayer2.analytics.x xVar) {
        xVar.f16927a.getClass();
        LogSessionId logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        if (logSessionId.equals(logSessionId)) {
            return;
        }
        audioTrack.setLogSessionId(logSessionId);
    }
}
