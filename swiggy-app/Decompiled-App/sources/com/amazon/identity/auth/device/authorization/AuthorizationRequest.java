package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.authorization.api.AuthorizationListener;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.net.MalformedURLException;

/* JADX INFO: loaded from: classes3.dex */
public class AuthorizationRequest extends com.amazon.identity.auth.device.c {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f14738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f14739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppInfo f14740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AuthorizationListener f14741f;

    public AuthorizationRequest(AuthorizeRequest authorizeRequest, String str, String[] strArr, Bundle bundle, AppInfo appInfo, AuthorizationListener authorizationListener) {
        super(authorizeRequest);
        this.b = str;
        this.f14738c = strArr;
        this.f14739d = bundle;
        this.f14740e = appInfo;
        this.f14741f = authorizationListener;
        if (authorizeRequest != null) {
            bundle.putString("InteractiveRequestType", authorizeRequest.getRequestType());
        }
    }

    @Override // com.amazon.identity.auth.device.c
    public String getUrl(Context context) throws AuthError {
        try {
            return AuthorizationHelper.getOAuth2Url(context, context.getPackageName(), this.b, this.f14738c, this.requestId, true, false, this.f14739d, this.f14740e);
        } catch (MalformedURLException e2) {
            throw new AuthError("MalformedURLException", e2, AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
        }
    }

    @Override // com.amazon.identity.auth.device.c
    public boolean handleResponse(Uri uri, Context context) {
        AuthorizationResponseProcessor.handleResponse(context, uri, this.f14738c, this.originalRequest != null, this.f14741f);
        return true;
    }
}
