package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface;

/* JADX INFO: loaded from: classes4.dex */
public interface InputCapable {
    RRWebInputData generateInputData(SessionReplayViewThingyInterface sessionReplayViewThingyInterface);
}
