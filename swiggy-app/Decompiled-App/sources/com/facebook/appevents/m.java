package com.facebook.appevents;

import android.content.Context;
import android.os.Bundle;
import com.facebook.appevents.internal.AppEventsLoggerUtility$GraphAPIActivityType;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.p;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.internal.c f16171a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f16172c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f16173d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16174e;

    public m(com.facebook.internal.c cVar, String str) {
        this.f16171a = cVar;
        this.b = str;
    }

    public final synchronized void a(AppEvent appEvent) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            appEvent.getClass();
            if (this.f16172c.size() + this.f16173d.size() >= 1000) {
                this.f16174e++;
            } else {
                this.f16172c.add(appEvent);
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final synchronized void b(boolean z) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        if (z) {
            try {
                this.f16172c.addAll(this.f16173d);
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return;
            }
        }
        this.f16173d.clear();
        this.f16174e = 0;
    }

    public final synchronized List c() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            ArrayList arrayList = this.f16172c;
            this.f16172c = new ArrayList();
            return arrayList;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    public final int d(p pVar, Context context, boolean z, boolean z2) {
        Throwable th;
        Throwable th2;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return 0;
        }
        try {
            try {
                synchronized (this) {
                    try {
                        int i2 = this.f16174e;
                        com.facebook.appevents.eventdeactivation.b.b(this.f16172c);
                        this.f16173d.addAll(this.f16172c);
                        this.f16172c.clear();
                        JSONArray jSONArray = new JSONArray();
                        JSONArray jSONArray2 = new JSONArray();
                        for (AppEvent appEvent : this.f16173d) {
                            try {
                                if (z || !appEvent.f15931c) {
                                    jSONArray.put(appEvent.f15930a);
                                    jSONArray2.put(appEvent.b);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        if (jSONArray.length() != 0) {
                            e(pVar, context, i2, jSONArray, jSONArray2, z2);
                            return jSONArray.length();
                        }
                        try {
                            return 0;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                    }
                    com.facebook.internal.instrument.crashshield.a.a(th, this);
                    return 0;
                }
            } catch (Throwable th6) {
                th = th6;
                th = th;
            }
        } catch (Throwable th7) {
            th = th7;
            th = th;
        }
    }

    public final void e(p pVar, Context context, int i2, JSONArray jSONArray, JSONArray jSONArray2, boolean z) {
        JSONObject jSONObject;
        try {
            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                return;
            }
            try {
                jSONObject = com.facebook.appevents.internal.f.a(AppEventsLoggerUtility$GraphAPIActivityType.CUSTOM_APP_EVENTS, this.f16171a, this.b, z, context);
                if (this.f16174e > 0) {
                    jSONObject.put("num_skipped_events", i2);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            pVar.f16379c = jSONObject;
            Bundle bundle = pVar.f16380d;
            String string = JSONArrayInstrumentation.toString(jSONArray);
            string.getClass();
            bundle.putString("custom_events", string);
            if (com.facebook.internal.l.b(FeatureManager$Feature.IapLoggingLib5To7)) {
                bundle.putString("operational_parameters", JSONArrayInstrumentation.toString(jSONArray2));
            }
            pVar.f16381e = string;
            pVar.f16380d = bundle;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
