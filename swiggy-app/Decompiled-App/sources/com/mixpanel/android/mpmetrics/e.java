package com.mixpanel.android.mpmetrics;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends d {
    public final String toString() {
        JSONObject jSONObject = this.b;
        return jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
    }
}
