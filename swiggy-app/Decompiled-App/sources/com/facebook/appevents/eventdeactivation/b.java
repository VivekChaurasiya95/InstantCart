package com.facebook.appevents.eventdeactivation;

import com.facebook.appevents.AppEvent;
import com.facebook.internal.o;
import com.facebook.internal.q;
import com.facebook.internal.x;
import com.facebook.k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static boolean b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16026a = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f16027c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashSet f16028d = new HashSet();

    public static final void b(ArrayList arrayList) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(b.class)) {
            return;
        }
        try {
            arrayList.getClass();
            if (b) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (f16028d.contains(((AppEvent) it.next()).f15933e)) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, b.class);
        }
    }

    public final synchronized void a() {
        try {
            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                return;
            }
            try {
                o oVarK = q.k(k.b(), false);
                if (oVarK == null) {
                    return;
                }
                String str = oVarK.f16319k;
                if (str != null && str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    f16027c.clear();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        if (jSONObject2 != null) {
                            if (jSONObject2.optBoolean("is_deprecated_event")) {
                                HashSet hashSet = f16028d;
                                next.getClass();
                                hashSet.add(next);
                            } else {
                                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                                next.getClass();
                                a aVar = new a(next, new ArrayList());
                                if (jSONArrayOptJSONArray != null) {
                                    aVar.c(x.H(jSONArrayOptJSONArray));
                                }
                                f16027c.add(aVar);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
