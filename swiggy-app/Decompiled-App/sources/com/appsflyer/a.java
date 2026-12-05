package com.appsflyer;

import com.appsflyer.internal.AFg1gSDK;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14938a;
    public final /* synthetic */ AFg1gSDK[] b;

    public /* synthetic */ a(AFg1gSDK[] aFg1gSDKArr, int i2) {
        this.f14938a = i2;
        this.b = aFg1gSDKArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14938a;
        AFg1gSDK[] aFg1gSDKArr = this.b;
        switch (i2) {
            case 0:
                AFLogger.getMediationNetwork(aFg1gSDKArr);
                break;
            default:
                AFLogger.getCurrencyIso4217Code(aFg1gSDKArr);
                break;
        }
    }
}
