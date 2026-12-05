package com.google.android.play.core.splitinstall.internal;

import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbh extends RuntimeException {
    public zzbh(PackageManager.NameNotFoundException nameNotFoundException) {
        super("Failed to initialize FileStorage", nameNotFoundException);
    }
}
