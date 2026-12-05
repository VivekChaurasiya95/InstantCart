package org.chromium.net;

import defpackage.e;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public abstract class NetworkQualityThroughputListener {
    private final Executor mExecutor;

    public NetworkQualityThroughputListener(Executor executor) {
        if (executor != null) {
            this.mExecutor = executor;
        } else {
            e.f("Executor must not be null");
            throw null;
        }
    }

    public Executor getExecutor() {
        return this.mExecutor;
    }

    public abstract void onThroughputObservation(int i2, long j2, int i3);
}
