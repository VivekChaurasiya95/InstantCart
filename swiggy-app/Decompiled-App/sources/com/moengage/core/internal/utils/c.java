package com.moengage.core.internal.utils;

import com.moengage.core.model.environment.MoEngageEnvironment;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24606a;

    static {
        int[] iArr = new int[MoEngageEnvironment.values().length];
        try {
            iArr[MoEngageEnvironment.TEST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MoEngageEnvironment.LIVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MoEngageEnvironment.DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f24606a = iArr;
    }
}
