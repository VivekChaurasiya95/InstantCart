package com.newrelic.agent.android.util;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24930a;

    public /* synthetic */ b(int i2) {
        this.f24930a = i2;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.f24930a) {
            case 0:
                return Streams.lambda$list$1(file);
            default:
                return Streams.lambda$list$2(file);
        }
    }
}
