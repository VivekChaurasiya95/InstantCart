package com.newrelic.agent.android.aei;

import java.io.File;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24896a;

    public /* synthetic */ h(int i2) {
        this.f24896a = i2;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        File file = (File) obj;
        switch (this.f24896a) {
            case 0:
                return AEITraceReporter.lambda$getCachedTraces$2("threads-\\d+.dat", file);
            default:
                return ApplicationExitMonitor.lambda$getArtifacts$1("aei-\\d+.dat", file);
        }
    }
}
