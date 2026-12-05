package com.amazonaws.waf.mobilesdk.j;

import com.amazonaws.waf.mobilesdk.token.WAFTokenRefreshObserver;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14866a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14867c;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f14866a = i2;
        this.b = obj;
        this.f14867c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14866a;
        Object obj = this.f14867c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                SDKError.valueOf((SDKError.InterfaceC0026SDKError) obj2, (WAFTokenRefreshObserver) obj);
                break;
            default:
                ((SDKError) obj2).SDKError((Runnable) obj);
                break;
        }
    }
}
