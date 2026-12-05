package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.authorization.api.AuthorizationListener;
import com.amazon.identity.auth.device.dataobject.AppInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f14773a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AuthorizeRequest f14774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f14775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f14776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String[] f14777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AuthorizationListener f14778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bundle f14779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AppInfo f14780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ThirdPartyAuthorizationHelper f14781j;

    public k(ThirdPartyAuthorizationHelper thirdPartyAuthorizationHelper, boolean z, boolean z2, AuthorizeRequest authorizeRequest, Context context, String str, String[] strArr, AuthorizationListener authorizationListener, Bundle bundle, AppInfo appInfo) {
        this.f14781j = thirdPartyAuthorizationHelper;
        this.f14773a = z;
        this.b = z2;
        this.f14774c = authorizeRequest;
        this.f14775d = context;
        this.f14776e = str;
        this.f14777f = strArr;
        this.f14778g = authorizationListener;
        this.f14779h = bundle;
        this.f14780i = appInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AuthorizationListener authorizationListener = this.f14778g;
        try {
            if (!this.f14773a && !this.b) {
                authorizationListener.onError(new AuthError("WebView is not allowed for Authorization", AuthError.ERROR_TYPE.ERROR_BAD_PARAM));
                return;
            }
            ThirdPartyAuthorizationHelper.a(this.f14781j, this.f14774c, this.f14775d, this.f14776e, this.f14777f, authorizationListener, this.f14779h, this.f14780i);
            this.f14775d.getSharedPreferences("com.amazon.lwa.LWASharedPreferences", 0).edit().putBoolean("com.amazon.lwa.isTokenObtainedFromSSO", false).commit();
        } catch (AuthError e2) {
            authorizationListener.onError(e2);
        }
    }
}
