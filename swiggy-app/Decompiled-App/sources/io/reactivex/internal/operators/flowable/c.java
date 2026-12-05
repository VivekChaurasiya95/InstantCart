package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureStrategy;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f86586a;

    static {
        int[] iArr = new int[BackpressureStrategy.values().length];
        f86586a = iArr;
        try {
            iArr[BackpressureStrategy.MISSING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f86586a[BackpressureStrategy.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f86586a[BackpressureStrategy.DROP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f86586a[BackpressureStrategy.LATEST.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
