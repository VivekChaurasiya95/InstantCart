package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.appid.AppIdentifier;
import com.amazon.identity.auth.device.authorization.api.AuthorizationListener;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.endpoint.TokenVendor;

/* JADX INFO: loaded from: classes3.dex */
public final class AuthorizationResponseProcessor {
    public static void handleResponse(Context context, Uri uri, String[] strArr, boolean z, AuthorizationListener authorizationListener) {
        AuthorizationResponseParser authorizationResponseParser = new AuthorizationResponseParser();
        uri.toString();
        try {
            Bundle bundleExtractResultsBundle = authorizationResponseParser.extractResultsBundle(uri, strArr);
            if (bundleExtractResultsBundle.containsKey(AuthzConstants.BUNDLE_KEY.CAUSE_ID.val)) {
                authorizationListener.onCancel(bundleExtractResultsBundle);
                return;
            }
            if (bundleExtractResultsBundle.getBoolean(AuthzConstants.BUNDLE_KEY.GET_AUTH_CODE.val, false)) {
                AuthorizationHelper.sendAuthorizationCodeAsResponse(bundleExtractResultsBundle.getString("code"), InternalAuthManager.getInstance(context).getClientId(), InternalAuthManager.getInstance(context).getRedirectURI(context), authorizationListener);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("com.amazon.identity.auth.device.authorization.returnAccessToken", z);
            AuthorizationHelper authorizationHelper = new AuthorizationHelper();
            if (d.c.f27352d == null) {
                d.c.f27352d = new d.c();
            }
            String str = d.c.f27352d.f27353a;
            String packageName = context.getPackageName();
            TokenVendor tokenVendor = new TokenVendor();
            j.a.b.execute(new d.b(context, bundleExtractResultsBundle, bundle, new AppIdentifier(), authorizationHelper, new com.google.android.gms.auth.api.signin.internal.h(authorizationListener, 21), tokenVendor, packageName, str));
        } catch (AuthError e2) {
            if (authorizationListener != null) {
                authorizationListener.onError(e2);
            }
        }
    }
}
