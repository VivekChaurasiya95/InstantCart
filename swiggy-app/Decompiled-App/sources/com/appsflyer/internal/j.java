package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14963a;
    public final /* synthetic */ AFd1uSDK b;

    public /* synthetic */ j(AFd1uSDK aFd1uSDK, int i2) {
        this.f14963a = i2;
        this.b = aFd1uSDK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14963a;
        AFd1uSDK aFd1uSDK = this.b;
        switch (i2) {
            case 0:
                AFd1uSDK.getMediationNetwork(aFd1uSDK);
                break;
            default:
                AFd1uSDK.getMonetizationNetwork(aFd1uSDK);
                break;
        }
    }
}
