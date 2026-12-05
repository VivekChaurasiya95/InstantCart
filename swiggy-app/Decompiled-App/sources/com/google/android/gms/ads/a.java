package com.google.android.gms.ads;

import com.google.android.gms.ads.internal.client.zze;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20018a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f20020d;

    public a(int i2, String str, String str2, a aVar) {
        this.f20018a = i2;
        this.b = str;
        this.f20019c = str2;
        this.f20020d = aVar;
    }

    public final zze a() {
        zze zzeVar;
        a aVar = this.f20020d;
        if (aVar == null) {
            zzeVar = null;
        } else {
            zzeVar = new zze(aVar.f20018a, aVar.b, aVar.f20019c, null, null);
        }
        return new zze(this.f20018a, this.b, this.f20019c, zzeVar, null);
    }

    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Code", this.f20018a);
        jSONObject.put("Message", this.b);
        jSONObject.put("Domain", this.f20019c);
        a aVar = this.f20020d;
        if (aVar == null) {
            jSONObject.put("Cause", "null");
            return jSONObject;
        }
        jSONObject.put("Cause", aVar.b());
        return jSONObject;
    }

    public String toString() {
        try {
            JSONObject jSONObjectB = b();
            return jSONObjectB == null ? jSONObjectB.toString(2) : JSONObjectInstrumentation.toString(jSONObjectB, 2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
