package com.newrelic.agent.android.aei;

import java.io.File;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24895a;
    public final /* synthetic */ AEITraceReporter b;

    public /* synthetic */ g(AEITraceReporter aEITraceReporter, int i2) {
        this.f24895a = i2;
        this.b = aEITraceReporter;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.f24895a;
        AEITraceReporter aEITraceReporter = this.b;
        File file = (File) obj;
        switch (i2) {
            case 0:
                aEITraceReporter.lambda$expire$4(file);
                break;
            default:
                aEITraceReporter.lambda$postCachedAgentData$1(file);
                break;
        }
    }
}
