package com.facebook.appevents.restrictivedatafilter;

import com.facebook.internal.o;
import com.facebook.internal.q;
import com.facebook.internal.x;
import com.facebook.k;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static boolean b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16214a = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f16215c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CopyOnWriteArraySet f16216d = new CopyOnWriteArraySet();

    public final String a(String str, String str2) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                try {
                    for (a aVar : new ArrayList(f16215c)) {
                        if (aVar != null && Intrinsics.e(str, aVar.a())) {
                            for (String str3 : ((HashMap) aVar.b()).keySet()) {
                                if (Intrinsics.e(str2, str3)) {
                                    return (String) ((HashMap) aVar.b()).get(str3);
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    LogInstrumentation.w("com.facebook.appevents.restrictivedatafilter.b", "getMatchedRuleType failed", e2);
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final void b() {
        String str;
        CopyOnWriteArraySet copyOnWriteArraySet = f16216d;
        ArrayList arrayList = f16215c;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            o oVarK = q.k(k.b(), false);
            if (oVarK != null && (str = oVarK.f16319k) != null && str.length() != 0) {
                JSONObject jSONObject = new JSONObject(str);
                arrayList.clear();
                copyOnWriteArraySet.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2 != null) {
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                        next.getClass();
                        a aVar = new a(next, new HashMap());
                        if (jSONObjectOptJSONObject != null) {
                            aVar.c(x.J(jSONObjectOptJSONObject));
                            arrayList.add(aVar);
                        }
                        if (jSONObject2.has("process_event_name")) {
                            copyOnWriteArraySet.add(aVar.a());
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
