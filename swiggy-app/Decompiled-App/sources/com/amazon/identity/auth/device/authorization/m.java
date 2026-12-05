package com.amazon.identity.auth.device.authorization;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m.a f14786a;
    public IInterface b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ThirdPartyAuthorizationServiceConnection f14787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Intent f14788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ResolveInfo f14789e;

    public m(m.a aVar, ThirdPartyAuthorizationServiceConnection thirdPartyAuthorizationServiceConnection, ResolveInfo resolveInfo, Intent intent) {
        this.f14786a = aVar;
        this.f14787c = thirdPartyAuthorizationServiceConnection;
        this.f14789e = resolveInfo;
        this.f14788d = intent;
    }
}
