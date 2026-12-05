package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14957a;
    public final /* synthetic */ AFb1lSDK b;

    public /* synthetic */ e(AFb1lSDK aFb1lSDK, int i2) {
        this.f14957a = i2;
        this.b = aFb1lSDK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14957a;
        AFb1lSDK aFb1lSDK = this.b;
        switch (i2) {
            case 0:
                AFb1lSDK.getRevenue(aFb1lSDK);
                break;
            default:
                AFb1lSDK.AFAdRevenueData(aFb1lSDK);
                break;
        }
    }
}
