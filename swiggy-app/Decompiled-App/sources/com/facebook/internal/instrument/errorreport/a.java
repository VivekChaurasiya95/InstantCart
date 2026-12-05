package com.facebook.internal.instrument.errorreport;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.payload.AbstractFileStore;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16298a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f16299c;

    public a(String str) {
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        this.f16299c = lValueOf;
        this.b = str;
        StringBuffer stringBuffer = new StringBuffer("error_log_");
        stringBuffer.append(lValueOf.longValue());
        stringBuffer.append(AbstractFileStore.FILE_SUFFIX);
        String string = stringBuffer.toString();
        string.getClass();
        this.f16298a = string;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l2 = this.f16299c;
            if (l2 != null) {
                jSONObject.put("timestamp", l2);
            }
            jSONObject.put("error_message", this.b);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return super.toString();
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }
}
