package com.facebook.appevents.iap;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f16056a = new AtomicBoolean(false);
    public static Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f16057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static b f16058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static c f16059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Intent f16060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Object f16061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static InAppPurchaseUtils$BillingClientVersion f16062h;

    public static final void a(Context context, ArrayList arrayList, boolean z) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList<String> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                String string = new JSONObject(str).getString("productId");
                string.getClass();
                str.getClass();
                map.put(string, str);
                arrayList2.add(string);
            } catch (JSONException e2) {
                LogInstrumentation.e("com.facebook.appevents.iap.d", "Error parsing in-app purchase data.", e2);
            }
        }
        Object obj = f16061g;
        o oVar = o.f16099a;
        LinkedHashMap linkedHashMap = null;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(o.class)) {
            try {
                LinkedHashMap linkedHashMapK = oVar.k(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : arrayList2) {
                    if (!linkedHashMapK.containsKey(str2)) {
                        arrayList3.add(str2);
                    }
                }
                linkedHashMapK.putAll(oVar.g(context, arrayList3, obj, z));
                linkedHashMap = linkedHashMapK;
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, o.class);
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            String str5 = (String) map.get(str3);
            if (str5 != null) {
                com.facebook.appevents.internal.i.d(str5, str4, z, f16062h, false);
            }
        }
    }

    public static final void b(InAppPurchaseUtils$BillingClientVersion inAppPurchaseUtils$BillingClientVersion) {
        inAppPurchaseUtils$BillingClientVersion.getClass();
        if (b == null) {
            Boolean boolValueOf = Boolean.valueOf(t.x("com.android.vending.billing.IInAppBillingService$Stub") != null);
            b = boolValueOf;
            if (!boolValueOf.equals(Boolean.FALSE)) {
                f16057c = Boolean.valueOf(t.x("com.android.billingclient.api.ProxyBillingActivity") != null);
                o oVar = o.f16099a;
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(o.class)) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        SharedPreferences sharedPreferences = o.f16102e;
                        long j2 = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
                        if (j2 == 0) {
                            sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                        } else if (jCurrentTimeMillis - j2 > 604800) {
                            sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                        }
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, o.class);
                    }
                }
                Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
                intent.getClass();
                f16060f = intent;
                f16058d = new b();
                f16059e = new c();
            }
        }
        if (!Intrinsics.e(b, Boolean.FALSE) && com.facebook.appevents.internal.i.c()) {
            f16062h = inAppPurchaseUtils$BillingClientVersion;
            if (f16056a.compareAndSet(false, true)) {
                Context contextA = com.facebook.k.a();
                if (contextA instanceof Application) {
                    Application application = (Application) contextA;
                    c cVar = f16059e;
                    if (cVar == null) {
                        Intrinsics.l("callbacks");
                        throw null;
                    }
                    application.registerActivityLifecycleCallbacks(cVar);
                    Intent intent2 = f16060f;
                    if (intent2 == null) {
                        Intrinsics.l("intent");
                        throw null;
                    }
                    b bVar = f16058d;
                    if (bVar != null) {
                        contextA.bindService(intent2, bVar, 1);
                    } else {
                        Intrinsics.l("serviceConnection");
                        throw null;
                    }
                }
            }
        }
    }
}
