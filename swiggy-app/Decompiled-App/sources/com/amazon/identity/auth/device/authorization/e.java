package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizationManager;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.thread.AuthzCallbackFuture;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14768a;
    public final /* synthetic */ AuthzCallbackFuture b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InternalAuthManager f14769c;

    public e(InternalAuthManager internalAuthManager, Context context, AuthzCallbackFuture authzCallbackFuture) {
        this.f14769c = internalAuthManager;
        this.f14768a = context;
        this.b = authzCallbackFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InternalAuthManager internalAuthManager = this.f14769c;
        Context context = this.f14768a;
        boolean zIsAPIKeyValid = internalAuthManager.isAPIKeyValid(context);
        AuthzCallbackFuture authzCallbackFuture = this.b;
        if (!zIsAPIKeyValid) {
            authzCallbackFuture.onError(new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
            return;
        }
        AuthError e2 = null;
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean(AuthzConstants.BUNDLE_KEY.SANDBOX.val, AuthorizationManager.isSandboxMode(context));
            TokenHelper.clearAuthStateServerSide(context, internalAuthManager.b, bundle);
            e = null;
        } catch (AuthError e3) {
            e = e3;
        }
        try {
            int i2 = f.f.b;
            new f.g().b(context, new ThirdPartyServiceHelper());
        } catch (AuthError e4) {
            e2 = e4;
        }
        f.f.e(context);
        if (e == null && e2 == null) {
            authzCallbackFuture.onSuccess(new Bundle());
        } else if (e != null) {
            authzCallbackFuture.onError(e);
        } else if (e2 != null) {
            authzCallbackFuture.onError(e2);
        }
    }
}
