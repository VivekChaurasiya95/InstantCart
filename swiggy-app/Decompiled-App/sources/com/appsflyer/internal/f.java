package com.appsflyer.internal;

import android.content.Context;
import android.hardware.SensorEvent;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14958a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14959c;

    public /* synthetic */ f(int i2, Object obj, Object obj2) {
        this.f14958a = i2;
        this.b = obj;
        this.f14959c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14958a;
        Object obj = this.f14959c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                AFb1lSDK.getCurrencyIso4217Code((AFb1lSDK) obj2, (AFh1qSDK) obj);
                break;
            case 1:
                ((AFj1pSDK) obj2).G_((SensorEvent) obj);
                break;
            case 2:
                AFj1uSDK.getMonetizationNetwork((AFj1uSDK) obj2, (Context) obj);
                break;
            case 3:
                ((AFj1vSDK) obj2).getCurrencyIso4217Code((Context) obj);
                break;
            default:
                AFj1zSDK.getMonetizationNetwork((AFj1zSDK) obj2, (Context) obj);
                break;
        }
    }
}
