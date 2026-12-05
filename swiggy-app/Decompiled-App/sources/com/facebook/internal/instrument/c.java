package com.facebook.internal.instrument;

import android.os.Build;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16288a;
    public InstrumentData$Type b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONArray f16289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f16293g;

    public final boolean a() {
        String str = this.f16292f;
        Long l2 = this.f16293g;
        InstrumentData$Type instrumentData$Type = this.b;
        int i2 = instrumentData$Type == null ? -1 : b.f16287a[instrumentData$Type.ordinal()];
        if (i2 == 1) {
            return (this.f16289c == null || l2 == null) ? false : true;
        }
        if (i2 != 2) {
            return ((i2 != 3 && i2 != 4 && i2 != 5) || str == null || l2 == null) ? false : true;
        }
        return (str == null || this.f16291e == null || l2 == null) ? false : true;
    }

    public final void b() {
        if (a()) {
            coil3.svg.internal.a.b0(this.f16288a, toString());
        }
    }

    public final String toString() {
        Long l2 = this.f16293g;
        InstrumentData$Type instrumentData$Type = this.b;
        int i2 = instrumentData$Type == null ? -1 : b.f16287a[instrumentData$Type.ordinal()];
        JSONObject jSONObject = null;
        try {
            if (i2 == 1) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = this.f16289c;
                if (jSONArray != null) {
                    jSONObject2.put("feature_names", jSONArray);
                }
                if (l2 != null) {
                    jSONObject2.put("timestamp", l2);
                }
                jSONObject = jSONObject2;
            } else if (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("device_os_version", Build.VERSION.RELEASE);
                jSONObject3.put("device_model", Build.MODEL);
                String str = this.f16290d;
                if (str != null) {
                    jSONObject3.put("app_version", str);
                }
                if (l2 != null) {
                    jSONObject3.put("timestamp", l2);
                }
                String str2 = this.f16291e;
                if (str2 != null) {
                    jSONObject3.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, str2);
                }
                String str3 = this.f16292f;
                if (str3 != null) {
                    jSONObject3.put("callstack", str3);
                }
                if (instrumentData$Type != null) {
                    jSONObject3.put("type", instrumentData$Type);
                }
                jSONObject = jSONObject3;
            }
        } catch (JSONException unused) {
        }
        if (jSONObject == null) {
            String string = JSONObjectInstrumentation.toString(new JSONObject());
            string.getClass();
            return string;
        }
        String string2 = JSONObjectInstrumentation.toString(jSONObject);
        string2.getClass();
        return string2;
    }
}
