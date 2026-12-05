package com.google.android.exoplayer2.mediacodec;

import android.media.metrics.LogSessionId;
import com.google.android.exoplayer2.analytics.x;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {
    public static void a(i iVar, x xVar) {
        xVar.f16927a.getClass();
        LogSessionId logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        if (logSessionId.equals(logSessionId)) {
            return;
        }
        iVar.b.setString("log-session-id", logSessionId.getStringId());
    }
}
