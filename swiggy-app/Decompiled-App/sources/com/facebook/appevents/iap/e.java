package com.facebook.appevents.iap;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16063a;
    public final /* synthetic */ InAppPurchaseUtils$BillingClientVersion b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f16064c;

    public /* synthetic */ e(InAppPurchaseUtils$BillingClientVersion inAppPurchaseUtils$BillingClientVersion, Context context, int i2) {
        this.f16063a = i2;
        this.b = inAppPurchaseUtils$BillingClientVersion;
        this.f16064c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f16063a;
        Context context = this.f16064c;
        InAppPurchaseUtils$BillingClientVersion inAppPurchaseUtils$BillingClientVersion = this.b;
        switch (i2) {
            case 0:
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(f.class)) {
                    try {
                        f fVar = f.f16065a;
                        String packageName = context.getPackageName();
                        packageName.getClass();
                        fVar.a(inAppPurchaseUtils$BillingClientVersion, packageName);
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, f.class);
                        return;
                    }
                    break;
                }
                break;
            default:
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(f.class)) {
                    try {
                        f fVar2 = f.f16065a;
                        String packageName2 = context.getPackageName();
                        packageName2.getClass();
                        fVar2.a(inAppPurchaseUtils$BillingClientVersion, packageName2);
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, f.class);
                    }
                    break;
                }
                break;
        }
    }
}
