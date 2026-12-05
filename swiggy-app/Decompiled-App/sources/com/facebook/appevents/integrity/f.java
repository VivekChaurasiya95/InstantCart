package com.facebook.appevents.integrity;

import com.facebook.internal.o;
import com.facebook.internal.q;
import com.facebook.internal.x;
import com.facebook.k;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static boolean b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f16130a = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashMap f16131c = new HashMap();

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
                f16131c = new HashMap();
                JSONArray jSONArray = oVarK.o;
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
                        if (string != null && (hashSetG = x.G(jSONArray2)) != null) {
                            f16131c.put(string, hashSetG);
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
