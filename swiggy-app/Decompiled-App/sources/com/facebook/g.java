package com.facebook;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.internal.x;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.juspay.hyper.constants.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.material.shape.e f16254f = new com.google.android.material.shape.e(18);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static g f16255g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.localbroadcastmanager.content.c f16256a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AccessToken f16257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f16258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Date f16259e;

    public g(androidx.localbroadcastmanager.content.c cVar, b bVar) {
        cVar.getClass();
        this.f16256a = cVar;
        this.b = bVar;
        this.f16258d = new AtomicBoolean(false);
        this.f16259e = new Date(0L);
    }

    public final void a() {
        AccessToken accessToken = this.f16257c;
        if (accessToken == null) {
            return;
        }
        int i2 = 0;
        if (this.f16258d.compareAndSet(false, true)) {
            this.f16259e = new Date();
            final HashSet hashSet = new HashSet();
            final HashSet hashSet2 = new HashSet();
            final HashSet hashSet3 = new HashSet();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            androidx.camera.core.internal.j jVar = new androidx.camera.core.internal.j(1);
            m mVar = new m() { // from class: com.facebook.c
                /* JADX WARN: Code duplicated, block: B:33:0x0088  */
                @Override // com.facebook.m
                public final void a(s sVar) {
                    JSONArray jSONArrayOptJSONArray;
                    sVar.getClass();
                    JSONObject jSONObject = sVar.f16397d;
                    if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) == null) {
                        return;
                    }
                    atomicBoolean.set(true);
                    int length = jSONArrayOptJSONArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString(Labels.System.PERMISSION);
                            String strOptString2 = jSONObjectOptJSONObject.optString("status");
                            if (!x.n0(strOptString) && !x.n0(strOptString2)) {
                                strOptString2.getClass();
                                Locale locale = Locale.US;
                                locale.getClass();
                                String lowerCase = strOptString2.toLowerCase(locale);
                                lowerCase.getClass();
                                int iHashCode = lowerCase.hashCode();
                                if (iHashCode != -1309235419) {
                                    if (iHashCode != 280295099) {
                                        if (iHashCode == 568196142 && lowerCase.equals("declined")) {
                                            hashSet2.add(strOptString);
                                        } else {
                                            LogInstrumentation.w("AccessTokenManager", "Unexpected status: ".concat(lowerCase));
                                        }
                                    } else if (lowerCase.equals("granted")) {
                                        hashSet.add(strOptString);
                                    } else {
                                        LogInstrumentation.w("AccessTokenManager", "Unexpected status: ".concat(lowerCase));
                                    }
                                } else if (lowerCase.equals("expired")) {
                                    hashSet3.add(strOptString);
                                } else {
                                    LogInstrumentation.w("AccessTokenManager", "Unexpected status: ".concat(lowerCase));
                                }
                            }
                        }
                    }
                }
            };
            Bundle bundleB = com.airbnb.lottie.compose.a.b("fields", "permission,status");
            String str = p.f16375j;
            p pVarL = com.moengage.pushbase.a.L(accessToken, "me/permissions", mVar);
            pVarL.f16380d = bundleB;
            HttpMethod httpMethod = HttpMethod.GET;
            pVarL.f16384h = httpMethod;
            d dVar = new d(jVar, i2);
            String str2 = accessToken.f15890k;
            if (str2 == null) {
                str2 = "facebook";
            }
            f aVar = str2.equals("instagram") ? new com.moengage.core.internal.utils.a(22) : new in.swiggy.android.discovery.sheets.a(21);
            Bundle bundle = new Bundle();
            bundle.putString("grant_type", aVar.i());
            bundle.putString(PaymentConstants.CLIENT_ID, accessToken.f15887h);
            bundle.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            p pVarL2 = com.moengage.pushbase.a.L(accessToken, aVar.v(), dVar);
            pVarL2.f16380d = bundle;
            pVarL2.f16384h = httpMethod;
            r rVar = new r(pVarL, pVarL2);
            e eVar = new e(jVar, accessToken, atomicBoolean, hashSet, hashSet2, hashSet3, this);
            ArrayList arrayList = rVar.f16393d;
            if (!arrayList.contains(eVar)) {
                arrayList.add(eVar);
            }
            com.facebook.appevents.cloudbridge.c.O(rVar);
            AsyncTaskInstrumentation.executeOnExecutor(new q(rVar), k.c(), new Void[0]);
        }
    }

    public final void b(AccessToken accessToken, AccessToken accessToken2) {
        Intent intent = new Intent(k.a(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", accessToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", accessToken2);
        this.f16256a.c(intent);
    }

    public final void c(AccessToken accessToken, boolean z) {
        boolean zEquals;
        AccessToken accessToken2 = this.f16257c;
        this.f16257c = accessToken;
        this.f16258d.set(false);
        this.f16259e = new Date(0L);
        if (z) {
            SharedPreferences sharedPreferences = this.b.f16243a;
            if (accessToken != null) {
                try {
                    sharedPreferences.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", JSONObjectInstrumentation.toString(accessToken.a())).apply();
                } catch (JSONException | Exception unused) {
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
                Context contextA = k.a();
                x.B(contextA, "facebook.com");
                x.B(contextA, ".facebook.com");
                x.B(contextA, "https://facebook.com");
                x.B(contextA, "https://.facebook.com");
            }
        }
        if (accessToken2 == null) {
            zEquals = accessToken == null;
        } else {
            zEquals = accessToken2.equals(accessToken);
        }
        if (zEquals) {
            return;
        }
        b(accessToken2, accessToken);
        Context contextA2 = k.a();
        Date date = AccessToken.f15879l;
        AccessToken accessTokenV = com.facebook.appevents.f.v();
        AlarmManager alarmManager = (AlarmManager) contextA2.getSystemService("alarm");
        if (com.facebook.appevents.f.H()) {
            if ((accessTokenV != null ? accessTokenV.f15881a : null) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(contextA2, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, accessTokenV.f15881a.getTime(), PendingIntent.getBroadcast(contextA2, 0, intent, 67108864));
            } catch (Exception unused2) {
            }
        }
    }
}
