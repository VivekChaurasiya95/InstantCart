package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.juspay.airborne.ota.Constants;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f16408a = new w();
    public static final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f16409c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v f16410d = new v(true, "com.facebook.sdk.AutoInitEnabled");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v f16411e = new v(true, "com.facebook.sdk.AutoLogAppEventsEnabled");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final v f16412f = new v(true, "com.facebook.sdk.AdvertiserIDCollectionEnabled");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final v f16413g = new v(false, "auto_event_setup_enabled");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final v f16414h = new v(true, "com.facebook.sdk.MonitorEnabled");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static SharedPreferences f16415i;

    public static final boolean b() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(w.class)) {
            return false;
        }
        try {
            f16408a.e();
            return f16412f.a();
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, w.class);
            return false;
        }
    }

    public static final boolean c() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(w.class)) {
            return false;
        }
        try {
            w wVar = f16408a;
            wVar.e();
            return wVar.a();
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, w.class);
            return false;
        }
    }

    public static final Boolean j() {
        String str = "";
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(w.class)) {
            try {
                f16408a.l();
                try {
                    SharedPreferences sharedPreferences = f16415i;
                    if (sharedPreferences == null) {
                        Intrinsics.l("userSettingPref");
                        throw null;
                    }
                    String string = sharedPreferences.getString(f16411e.b, "");
                    if (string != null) {
                        str = string;
                    }
                    if (str.length() > 0) {
                        return Boolean.valueOf(new JSONObject(str).getBoolean("value"));
                    }
                } catch (JSONException unused) {
                    k kVar = k.f16347a;
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, w.class);
                return null;
            }
        }
        return null;
    }

    public final boolean a() {
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            return false;
        }
        try {
            HashMap mapC = com.facebook.internal.q.c();
            if (mapC != null && !mapC.isEmpty()) {
                Boolean bool = (Boolean) mapC.get("auto_log_app_events_enabled");
                Boolean bool2 = (Boolean) mapC.get("auto_log_app_events_default");
                if (bool != null) {
                    return bool.booleanValue();
                }
                Boolean bool3 = null;
                if (!set.contains(this)) {
                    try {
                        Boolean boolJ = j();
                        if (boolJ != null || (boolJ = f()) != null) {
                            bool3 = boolJ;
                        }
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, this);
                    }
                }
                if (bool3 != null) {
                    return bool3.booleanValue();
                }
                if (bool2 != null) {
                    return bool2.booleanValue();
                }
                return true;
            }
            return f16411e.a();
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
            return false;
        }
    }

    public final void d() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            v vVar = f16413g;
            k(vVar);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (vVar.f16406c == null || jCurrentTimeMillis - vVar.f16407d >= 604800000) {
                vVar.f16406c = null;
                vVar.f16407d = 0L;
                if (f16409c.compareAndSet(false, true)) {
                    k.c().execute(new Runnable() { // from class: com.facebook.u
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.facebook.internal.o oVarK;
                            long j2 = jCurrentTimeMillis;
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(w.class)) {
                                return;
                            }
                            try {
                                if (w.f16412f.a() && (oVarK = com.facebook.internal.q.k(k.b(), false)) != null && oVarK.f16314f) {
                                    com.facebook.internal.c cVarV = com.facebook.appevents.c.v(k.a());
                                    String strA = (cVarV == null || cVarV.a() == null) ? null : cVarV.a();
                                    if (strA != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putString("advertiser_id", strA);
                                        bundle.putString("fields", "auto_event_setup_enabled");
                                        String str = p.f16375j;
                                        p pVarL = com.moengage.pushbase.a.L(null, Constants.APP_DIR, null);
                                        pVarL.f16380d = bundle;
                                        JSONObject jSONObject = pVarL.c().b;
                                        if (jSONObject != null) {
                                            v vVar2 = w.f16413g;
                                            vVar2.f16406c = Boolean.valueOf(jSONObject.optBoolean("auto_event_setup_enabled", false));
                                            vVar2.f16407d = j2;
                                            w.f16408a.m(vVar2);
                                        }
                                    }
                                }
                                w.f16409c.set(false);
                            } catch (Throwable th) {
                                com.facebook.internal.instrument.crashshield.a.a(th, w.class);
                            }
                        }
                    });
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void e() {
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (k.f16357l.get()) {
                if (b.compareAndSet(false, true)) {
                    SharedPreferences sharedPreferences = k.a().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                    sharedPreferences.getClass();
                    f16415i = sharedPreferences;
                    v[] vVarArr = {f16411e, f16412f, f16410d};
                    if (!set.contains(this)) {
                        for (int i2 = 0; i2 < 3; i2++) {
                            try {
                                v vVar = vVarArr[i2];
                                if (vVar == f16413g) {
                                    d();
                                } else if (vVar.f16406c == null) {
                                    k(vVar);
                                    if (vVar.f16406c == null) {
                                        g(vVar);
                                    }
                                } else {
                                    m(vVar);
                                }
                            } catch (Throwable th) {
                                com.facebook.internal.instrument.crashshield.a.a(th, this);
                                d();
                                i();
                                h();
                            }
                        }
                    }
                    d();
                    i();
                    h();
                }
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
        }
    }

    public final Boolean f() {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                l();
                try {
                    Context contextA = k.a();
                    ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                    applicationInfo.getClass();
                    Bundle bundle = applicationInfo.metaData;
                    if (bundle != null) {
                        v vVar = f16411e;
                        if (bundle.containsKey(vVar.b)) {
                            return Boolean.valueOf(applicationInfo.metaData.getBoolean(vVar.b));
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    k kVar = k.f16347a;
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final void g(v vVar) {
        String str = vVar.b;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            l();
            try {
                Context contextA = k.a();
                ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                applicationInfo.getClass();
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(str)) {
                    return;
                }
                vVar.f16406c = Boolean.valueOf(applicationInfo.metaData.getBoolean(str, vVar.f16405a));
                return;
            } catch (PackageManager.NameNotFoundException unused) {
                k kVar = k.f16347a;
                return;
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
        com.facebook.internal.instrument.crashshield.a.a(th, this);
    }

    public final void h() {
        int i2;
        int i3;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            if (b.get() && k.f16357l.get()) {
                Context contextA = k.a();
                int i4 = (f16410d.a() ? 1 : 0) | ((f16411e.a() ? 1 : 0) << 1) | ((f16412f.a() ? 1 : 0) << 2) | ((f16414h.a() ? 1 : 0) << 3);
                SharedPreferences sharedPreferences = f16415i;
                if (sharedPreferences == null) {
                    Intrinsics.l("userSettingPref");
                    throw null;
                }
                int i5 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                if (i5 != i4) {
                    SharedPreferences sharedPreferences2 = f16415i;
                    if (sharedPreferences2 == null) {
                        Intrinsics.l("userSettingPref");
                        throw null;
                    }
                    sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i4).apply();
                    try {
                        ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                        applicationInfo.getClass();
                        if (applicationInfo.metaData != null) {
                            String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                            boolean[] zArr = {true, true, true, true};
                            i2 = 0;
                            i3 = 0;
                            for (int i6 = 0; i6 < 4; i6++) {
                                try {
                                    i3 |= (applicationInfo.metaData.containsKey(strArr[i6]) ? 1 : 0) << i6;
                                    i2 |= (applicationInfo.metaData.getBoolean(strArr[i6], zArr[i6]) ? 1 : 0) << i6;
                                } catch (PackageManager.NameNotFoundException unused) {
                                }
                            }
                        } else {
                            i2 = 0;
                            i3 = 0;
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                    }
                    com.facebook.appevents.g gVar = new com.facebook.appevents.g(contextA, (String) null);
                    Bundle bundle = new Bundle();
                    bundle.putInt("usage", i3);
                    bundle.putInt(CLConstants.MODE_INITIAL, i2);
                    bundle.putInt("previous", i5);
                    bundle.putInt("current", i4);
                    if (((bundle.getInt("previous") & 2) != 0) || c()) {
                        gVar.g(bundle, "fb_sdk_settings_changed");
                    }
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void i() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            Context contextA = k.a();
            ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
            applicationInfo.getClass();
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                if (!bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled")) {
                    LogInstrumentation.w("com.facebook.w", "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (b()) {
                    return;
                }
                LogInstrumentation.w("com.facebook.w", "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void k(v vVar) {
        String str = "";
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            l();
            try {
                SharedPreferences sharedPreferences = f16415i;
                if (sharedPreferences == null) {
                    Intrinsics.l("userSettingPref");
                    throw null;
                }
                String string = sharedPreferences.getString(vVar.b, "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    vVar.f16406c = Boolean.valueOf(jSONObject.getBoolean("value"));
                    vVar.f16407d = jSONObject.getLong("last_timestamp");
                }
            } catch (JSONException unused) {
                k kVar = k.f16347a;
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void l() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            if (b.get()) {
            } else {
                throw new FacebookSdkNotInitializedException("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void m(v vVar) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            l();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", vVar.f16406c);
                jSONObject.put("last_timestamp", vVar.f16407d);
                SharedPreferences sharedPreferences = f16415i;
                if (sharedPreferences == null) {
                    Intrinsics.l("userSettingPref");
                    throw null;
                }
                sharedPreferences.edit().putString(vVar.b, JSONObjectInstrumentation.toString(jSONObject)).apply();
                h();
            } catch (Exception unused) {
                k kVar = k.f16347a;
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
