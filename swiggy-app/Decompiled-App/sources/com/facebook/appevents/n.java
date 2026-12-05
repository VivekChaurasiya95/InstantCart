package com.facebook.appevents;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import com.facebook.HttpMethod;
import com.facebook.p;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16202a;
    public final /* synthetic */ String b;

    public /* synthetic */ n(String str, int i2) {
        this.f16202a = i2;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        switch (this.f16202a) {
            case 0:
                String str = this.b;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(o.class)) {
                    return;
                }
                try {
                    str.getClass();
                    if (!o.f16204c.get()) {
                        o.f16203a.b();
                    }
                    SharedPreferences sharedPreferences = o.b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("com.facebook.appevents.UserDataStore.internalUserData", str).apply();
                        return;
                    } else {
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, o.class);
                    return;
                }
            default:
                String str2 = this.b;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.codeless.d.class)) {
                    return;
                }
                try {
                    Bundle bundle = new Bundle();
                    com.facebook.internal.c cVarV = c.v(com.facebook.k.a());
                    JSONArray jSONArray = new JSONArray();
                    String str3 = Build.MODEL;
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONArray.put(str3);
                    if ((cVarV != null ? cVarV.a() : null) != null) {
                        jSONArray.put(cVarV.a());
                    } else {
                        jSONArray.put("");
                    }
                    jSONArray.put("0");
                    jSONArray.put(com.facebook.appevents.internal.e.I() ? "1" : "0");
                    try {
                        locale = com.facebook.k.a().getResources().getConfiguration().locale;
                        break;
                    } catch (Exception unused) {
                        locale = null;
                    }
                    if (locale == null) {
                        locale = Locale.getDefault();
                        locale.getClass();
                    }
                    jSONArray.put(locale.getLanguage() + '_' + locale.getCountry());
                    String string = JSONArrayInstrumentation.toString(jSONArray);
                    string.getClass();
                    bundle.putString("device_session_id", com.facebook.appevents.codeless.d.a());
                    bundle.putString("extinfo", string);
                    String str4 = p.f16375j;
                    boolean z = true;
                    JSONObject jSONObject = new p(null, String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str2}, 1)), bundle, HttpMethod.POST, null).c().b;
                    AtomicBoolean atomicBoolean = com.facebook.appevents.codeless.d.f15980g;
                    if (jSONObject == null || !jSONObject.optBoolean("is_app_indexing_enabled", false)) {
                        z = false;
                    }
                    atomicBoolean.set(z);
                    if (atomicBoolean.get()) {
                        com.facebook.appevents.codeless.k kVar = com.facebook.appevents.codeless.d.f15977d;
                        if (kVar != null) {
                            kVar.c();
                        }
                    } else {
                        com.facebook.appevents.codeless.d.f15978e = null;
                    }
                    com.facebook.appevents.codeless.d.f15981h = false;
                    return;
                } catch (Throwable th2) {
                    com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.codeless.d.class);
                    return;
                }
        }
    }
}
