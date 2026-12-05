package com.newrelic.agent.android.logging;

import java.io.File;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24909a;
    public final /* synthetic */ String b;

    public /* synthetic */ b(String str, int i2) {
        this.f24909a = i2;
        this.b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f24909a;
        String str = this.b;
        switch (i2) {
            case 0:
                return LogReporter.lambda$typeOfLogfile$10(str, (LogReporter.LogReportState) obj);
            default:
                return LogReporter.lambda$getCachedLogReports$1(str, (File) obj);
        }
    }
}
