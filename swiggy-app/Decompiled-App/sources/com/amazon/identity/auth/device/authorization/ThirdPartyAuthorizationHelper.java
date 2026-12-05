package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import androidx.appcompat.widget.a1;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizationManager;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.appid.AppIdentifier;
import com.amazon.identity.auth.device.authorization.api.AuthorizationListener;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.endpoint.TokenVendor;
import in.juspay.hypersdk.core.PaymentConstants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class ThirdPartyAuthorizationHelper extends AuthorizationHelper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f14750c;
    public static ServiceConnectionState serviceStatus = ServiceConnectionState.UNINITIATED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThirdPartyServiceHelper f14751a;
    public final d.c b;

    public ThirdPartyAuthorizationHelper(ThirdPartyServiceHelper thirdPartyServiceHelper) {
        if (d.c.f27352d == null) {
            d.c.f27352d = new d.c();
        }
        this.b = d.c.f27352d;
        this.f14751a = thirdPartyServiceHelper;
        f14750c = 0;
    }

    public final Bundle a(Bundle bundle) throws AuthError {
        Bundle bundleG;
        if (bundle.getBoolean(AuthzConstants.BUNDLE_KEY.GET_AUTH_CODE.val, false)) {
            String string = bundle.getString(AuthzConstants.BUNDLE_KEY.CODE_CHALLENGE.val);
            String string2 = bundle.getString(AuthzConstants.BUNDLE_KEY.CODE_CHALLENGE_METHOD.val);
            if (TextUtils.isEmpty(string)) {
                throw new AuthError("Must provide code challenge parameter.", AuthError.ERROR_TYPE.ERROR_MISSING_CODE_CHALLENGE);
            }
            bundleG = a1.g("code_challenge", string, "code_challenge_method", string2);
        } else {
            d.c cVar = this.b;
            cVar.getClass();
            byte[] bArr = new byte[32];
            new SecureRandom().nextBytes(bArr);
            String strEncodeToString = Base64.encodeToString(bArr, 11);
            cVar.f27353a = strEncodeToString;
            try {
                cVar.b = "S256";
                cVar.f27354c = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(strEncodeToString.getBytes()), 11);
            } catch (NoSuchAlgorithmException unused) {
                cVar.b = "plain";
                cVar.f27354c = cVar.f27353a;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("code_challenge_method", cVar.b);
            bundle2.putString("code_challenge", cVar.f27354c);
            bundleG = bundle2;
        }
        AuthzConstants.BUNDLE_KEY bundle_key = AuthzConstants.BUNDLE_KEY.SCOPE_DATA;
        if (bundle.getString(bundle_key.val) != null) {
            bundleG.putString("scope_data", bundle.getString(bundle_key.val));
        }
        AuthzConstants.BUNDLE_KEY bundle_key2 = AuthzConstants.BUNDLE_KEY.X_AMAZON_OPTIONS;
        if (bundle.getString(bundle_key2.val) != null) {
            bundleG.putString("com.amazon.oauth2.options", bundle.getString(bundle_key2.val));
        }
        bundleG.putString(PaymentConstants.CLIENT_ID, bundle.getString(AuthzConstants.BUNDLE_KEY.CLIENT_ID.val));
        return bundleG;
    }

    public void authorize(AuthorizeRequest authorizeRequest, Context context, String str, String str2, String str3, String[] strArr, boolean z, TokenVendor tokenVendor, AuthorizationListener authorizationListener, Bundle bundle) throws AuthError {
        Bundle bundle2 = bundle;
        int i2 = j.a.f87218a;
        if (Looper.getMainLooper() != null && Looper.getMainLooper() == Looper.myLooper()) {
            defpackage.e.f("authorize started on main thread");
            return;
        }
        new AppIdentifier();
        AppInfo appInfoA = AppIdentifier.a(context, str);
        tokenVendor.getClass();
        ArrayList arrayListI = f.i.J(context).i(null, null);
        String[] commonScopesForAuthorization = AuthorizationHelper.getCommonScopesForAuthorization(context, strArr, arrayListI);
        boolean z2 = bundle2.getBoolean(AuthzConstants.BUNDLE_KEY.SANDBOX.val, false);
        Bundle bundle3 = Bundle.EMPTY;
        if (bundle2 == bundle3) {
            bundle2 = new Bundle();
        }
        Bundle bundle4 = bundle2;
        bundle4.putBoolean(AuthzConstants.BUNDLE_KEY.CHECK_API_KEY.val, false);
        bundle4.putBoolean(AuthzConstants.BUNDLE_KEY.RETURN_CODE.val, true);
        bundle4.putString("com.amazon.identity.auth.device.authorization.region", AuthorizationManager.getRegion(context).getStringValue());
        bundle4.putString(AuthzConstants.BUNDLE_KEY.CLIENT_ID.val, str2);
        bundle4.putString(AuthzConstants.BUNDLE_KEY.SDK_VERSION.val, "LWAAndroidSDK3.0.7");
        try {
            bundle4.putBundle(AuthzConstants.BUNDLE_KEY.EXTRA_URL_PARAMS.val, a(bundle4));
            if (!z2 && ((context.getSharedPreferences("com.amazon.lwa.LWASharedPreferences", 0).getBoolean("com.amazon.lwa.isTokenObtainedFromSSO", false) || arrayListI.size() == 0) && (bundle3 = (Bundle) new d.d(commonScopesForAuthorization, bundle4).b(context, this.f14751a)) == null)) {
                bundle3 = new Bundle();
            }
            if (bundle3.containsKey("code") && !TextUtils.isEmpty(bundle3.getString("code"))) {
                if (bundle4.getBoolean(AuthzConstants.BUNDLE_KEY.GET_AUTH_CODE.val, false)) {
                    AuthorizationHelper.sendAuthorizationCodeAsResponse(bundle3.getString("code"), str2, str3, authorizationListener);
                    return;
                }
                String str4 = this.b.f27353a;
                j.a.b.execute(new d.b(context, bundle3, bundle4, new AppIdentifier(), this, new com.google.android.exoplayer2.text.pgs.c(authorizationListener, 18), new TokenVendor(), str, str4));
                context.getSharedPreferences("com.amazon.lwa.LWASharedPreferences", 0).edit().putBoolean("com.amazon.lwa.isTokenObtainedFromSSO", true).commit();
                return;
            }
            if (!bundle3.containsKey(AuthError.AUTH_ERROR_EXECEPTION) && !bundle3.containsKey(AuthzConstants.BUNDLE_KEY.AUTHORIZE.val) && !bundle3.containsKey(AuthzConstants.BUNDLE_KEY.CAUSE_ID.val)) {
                f.h.J(context).j();
                new Handler(Looper.getMainLooper()).post(new k(this, z, z2, authorizeRequest, context, str2, commonScopesForAuthorization, authorizationListener, bundle4, appInfoA));
                return;
            }
            bundle3.setClassLoader(context.getClassLoader());
            if (bundle3.containsKey(AuthzConstants.BUNDLE_KEY.CAUSE_ID.val)) {
                authorizationListener.onCancel(bundle3);
                return;
            }
            if (bundle3.containsKey(AuthError.AUTH_ERROR_EXECEPTION)) {
                authorizationListener.onError(AuthError.extractError(bundle3));
                return;
            }
            f.f.e(context);
            Bundle bundle5 = new Bundle();
            bundle5.putString(AuthzConstants.BUNDLE_KEY.AUTHORIZE.val, "authorized via service");
            authorizationListener.onSuccess(bundle5);
        } catch (AuthError e2) {
            authorizationListener.onError(e2);
        }
    }

    public ThirdPartyAuthorizationHelper() {
        this(new ThirdPartyServiceHelper());
    }

    public static void a(ThirdPartyAuthorizationHelper thirdPartyAuthorizationHelper, AuthorizeRequest authorizeRequest, Context context, String str, String[] strArr, AuthorizationListener authorizationListener, Bundle bundle, AppInfo appInfo) throws AuthError {
        thirdPartyAuthorizationHelper.getClass();
        bundle.getBundle(AuthzConstants.BUNDLE_KEY.EXTRA_URL_PARAMS.val).remove(PaymentConstants.CLIENT_ID);
        InstrumentUtil.addMetricEvent("StartingAuthWithBrowser", "LWA_LITE_SDK.AUTHORIZE_WITH_BROWSER", context, (String) null, (String) null);
        InstrumentUtil.addMetricEvent("LoginWithCCTInvoked", "LWA_LITE_SDK.BUSINESS_METRICS", context, (String) null, (String) null);
        com.amazon.identity.auth.device.d.getInstance(context).b(new AuthorizationRequest(authorizeRequest, str, strArr, bundle, appInfo, authorizationListener), context);
    }
}
