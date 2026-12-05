package com.facebook.internal;

import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import com.newrelic.agent.android.payload.AbstractFileStore;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16336a;

    public /* synthetic */ w(int i2) {
        this.f16336a = i2;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.f16336a) {
            case 0:
                return Pattern.matches("cpu[0-9]+", str);
            case 1:
                return CrashlyticsReportPersistence.lambda$static$1(file, str);
            case 2:
                return CrashlyticsReportPersistence.isNormalPriorityEventFile(file, str);
            default:
                return AbstractFileStore.lambda$listStoreFiles$0(file, str);
        }
    }
}
