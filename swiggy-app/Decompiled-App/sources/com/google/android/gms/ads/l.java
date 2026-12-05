package com.google.android.gms.ads;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f20227e;

    public l(int i2, String str, String str2, a aVar, u uVar) {
        super(i2, str, str2, aVar);
        this.f20227e = uVar;
    }

    @Override // com.google.android.gms.ads.a
    public final JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        u uVar = this.f20227e;
        if (uVar == null) {
            jSONObjectB.put("Response Info", "null");
            return jSONObjectB;
        }
        jSONObjectB.put("Response Info", uVar.a());
        return jSONObjectB;
    }

    @Override // com.google.android.gms.ads.a
    public final String toString() {
        try {
            JSONObject jSONObjectB = b();
            return jSONObjectB == null ? jSONObjectB.toString(2) : JSONObjectInstrumentation.toString(jSONObjectB, 2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
