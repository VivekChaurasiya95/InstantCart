package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizationManager;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.authorization.api.AuthorizationListener;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14757a;
    public final /* synthetic */ AuthorizationListener b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f14758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AuthorizeRequest f14759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String[] f14760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InternalAuthManager f14761f;

    public b(InternalAuthManager internalAuthManager, Context context, AuthorizationListener authorizationListener, Bundle bundle, AuthorizeRequest authorizeRequest, String[] strArr) {
        this.f14761f = internalAuthManager;
        this.f14757a = context;
        this.b = authorizationListener;
        this.f14758c = bundle;
        this.f14759d = authorizeRequest;
        this.f14760e = strArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InternalAuthManager internalAuthManager = this.f14761f;
        Context context = this.f14757a;
        boolean zIsAPIKeyValid = internalAuthManager.isAPIKeyValid(context);
        AuthorizationListener authorizationListener = this.b;
        if (!zIsAPIKeyValid) {
            authorizationListener.onError(new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
            return;
        }
        Bundle bundle = this.f14758c;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        AuthzConstants.BUNDLE_KEY bundle_key = AuthzConstants.BUNDLE_KEY.SANDBOX;
        if (!bundle2.containsKey(bundle_key.val)) {
            bundle2.putBoolean(bundle_key.val, AuthorizationManager.isSandboxMode(context));
        }
        try {
            new ThirdPartyAuthorizationHelper().authorize(this.f14759d, context, context.getPackageName(), internalAuthManager.f14745a, internalAuthManager.getRedirectURI(context), this.f14760e, true, InternalAuthManager.f14743d, this.b, bundle2);
        } catch (AuthError e2) {
            authorizationListener.onError(e2);
        }
    }
}
