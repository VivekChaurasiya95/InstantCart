package com.facebook;

import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16247a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(in.swiggy.android.commonsui.ui.fragment.e eVar, String str) {
        this.f16247a = 1;
        this.b = str;
    }

    @Override // com.facebook.m
    public final void a(s sVar) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i2 = this.f16247a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                androidx.camera.core.internal.j jVar = (androidx.camera.core.internal.j) obj;
                sVar.getClass();
                JSONObject jSONObject3 = sVar.f16397d;
                if (jSONObject3 != null) {
                    jVar.f1678c = jSONObject3.optString("access_token");
                    jVar.f1677a = jSONObject3.optInt("expires_at");
                    jVar.b = jSONObject3.optInt("expires_in");
                    jVar.f1679d = Long.valueOf(jSONObject3.optLong("data_access_expiration_time"));
                    jVar.f1680e = jSONObject3.optString("graph_domain", null);
                    break;
                }
                break;
            case 1:
                String str = (String) obj;
                sVar.getClass();
                FacebookRequestError facebookRequestError = sVar.f16396c;
                JSONObject jSONObject4 = sVar.f16397d;
                if (facebookRequestError != null) {
                    LogInstrumentation.e("Profile", "Got unexpected exception: " + facebookRequestError.f15917i);
                } else if (jSONObject4 == null) {
                    defpackage.e.f("Required value was null.");
                } else {
                    com.facebook.internal.u.f16335a.put(str, jSONObject4);
                    in.swiggy.android.commonsui.ui.fragment.e.O(jSONObject4);
                }
                break;
            case 2:
                com.facebook.internal.instrument.c cVar = (com.facebook.internal.instrument.c) obj;
                sVar.getClass();
                try {
                    if (sVar.f16396c == null && (jSONObject = sVar.f16397d) != null && jSONObject.getBoolean("success")) {
                        coil3.svg.internal.a.s(cVar.f16288a);
                        break;
                    }
                } catch (JSONException unused) {
                    return;
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                sVar.getClass();
                try {
                    if (sVar.f16396c == null && (jSONObject2 = sVar.f16397d) != null && jSONObject2.getBoolean("success")) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            coil3.svg.internal.a.s(((com.facebook.internal.instrument.errorreport.a) it.next()).f16298a);
                        }
                        break;
                    }
                } catch (JSONException unused2) {
                    return;
                }
                break;
        }
    }

    public /* synthetic */ d(Object obj, int i2) {
        this.f16247a = i2;
        this.b = obj;
    }
}
