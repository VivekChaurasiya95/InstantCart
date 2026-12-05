package com.newrelic.agent.android.sessionReplay.internal;

import androidx.annotation.NonNull;
import com.newrelic.agent.android.sessionReplay.capture.SessionReplayFrame;

/* JADX INFO: loaded from: classes4.dex */
public interface OnFrameTakenListener {
    void onFrameTaken(@NonNull SessionReplayFrame sessionReplayFrame);
}
