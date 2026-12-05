package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.api.authorization.Region;
import com.amazon.identity.auth.device.appid.AppIdentifier;
import com.amazon.identity.auth.device.authorization.api.AuthorizationListener;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.endpoint.TokenVendor;
import com.amazon.identity.auth.device.env.LWAEnvironment;
import com.amazon.identity.auth.device.shared.APIListener;
import com.amazon.identity.auth.device.thread.AuthzCallbackFuture;
import com.amazon.identity.auth.device.utils.DefaultLibraryInfo;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public class InternalAuthManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AppIdentifier f14742c = new AppIdentifier();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TokenVendor f14743d = new TokenVendor();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static InternalAuthManager f14744e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14745a;
    public final AppInfo b;

    public InternalAuthManager(Context context) {
        String str;
        AppIdentifier appIdentifier = f14742c;
        String packageName = context.getPackageName();
        appIdentifier.getClass();
        AppInfo appInfoA = AppIdentifier.a(context, packageName);
        this.b = appInfoA;
        if (appInfoA == null || (str = appInfoA.f14797e) == null) {
            com.google.gson.internal.c.t("Invalid API Key");
            throw null;
        }
        this.f14745a = str;
    }

    public static InternalAuthManager getInstance(Context context) {
        if (f14744e == null) {
            synchronized (InternalAuthManager.class) {
                try {
                    if (f14744e == null) {
                        f14744e = new InternalAuthManager(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f14744e;
    }

    public Future<Bundle> authorize(AuthorizeRequest authorizeRequest, Context context, String[] strArr, Bundle bundle, AuthorizationListener authorizationListener) {
        InstrumentUtil.addMetricEvent("authorizeStarted", "LWA_LITE_SDK.INTERNAL_AUTH_MANAGER_OPERATION", context, (String) null, (String) null);
        if (strArr == null || strArr.length == 0) {
            com.google.gson.internal.c.t("scopes must not be null or empty!");
            return null;
        }
        context.getPackageName();
        Arrays.toString(strArr);
        j.a.b.execute(new b(this, context, authorizationListener, bundle, authorizeRequest, strArr));
        return null;
    }

    public Future<Bundle> clearAuthorizationState(Context context, APIListener aPIListener) {
        AuthzCallbackFuture authzCallbackFuture = new AuthzCallbackFuture(aPIListener);
        context.getPackageName();
        j.a.b.execute(new e(this, context, authzCallbackFuture));
        return authzCallbackFuture;
    }

    public String getClientId() {
        return this.f14745a;
    }

    public Future<Bundle> getProfile(Context context, Bundle bundle, APIListener aPIListener) {
        context.getPackageName();
        AuthzCallbackFuture authzCallbackFuture = new AuthzCallbackFuture(aPIListener);
        j.a.b.execute(new d(this, context, authzCallbackFuture, bundle));
        return authzCallbackFuture;
    }

    public String getRedirectURI(Context context) {
        f14742c.getClass();
        return "amzn://" + context.getPackageName();
    }

    public Region getRegion(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.amazon.lwa.LWASharedPreferences", 0);
        Region region = Region.AUTO;
        Region regionValueOf = Region.valueOf(sharedPreferences.getString("com.amazon.lwa.regionMode", region.toString()));
        if (region != regionValueOf) {
            return regionValueOf;
        }
        h.a endpointDomainBuilder = LWAEnvironment.getEndpointDomainBuilder(context, this.b);
        endpointDomainBuilder.getClass();
        Region region2 = Region.NA;
        try {
            String str = endpointDomainBuilder.f27490f;
            if (str != null) {
                return (Region) h.a.f27485h.get("https://" + new URL(str).getHost());
            }
        } catch (MalformedURLException unused) {
        }
        return region2;
    }

    public Future<Bundle> getToken(Context context, String[] strArr, APIListener aPIListener) {
        if (strArr == null || strArr.length == 0) {
            com.google.gson.internal.c.t("scopes must not be null or empty!");
            return null;
        }
        context.getPackageName();
        Arrays.toString(strArr);
        AuthzCallbackFuture authzCallbackFuture = new AuthzCallbackFuture(aPIListener);
        j.a.b.execute(new c(this, context, authzCallbackFuture, strArr));
        return authzCallbackFuture;
    }

    public boolean isAPIKeyValid(Context context) {
        String packageName;
        f14742c.getClass();
        return (context == null || (packageName = context.getPackageName()) == null || AppIdentifier.a(context, packageName) == null || this.f14745a == null) ? false : true;
    }

    public void setRegion(Context context, Region region) {
        if (DefaultLibraryInfo.getLibraryRegion() != region) {
            context.getSharedPreferences("com.amazon.lwa.LWASharedPreferences", 0).edit().putString("com.amazon.lwa.regionMode", region.toString()).commit();
            DefaultLibraryInfo.setLibraryRegion(region);
        }
    }
}
