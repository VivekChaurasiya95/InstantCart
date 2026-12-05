package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14969a;
    public final /* synthetic */ AFj1sSDK b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f14970c;

    public /* synthetic */ o(AFj1sSDK aFj1sSDK, Runnable runnable, int i2) {
        this.f14969a = i2;
        this.b = aFj1sSDK;
        this.f14970c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14969a;
        Runnable runnable = this.f14970c;
        AFj1sSDK aFj1sSDK = this.b;
        switch (i2) {
            case 0:
                aFj1sSDK.getCurrencyIso4217Code(runnable);
                break;
            case 1:
                aFj1sSDK.getRevenue(runnable);
                break;
            case 2:
                aFj1sSDK.component2(runnable);
                break;
            default:
                aFj1sSDK.getMonetizationNetwork(runnable);
                break;
        }
    }
}
