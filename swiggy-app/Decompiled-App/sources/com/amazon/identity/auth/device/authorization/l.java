package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.content.Intent;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14782a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ThirdPartyAuthorizationServiceConnection f14783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f14784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f14785e;

    public l(Context context, m mVar, ThirdPartyAuthorizationServiceConnection thirdPartyAuthorizationServiceConnection, Intent intent, CountDownLatch countDownLatch) {
        this.f14782a = context;
        this.b = mVar;
        this.f14783c = thirdPartyAuthorizationServiceConnection;
        this.f14784d = intent;
        this.f14785e = countDownLatch;
    }
}
