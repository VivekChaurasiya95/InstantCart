package com.google.android.play.core.splitinstall.testing;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ e f22858a = new e();

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return file.getName().endsWith(".apk");
    }
}
