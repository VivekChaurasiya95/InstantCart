package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizationManager;
import com.amazon.identity.auth.device.appid.AppIdentifier;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.thread.AuthzCallbackFuture;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14762a;
    public final /* synthetic */ AuthzCallbackFuture b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String[] f14763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InternalAuthManager f14764d;

    public c(InternalAuthManager internalAuthManager, Context context, AuthzCallbackFuture authzCallbackFuture, String[] strArr) {
        this.f14764d = internalAuthManager;
        this.f14762a = context;
        this.b = authzCallbackFuture;
        this.f14763c = strArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AuthzCallbackFuture authzCallbackFuture = this.b;
        InternalAuthManager internalAuthManager = this.f14764d;
        Context context = this.f14762a;
        try {
            if (!internalAuthManager.isAPIKeyValid(context)) {
                authzCallbackFuture.onError(new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean(AuthzConstants.BUNDLE_KEY.SANDBOX.val, AuthorizationManager.isSandboxMode(context));
            TokenHelper.getToken(context, context.getPackageName(), internalAuthManager.f14745a, this.f14763c, new f.b(this), new AppIdentifier(), bundle);
        } catch (AuthError e2) {
            authzCallbackFuture.onError(e2);
        }
    }
}
