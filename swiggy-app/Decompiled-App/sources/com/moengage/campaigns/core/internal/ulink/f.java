package com.moengage.campaigns.core.internal.ulink;

import com.moengage.core.internal.executor.ExecutorServiceType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f23914a;

    static {
        int[] iArr = new int[ExecutorServiceType.values().length];
        iArr[ExecutorServiceType.UNRESTRICTED_POOL_SIZE.ordinal()] = 1;
        iArr[ExecutorServiceType.RESTRICTED_POOL_SIZE.ordinal()] = 2;
        iArr[ExecutorServiceType.SCHEDULED_POOL.ordinal()] = 3;
        f23914a = iArr;
    }
}
