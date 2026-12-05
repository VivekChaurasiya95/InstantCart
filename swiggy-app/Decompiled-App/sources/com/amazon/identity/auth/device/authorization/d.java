package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizationManager;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.thread.AuthzCallbackFuture;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14765a;
    public final /* synthetic */ AuthzCallbackFuture b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f14766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InternalAuthManager f14767d;

    public d(InternalAuthManager internalAuthManager, Context context, AuthzCallbackFuture authzCallbackFuture, Bundle bundle) {
        this.f14767d = internalAuthManager;
        this.f14765a = context;
        this.b = authzCallbackFuture;
        this.f14766c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InternalAuthManager internalAuthManager = this.f14767d;
        Context context = this.f14765a;
        if (!internalAuthManager.isAPIKeyValid(context)) {
            this.b.onError(new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
            return;
        }
        Bundle bundle = this.f14766c;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        AuthzConstants.BUNDLE_KEY bundle_key = AuthzConstants.BUNDLE_KEY.SANDBOX;
        if (!bundle2.containsKey(bundle_key.val)) {
            bundle2.putBoolean(bundle_key.val, AuthorizationManager.isSandboxMode(context));
        }
        ProfileHelper.getProfile(context, context.getPackageName(), bundle2, new i.c(this, 21));
    }
}
