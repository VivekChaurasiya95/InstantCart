package com.moengage.core.internal.executor;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24084a;

    static {
        int[] iArr = new int[ExecutorServiceType.values().length];
        try {
            iArr[ExecutorServiceType.UNRESTRICTED_POOL_SIZE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ExecutorServiceType.RESTRICTED_POOL_SIZE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ExecutorServiceType.SCHEDULED_POOL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f24084a = iArr;
    }
}
