package com.facebook.appevents.codeless;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.facebook.LoggingBehavior;
import com.facebook.internal.r;
import com.facebook.p;
import com.facebook.s;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f16014e;
    public final WeakReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Timer f16016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16017d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f16015a = new Handler(Looper.getMainLooper());

    static {
        String canonicalName = k.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        f16014e = canonicalName;
    }

    public k(Activity activity) {
        this.b = new WeakReference(activity);
    }

    public static final String a() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(k.class)) {
            return null;
        }
        try {
            return f16014e;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, k.class);
            return null;
        }
    }

    public final void b(p pVar, String str) {
        String str2 = f16014e;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this) || pVar == null) {
            return;
        }
        try {
            s sVarC = pVar.c();
            try {
                JSONObject jSONObject = sVarC.b;
                if (jSONObject == null) {
                    LogInstrumentation.e(str2, "Error sending UI component tree to Facebook: " + sVarC.f16396c);
                    return;
                }
                if ("true".equals(jSONObject.optString("success"))) {
                    com.moengage.pushbase.a aVar = r.f16328d;
                    com.moengage.pushbase.a.I(LoggingBehavior.APP_EVENTS, str2, "Successfully send UI component tree to server");
                    this.f16017d = str;
                }
                if (jSONObject.has("is_app_indexing_enabled")) {
                    boolean z = jSONObject.getBoolean("is_app_indexing_enabled");
                    if (set.contains(d.class)) {
                        return;
                    }
                    try {
                        d.f15980g.set(z);
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, d.class);
                    }
                }
            } catch (JSONException e2) {
                LogInstrumentation.e(str2, "Error decoding server response.", e2);
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
        }
    }

    public final void c() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            try {
                com.facebook.k.c().execute(new androidx.work.impl.utils.c(7, this, new j(this, 0)));
            } catch (RejectedExecutionException e2) {
                LogInstrumentation.e(f16014e, "Error scheduling indexing job", e2);
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void d() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            if (((Activity) this.b.get()) == null) {
                return;
            }
            try {
                Timer timer = this.f16016c;
                if (timer != null) {
                    timer.cancel();
                }
                this.f16016c = null;
            } catch (Exception e2) {
                LogInstrumentation.e(f16014e, "Error unscheduling indexing job", e2);
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
