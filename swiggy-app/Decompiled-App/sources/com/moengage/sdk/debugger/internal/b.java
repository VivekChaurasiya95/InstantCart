package com.moengage.sdk.debugger.internal;

import com.moengage.core.model.environment.MoEngageEnvironment;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24863a;

    static {
        int[] iArr = new int[MoEngageEnvironment.values().length];
        try {
            iArr[MoEngageEnvironment.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f24863a = iArr;
    }
}
