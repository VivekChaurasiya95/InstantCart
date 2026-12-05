package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements AFd1vSDK.AFa1ySDK, AFf1mSDK, com.google.android.gms.tasks.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f14954a;

    public /* synthetic */ b(Object obj) {
        this.f14954a = obj;
    }

    @Override // com.appsflyer.internal.AFd1vSDK.AFa1ySDK
    public void onConfigurationChanged(boolean z) {
        ((AFa1tSDK) this.f14954a).getMonetizationNetwork(z);
    }

    @Override // com.appsflyer.internal.AFf1mSDK
    public void onRemoteConfigUpdateFinished(AFf1nSDK aFf1nSDK) {
        ((AFa1tSDK) this.f14954a).getCurrencyIso4217Code(aFf1nSDK);
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        AFb1cSDK.AFAdRevenueData((AFb1cSDK) this.f14954a, (com.google.android.gms.appset.b) obj);
    }
}
