package com.moengage.core.internal.data;

import com.moengage.core.model.AppStatus;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24011a;

    static {
        int[] iArr = new int[AppStatus.values().length];
        try {
            iArr[AppStatus.INSTALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppStatus.UPDATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f24011a = iArr;
    }
}
