package com.facebook.appevents.integrity;

import android.os.Bundle;
import com.facebook.internal.o;
import com.facebook.internal.q;
import com.facebook.internal.x;
import com.facebook.k;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static boolean b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f16132a = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashSet f16133c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static HashMap f16134d = new HashMap();

    public static final void b(Bundle bundle, String str) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return;
        }
        try {
            str.getClass();
            if (b && bundle != null) {
                if (!f16133c.isEmpty() || f16134d.containsKey(str)) {
                    JSONArray jSONArray = new JSONArray();
                    try {
                        HashSet hashSet = (HashSet) f16134d.get(str);
                        for (String str2 : new ArrayList(bundle.keySet())) {
                            g gVar = f16132a;
                            str2.getClass();
                            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(gVar)) {
                                try {
                                    if (f16133c.contains(str2) || (hashSet != null && !hashSet.isEmpty() && hashSet.contains(str2))) {
                                        bundle.remove(str2);
                                        jSONArray.put(str2);
                                    }
                                } catch (Throwable th) {
                                    com.facebook.internal.instrument.crashshield.a.a(th, gVar);
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (jSONArray.length() > 0) {
                        bundle.putString("_filteredKey", JSONArrayInstrumentation.toString(jSONArray));
                    }
                }
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, g.class);
        }
    }

    public final void a() {
        HashSet hashSetG;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            o oVarK = q.k(k.b(), false);
            if (oVarK == null) {
                return;
            }
            try {
                f16133c = new HashSet();
                f16134d = new HashMap();
                JSONArray jSONArray = oVarK.p;
                if (jSONArray == null || jSONArray.length() == 0) {
                    return;
                }
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    boolean zHas = jSONObject.has(PayU3DS2Constants.KEY);
                    boolean zHas2 = jSONObject.has("value");
                    if (zHas && zHas2) {
                        String string = jSONObject.getString(PayU3DS2Constants.KEY);
                        JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                        if (jSONArray2 != null && (hashSetG = x.G(jSONArray2)) != null) {
                            if (string.equals("_MTSDK_Default_")) {
                                f16133c = hashSetG;
                            } else {
                                f16134d.put(string, hashSetG);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
