package com.facebook.appevents.suggestedevents;

import android.app.Activity;
import androidx.camera.camera2.internal.i;
import com.facebook.appevents.ml.ModelManager$Task;
import com.facebook.internal.o;
import com.facebook.internal.q;
import com.facebook.k;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.m;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f16226a = new d();
    public static final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashSet f16227c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashSet f16228d = new LinkedHashSet();

    public static final synchronized void a() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(d.class)) {
            return;
        }
        try {
            k.c().execute(new i(10));
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, d.class);
        }
    }

    public static final void d(Activity activity) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(d.class)) {
            return;
        }
        try {
            if (!b.get() || !a.g() || (f16227c.isEmpty() && f16228d.isEmpty())) {
                HashMap map = e.f16229d;
                m.q0(activity);
                return;
            }
            HashMap map2 = e.f16229d;
            m.p0(activity);
        } catch (Exception unused) {
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, d.class);
        }
    }

    public final void b() {
        String str;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            o oVarK = q.k(k.b(), false);
            if (oVarK != null && (str = oVarK.f16318j) != null) {
                c(str);
                if (f16227c.isEmpty() && f16228d.isEmpty()) {
                    return;
                }
                File fileE = com.facebook.appevents.ml.f.e(ModelManager$Task.MTML_APP_EVENT_PREDICTION);
                if (fileE == null) {
                    return;
                }
                a.f(fileE);
                WeakReference weakReference = com.facebook.appevents.internal.d.f16154l;
                Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
                if (activity != null) {
                    d(activity);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void c(String str) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("production_events")) {
                JSONArray jSONArray = jSONObject.getJSONArray("production_events");
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    LinkedHashSet linkedHashSet = f16227c;
                    String string = jSONArray.getString(i2);
                    string.getClass();
                    linkedHashSet.add(string);
                }
            }
            if (jSONObject.has("eligible_for_prediction_events")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("eligible_for_prediction_events");
                int length2 = jSONArray2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    LinkedHashSet linkedHashSet2 = f16228d;
                    String string2 = jSONArray2.getString(i3);
                    string2.getClass();
                    linkedHashSet2.add(string2);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
