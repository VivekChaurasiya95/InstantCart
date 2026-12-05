package com.facebook.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f16306a;
    public static final ConcurrentLinkedQueue b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f16307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Long f16308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static com.facebook.internal.gatekeeper.b f16309e;

    static {
        kotlin.jvm.internal.q.a(n.class).f();
        f16306a = new AtomicBoolean(false);
        b = new ConcurrentLinkedQueue();
        f16307c = new ConcurrentHashMap();
    }

    public static JSONObject a() {
        Bundle bundleB = com.airbnb.lottie.compose.a.b("platform", "android");
        com.facebook.k kVar = com.facebook.k.f16347a;
        bundleB.putString("sdk_version", "18.1.3");
        bundleB.putString("fields", "gatekeepers");
        String str = com.facebook.p.f16375j;
        com.facebook.p pVarL = com.moengage.pushbase.a.L(null, String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1)), null);
        pVarL.f16380d = bundleB;
        JSONObject jSONObject = pVarL.c().f16397d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final boolean b(String str, String str2, boolean z) {
        HashMap map;
        ConcurrentHashMap concurrentHashMap;
        Boolean bool;
        str.getClass();
        ArrayList<com.facebook.internal.gatekeeper.a> arrayList = null;
        c(null);
        ConcurrentHashMap concurrentHashMap2 = f16307c;
        if (concurrentHashMap2.containsKey(str2)) {
            com.facebook.internal.gatekeeper.b bVar = f16309e;
            if (bVar != null && (concurrentHashMap = (ConcurrentHashMap) bVar.f16279a.get(str2)) != null) {
                arrayList = new ArrayList(concurrentHashMap.size());
                Iterator it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add((com.facebook.internal.gatekeeper.a) ((Map.Entry) it.next()).getValue());
                }
            }
            if (arrayList != null) {
                map = new HashMap();
                for (com.facebook.internal.gatekeeper.a aVar : arrayList) {
                    map.put(aVar.a(), Boolean.valueOf(aVar.b()));
                }
            } else {
                HashMap map2 = new HashMap();
                JSONObject jSONObject = (JSONObject) concurrentHashMap2.get(str2);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    next.getClass();
                    map2.put(next, Boolean.valueOf(jSONObject.optBoolean(next)));
                }
                com.facebook.internal.gatekeeper.b bVar2 = f16309e;
                if (bVar2 == null) {
                    bVar2 = new com.facebook.internal.gatekeeper.b(0);
                }
                ArrayList<com.facebook.internal.gatekeeper.a> arrayList2 = new ArrayList(map2.size());
                for (Map.Entry entry : map2.entrySet()) {
                    arrayList2.add(new com.facebook.internal.gatekeeper.a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                for (com.facebook.internal.gatekeeper.a aVar2 : arrayList2) {
                    concurrentHashMap3.put(aVar2.a(), aVar2);
                }
                bVar2.f16279a.put(str2, concurrentHashMap3);
                f16309e = bVar2;
                map = map2;
            }
        } else {
            map = new HashMap();
        }
        return (map.containsKey(str) && (bool = (Boolean) map.get(str)) != null) ? bool.booleanValue() : z;
    }

    public static final synchronized void c(k kVar) {
        if (kVar != null) {
            try {
                b.add(kVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        String strB = com.facebook.k.b();
        Long l2 = f16308d;
        if (l2 != null && System.currentTimeMillis() - l2.longValue() < 3600000 && f16307c.containsKey(strB)) {
            e();
            return;
        }
        Context contextA = com.facebook.k.a();
        String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{strB}, 1));
        JSONObject jSONObject = null;
        String string = contextA.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
        if (!x.n0(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException unused) {
                com.facebook.k kVar2 = com.facebook.k.f16347a;
            }
            if (jSONObject != null) {
                d(strB, jSONObject);
            }
        }
        Executor executorC = com.facebook.k.c();
        if (f16306a.compareAndSet(false, true)) {
            executorC.execute(new m(strB, contextA, str));
        }
    }

    public static final synchronized JSONObject d(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            jSONObject2 = (JSONObject) f16307c.get(str);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(0) : null;
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            int length = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i2);
                    jSONObject2.put(jSONObject3.getString(PayU3DS2Constants.KEY), jSONObject3.getBoolean("value"));
                } catch (JSONException unused) {
                    com.facebook.k kVar = com.facebook.k.f16347a;
                }
            }
            f16307c.put(str, jSONObject2);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject2;
    }

    public static void e() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            k kVar = (k) concurrentLinkedQueue.poll();
            if (kVar != null) {
                handler.post(new defpackage.i(kVar, 13));
            }
        }
    }
}
