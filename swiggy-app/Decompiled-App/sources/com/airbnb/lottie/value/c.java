package com.airbnb.lottie.value;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f14593a;
    public float b;

    public c(float f2, float f3) {
        this.f14593a = f2;
        this.b = f3;
    }

    public final String toString() {
        return this.f14593a + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + this.b;
    }

    public c() {
        this(1.0f, 1.0f);
    }
}
