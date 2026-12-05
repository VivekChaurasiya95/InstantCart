package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14968a;
    public final /* synthetic */ AFj1nSDK b;

    public /* synthetic */ n(AFj1nSDK aFj1nSDK, int i2) {
        this.f14968a = i2;
        this.b = aFj1nSDK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14968a;
        AFj1nSDK aFj1nSDK = this.b;
        switch (i2) {
            case 0:
                aFj1nSDK.areAllFieldsValid();
                break;
            case 1:
                aFj1nSDK.component1();
                break;
            default:
                aFj1nSDK.component4();
                break;
        }
    }
}
