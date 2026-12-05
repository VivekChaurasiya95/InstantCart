package com.appsflyer.internal;

import in.swiggy.android.commons.utils.w;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements RejectedExecutionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14960a;

    public /* synthetic */ g(int i2) {
        this.f14960a = i2;
    }

    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        switch (this.f14960a) {
            case 0:
                AFc1eSDK.getMediationNetwork(runnable, threadPoolExecutor);
                break;
            default:
                w.e("NewrelicPerformanceUtils", "New Relic executor queue full; dropping event to avoid unbounded growth");
                break;
        }
    }
}
