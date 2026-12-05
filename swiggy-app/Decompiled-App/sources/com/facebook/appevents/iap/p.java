package com.facebook.appevents.iap;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.p0;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f16104a = new p();

    /* JADX WARN: Code duplicated, block: B:13:0x001a A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:13:0x001a, B:11:0x0014, B:8:0x0010), top: B:91:0x0003, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0155  */
    /* JADX WARN: Code duplicated, block: B:70:0x0161  */
    /* JADX WARN: Code duplicated, block: B:95:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x018a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static l c(Context context) {
        s sVarD;
        s sVar;
        Class cls;
        Class cls2;
        Class cls3;
        Object objF;
        l lVar;
        Object objF2;
        Object objF3;
        synchronized (s.f16110g) {
            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(s.class)) {
                sVarD = null;
                if (sVarD == null) {
                    sVarD = d();
                }
                sVar = sVarD;
            } else {
                try {
                    sVarD = s.f16111h;
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, s.class);
                    sVarD = null;
                }
                if (sVarD == null) {
                    sVarD = d();
                }
                sVar = sVarD;
            }
            throw th;
        }
        if (sVar == null) {
            return null;
        }
        Class clsX = t.x("com.android.billingclient.api.BillingClient");
        Class clsX2 = t.x("com.android.billingclient.api.Purchase");
        Class clsX3 = t.x("com.android.billingclient.api.Purchase$PurchasesResult");
        Class clsX4 = t.x("com.android.billingclient.api.SkuDetails");
        Class clsX5 = t.x("com.android.billingclient.api.PurchaseHistoryRecord");
        Class clsX6 = t.x("com.android.billingclient.api.SkuDetailsResponseListener");
        Class clsX7 = t.x("com.android.billingclient.api.PurchaseHistoryResponseListener");
        if (clsX == null || clsX3 == null || clsX2 == null || clsX4 == null || clsX6 == null || clsX5 == null || clsX7 == null) {
            LogInstrumentation.w(l.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
            return null;
        }
        Method methodD = t.D(clsX, "queryPurchases", String.class);
        Method methodD2 = t.D(clsX3, "getPurchasesList", new Class[0]);
        Method methodD3 = t.D(clsX2, "getOriginalJson", new Class[0]);
        Method methodD4 = t.D(clsX4, "getOriginalJson", new Class[0]);
        Method methodD5 = t.D(clsX5, "getOriginalJson", new Class[0]);
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(sVar)) {
            cls = null;
        } else {
            try {
                cls = sVar.f16112a;
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, sVar);
                cls = null;
            }
        }
        Method methodD6 = t.D(clsX, "querySkuDetailsAsync", cls, clsX6);
        Method methodD7 = t.D(clsX, "queryPurchaseHistoryAsync", String.class, clsX7);
        if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || methodD5 == null || methodD6 == null || methodD7 == null) {
            LogInstrumentation.w(l.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
            return null;
        }
        Class clsX8 = t.x("com.android.billingclient.api.BillingClient$Builder");
        Class clsX9 = t.x("com.android.billingclient.api.PurchasesUpdatedListener");
        if (clsX8 != null && clsX9 != null) {
            Method methodD8 = t.D(clsX, "newBuilder", Context.class);
            Method methodD9 = t.D(clsX8, "enablePendingPurchases", new Class[0]);
            Method methodD10 = t.D(clsX8, "setListener", clsX9);
            cls2 = clsX4;
            Method methodD11 = t.D(clsX8, "build", new Class[0]);
            if (methodD8 != null && methodD9 != null && methodD10 != null && methodD11 != null && (objF2 = t.F(methodD8, clsX, null, context)) != null) {
                clsX = clsX;
                cls3 = clsX5;
                Object objF4 = t.F(methodD10, clsX8, objF2, Proxy.newProxyInstance(clsX9.getClassLoader(), new Class[]{clsX9}, new j(0)));
                objF = (objF4 == null || (objF3 = t.F(methodD9, clsX8, objF4, new Object[0])) == null) ? null : t.F(methodD11, clsX8, objF3, new Object[0]);
            }
            if (objF == null) {
                LogInstrumentation.w(l.b(), "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            lVar = new l(objF, clsX, cls2, cls3, clsX6, clsX7, methodD4, methodD5, methodD6, methodD7, sVar);
            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(l.class)) {
                try {
                    l.f16073m = lVar;
                } catch (Throwable th3) {
                    com.facebook.internal.instrument.crashshield.a.a(th3, l.class);
                }
            }
            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(l.class)) {
                try {
                    return l.f16073m;
                } catch (Throwable th4) {
                    com.facebook.internal.instrument.crashshield.a.a(th4, l.class);
                }
            }
            return null;
        }
        cls2 = clsX4;
        cls3 = clsX5;
        if (objF == null) {
            LogInstrumentation.w(l.b(), "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging");
            return null;
        }
        lVar = new l(objF, clsX, cls2, cls3, clsX6, clsX7, methodD4, methodD5, methodD6, methodD7, sVar);
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(l.class)) {
            l.f16073m = lVar;
        }
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(l.class)) {
            return l.f16073m;
        }
        return null;
    }

    public static s d() {
        Class clsX = t.x("com.android.billingclient.api.SkuDetailsParams");
        Class clsX2 = t.x("com.android.billingclient.api.SkuDetailsParams$Builder");
        if (clsX == null || clsX2 == null) {
            return null;
        }
        Method methodD = t.D(clsX, "newBuilder", new Class[0]);
        Method methodD2 = t.D(clsX2, "setType", String.class);
        Method methodD3 = t.D(clsX2, "setSkusList", List.class);
        Method methodD4 = t.D(clsX2, "build", new Class[0]);
        if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null) {
            return null;
        }
        s sVar = new s(clsX, clsX2, methodD, methodD2, methodD3, methodD4);
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(s.class)) {
            try {
                s.f16111h = sVar;
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, s.class);
            }
        }
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(s.class)) {
            return null;
        }
        try {
            return s.f16111h;
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, s.class);
            return null;
        }
    }

    public static final void e() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(p.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = com.facebook.k.a().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
            SharedPreferences sharedPreferences2 = com.facebook.k.a().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
            sharedPreferences.edit().clear().apply();
            sharedPreferences2.edit().clear().apply();
            com.facebook.k.a().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0).edit().clear().apply();
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, p.class);
        }
    }

    public static final void f(ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, boolean z, String str, InAppPurchaseUtils$BillingClientVersion inAppPurchaseUtils$BillingClientVersion, boolean z2) {
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(p.class)) {
            return;
        }
        try {
            concurrentHashMap.getClass();
            concurrentHashMap2.getClass();
            str.getClass();
            p pVar = f16104a;
            LinkedHashMap linkedHashMapB = pVar.b(str, pVar.a(concurrentHashMap, z), concurrentHashMap2);
            if (set.contains(pVar)) {
                return;
            }
            try {
                for (Map.Entry entry : linkedHashMapB.entrySet()) {
                    com.facebook.appevents.internal.i.d((String) entry.getKey(), (String) entry.getValue(), z, inAppPurchaseUtils$BillingClientVersion, z2);
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, pVar);
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, p.class);
        }
    }

    public static ConcurrentHashMap g() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(l.class)) {
            return null;
        }
        try {
            return l.o;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, l.class);
            return null;
        }
    }

    public static ConcurrentHashMap h() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(l.class)) {
            return null;
        }
        try {
            return l.q;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, l.class);
            return null;
        }
    }

    public static ConcurrentHashMap i() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(l.class)) {
            return null;
        }
        try {
            return l.p;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, l.class);
            return null;
        }
    }

    public static final void j() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(p.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = com.facebook.k.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
            long jMax = Math.max(Math.max(sharedPreferences.getLong("TIME_OF_LAST_LOGGED_PURCHASE", 0L), sharedPreferences.getLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", 0L)), 1736528400000L);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            SharedPreferences sharedPreferences2 = com.facebook.k.a().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
            if (sharedPreferences2.contains("PURCHASE_DETAILS_SET")) {
                Collection stringSet = sharedPreferences2.getStringSet("PURCHASE_DETAILS_SET", new HashSet());
                copyOnWriteArraySet.addAll(stringSet == null ? new HashSet() : stringSet);
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    try {
                        long j2 = Long.parseLong((String) StringsKt__StringsKt.split$default((String) it.next(), new String[]{";"}, false, 2, 2, null).get(1)) * 1000;
                        if (Math.abs(String.valueOf(j2).length() - 13) < Math.log10(1000.0d)) {
                            jMax = Math.max(jMax, j2);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", jMax).apply();
            sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", jMax).apply();
            e();
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, p.class);
        }
    }

    public static final void k() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(p.class)) {
            return;
        }
        try {
            try {
                com.facebook.k.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).edit().putBoolean("APP_HAS_BEEN_LAUNCHED_KEY", true).apply();
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, p.class);
        }
    }

    public static final void l() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(p.class)) {
            return;
        }
        try {
            k();
            try {
                SharedPreferences sharedPreferences = com.facebook.k.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
                long jCurrentTimeMillis = System.currentTimeMillis();
                sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", jCurrentTimeMillis).apply();
                sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", jCurrentTimeMillis).apply();
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, p.class);
        }
    }

    public HashMap a(Map map, boolean z) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            map.getClass();
            SharedPreferences sharedPreferences = com.facebook.k.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
            long j2 = z ? sharedPreferences.getLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", 1736528400000L) : sharedPreferences.getLong("TIME_OF_LAST_LOGGED_PURCHASE", 1736528400000L);
            long jMax = 0;
            for (Map.Entry entry : p0.o(map).entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                try {
                    if (jSONObject.has("purchaseToken") && jSONObject.has("purchaseTime")) {
                        long j3 = jSONObject.getLong("purchaseTime");
                        if (j3 <= j2) {
                            map.remove(str);
                        }
                        jMax = Math.max(jMax, j3);
                    }
                } catch (Exception unused) {
                }
            }
            if (jMax >= j2) {
                if (z) {
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", jMax).apply();
                } else {
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", jMax).apply();
                }
            }
            return new HashMap(map);
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    public LinkedHashMap b(String str, HashMap map, Map map2) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            map.getClass();
            map2.getClass();
            str.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                JSONObject jSONObject2 = (JSONObject) map2.get(str2);
                try {
                    jSONObject.put(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, str);
                    if (jSONObject2 != null) {
                        String string = JSONObjectInstrumentation.toString(jSONObject);
                        string.getClass();
                        String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                        string2.getClass();
                        linkedHashMap.put(string, string2);
                    }
                } catch (Exception unused) {
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }
}
