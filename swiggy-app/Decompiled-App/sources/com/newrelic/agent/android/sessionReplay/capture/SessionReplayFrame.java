package com.newrelic.agent.android.sessionReplay.capture;

import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayFrame {
    public int height;
    public SessionReplayViewThingyInterface rootThingy;
    public long timestamp;
    public int width;

    public SessionReplayFrame(SessionReplayViewThingyInterface sessionReplayViewThingyInterface, long j2, int i2, int i3) {
        this.timestamp = j2;
        this.rootThingy = sessionReplayViewThingyInterface;
        this.width = i2;
        this.height = i3;
    }
}
