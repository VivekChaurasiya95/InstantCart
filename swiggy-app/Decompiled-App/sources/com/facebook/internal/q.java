package com.facebook.internal;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.airborne.ota.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f16323a = new q();
    public static final List b = a0.j("supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules", "auto_log_app_events_default", "auto_log_app_events_enabled", androidx.camera.camera2.internal.l.t(new StringBuilder("app_events_config.os_version("), Build.VERSION.RELEASE, ')'));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f16324c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReference f16325d = new AtomicReference(FetchedAppSettingsManager$FetchAppSettingState.NOT_LOADED);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f16326e = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f16327f;

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(b);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        String str = com.facebook.p.f16375j;
        com.facebook.p pVarL = com.moengage.pushbase.a.L(null, Constants.APP_DIR, null);
        pVarL.f16385i = true;
        pVarL.f16380d = bundle;
        JSONObject jSONObject = pVarL.c().f16397d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final o b(String str) {
        return (o) f16324c.get(str);
    }

    public static final HashMap c() {
        JSONObject jSONObject;
        String string = com.facebook.k.a().getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0).getString(String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{com.facebook.k.b()}, 1)), null);
        if (!x.n0(string)) {
            if (string != null) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException unused) {
                    com.facebook.k kVar = com.facebook.k.f16347a;
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    return h(jSONObject);
                }
            } else {
                defpackage.e.f("Required value was null.");
            }
        }
        return null;
    }

    public static final void d() {
        Context contextA = com.facebook.k.a();
        String strB = com.facebook.k.b();
        boolean zN0 = x.n0(strB);
        q qVar = f16323a;
        AtomicReference atomicReference = f16325d;
        if (zN0) {
            atomicReference.set(FetchedAppSettingsManager$FetchAppSettingState.ERROR);
            qVar.j();
            return;
        }
        if (f16324c.containsKey(strB)) {
            atomicReference.set(FetchedAppSettingsManager$FetchAppSettingState.SUCCESS);
            qVar.j();
            return;
        }
        FetchedAppSettingsManager$FetchAppSettingState fetchedAppSettingsManager$FetchAppSettingState = FetchedAppSettingsManager$FetchAppSettingState.NOT_LOADED;
        FetchedAppSettingsManager$FetchAppSettingState fetchedAppSettingsManager$FetchAppSettingState2 = FetchedAppSettingsManager$FetchAppSettingState.LOADING;
        while (!atomicReference.compareAndSet(fetchedAppSettingsManager$FetchAppSettingState, fetchedAppSettingsManager$FetchAppSettingState2)) {
            if (atomicReference.get() != fetchedAppSettingsManager$FetchAppSettingState) {
                FetchedAppSettingsManager$FetchAppSettingState fetchedAppSettingsManager$FetchAppSettingState3 = FetchedAppSettingsManager$FetchAppSettingState.ERROR;
                FetchedAppSettingsManager$FetchAppSettingState fetchedAppSettingsManager$FetchAppSettingState4 = FetchedAppSettingsManager$FetchAppSettingState.LOADING;
                while (!atomicReference.compareAndSet(fetchedAppSettingsManager$FetchAppSettingState3, fetchedAppSettingsManager$FetchAppSettingState4)) {
                    if (atomicReference.get() != fetchedAppSettingsManager$FetchAppSettingState3) {
                        qVar.j();
                        return;
                    }
                }
                break;
            }
        }
        com.facebook.k.c().execute(new m(contextA, String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strB}, 1)), strB));
    }

    public static o e(String str, JSONObject jSONObject) {
        e eVar;
        String strOptString;
        Long lValueOf;
        JSONArray jSONArrayOptJSONArray;
        Map map;
        str.getClass();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("android_sdk_error_categories");
        if (jSONArrayOptJSONArray2 == null) {
            eVar = null;
        } else {
            int length = jSONArrayOptJSONArray2.length();
            HashMap mapN = null;
            HashMap mapN2 = null;
            HashMap mapN3 = null;
            String strOptString2 = null;
            String strOptString3 = null;
            String strOptString4 = null;
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("name")) != null) {
                    if (strOptString.equalsIgnoreCase("other")) {
                        strOptString2 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapN = com.moengage.firebase.a.n(jSONObjectOptJSONObject);
                    } else if (strOptString.equalsIgnoreCase("transient")) {
                        strOptString3 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapN2 = com.moengage.firebase.a.n(jSONObjectOptJSONObject);
                    } else if (strOptString.equalsIgnoreCase("login_recoverable")) {
                        strOptString4 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapN3 = com.moengage.firebase.a.n(jSONObjectOptJSONObject);
                    }
                }
            }
            eVar = new e(mapN, mapN2, mapN3, strOptString2, strOptString3, strOptString4);
        }
        if (eVar == null) {
            eVar = e.f16273d.c();
        }
        e eVar2 = eVar;
        int iOptInt = jSONObject.optInt("app_events_feature_bitmask", 0);
        boolean z = (iOptInt & 8) != 0;
        boolean z2 = (iOptInt & 16) != 0;
        boolean z3 = (iOptInt & 32) != 0;
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("auto_event_mapping_android");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("app_events_config");
        boolean zOptBoolean = jSONObject.optBoolean("supports_implicit_sdk_logging", false);
        String strOptString5 = jSONObject.optString("gdpv4_nux_content", "");
        strOptString5.getClass();
        jSONObject.optBoolean("gdpv4_nux_enabled", false);
        int iOptInt2 = jSONObject.optInt("app_events_session_timeout", 60);
        v vVar = SmartLoginOption.Companion;
        long jOptLong = jSONObject.optLong("seamless_login");
        vVar.getClass();
        EnumSet enumSetA = v.a(jOptLong);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("android_dialog_configs");
        HashMap map2 = new HashMap();
        if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("data")) != null) {
            int length2 = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length2; i3++) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i3);
                jSONObjectOptJSONObject4.getClass();
                com.google.net.cronet.okhttptransport.b bVarA = androidx.camera.core.c.A(jSONObjectOptJSONObject4);
                if (bVarA != null) {
                    String strY = bVarA.y();
                    Map map3 = (Map) map2.get(strY);
                    if (map3 == null) {
                        map = new HashMap();
                        map2.put(strY, map);
                    } else {
                        map = map3;
                    }
                    map.put(bVarA.z(), bVarA);
                }
            }
        }
        String strOptString6 = jSONObject.optString("smart_login_bookmark_icon_url");
        strOptString6.getClass();
        String strOptString7 = jSONObject.optString("smart_login_menu_icon_url");
        strOptString7.getClass();
        String strOptString8 = jSONObject.optString("sdk_update_message");
        strOptString8.getClass();
        String strOptString9 = jSONObject.optString("aam_rules");
        String strOptString10 = jSONObject.optString("suggested_events_setting");
        String strOptString11 = jSONObject.optString("restrictive_data_filter_params");
        JSONArray jSONArrayI = i("standard_params", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray jSONArrayI2 = i("maca_rules", jSONObject.optJSONObject("protected_mode_rules"));
        h(jSONObject);
        JSONArray jSONArrayI3 = i("blocklist_events", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray jSONArrayI4 = i("redacted_events", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray jSONArrayI5 = i("sensitive_params", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray jSONArrayI6 = i("standard_params_schema", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray jSONArrayI7 = i("standard_params_blocked", jSONObject.optJSONObject("protected_mode_rules"));
        ArrayList arrayListF = f("fb_currency", jSONObjectOptJSONObject2);
        ArrayList arrayListF2 = f("_valueToSum", jSONObjectOptJSONObject2);
        ArrayList arrayListG = g(false, jSONObjectOptJSONObject2);
        ArrayList arrayListG2 = g(true, jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("app_events_config");
        if (jSONObjectOptJSONObject5 != null) {
            try {
                lValueOf = Long.valueOf(jSONObjectOptJSONObject5.optLong("iap_manual_and_auto_log_dedup_window_millis"));
            } catch (Exception unused) {
                lValueOf = null;
            }
        } else {
            lValueOf = null;
        }
        o oVar = new o(zOptBoolean, strOptString5, iOptInt2, enumSetA, map2, z, eVar2, strOptString6, strOptString7, z2, z3, jSONArrayOptJSONArray3, strOptString8, strOptString9, strOptString10, strOptString11, jSONArrayI, jSONArrayI2, jSONArrayI3, jSONArrayI4, jSONArrayI5, jSONArrayI6, jSONArrayI7, arrayListF, arrayListF2, arrayListG, arrayListG2, lValueOf);
        f16324c.put(str, oVar);
        return oVar;
    }

    public static ArrayList f(String str, JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("iap_manual_and_auto_log_dedup_keys");
            } catch (Exception unused) {
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                if (Intrinsics.e(jSONObject2.getString(PayU3DS2Constants.KEY), "prod_keys")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                    int length2 = jSONArray2.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i3);
                        if (Intrinsics.e(jSONObject3.getString(PayU3DS2Constants.KEY), str)) {
                            JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                            ArrayList arrayList = new ArrayList();
                            int length3 = jSONArray3.length();
                            for (int i4 = 0; i4 < length3; i4++) {
                                arrayList.add(jSONArray3.getJSONObject(i4).getString("value"));
                            }
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.addAll(arrayList);
                            return arrayList2;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static ArrayList g(boolean z, JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("iap_manual_and_auto_log_dedup_keys");
            } catch (Exception unused) {
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            String string = jSONObject2.getString(PayU3DS2Constants.KEY);
            if ((!Intrinsics.e(string, "prod_keys") || !z) && (!Intrinsics.e(string, "test_keys") || z)) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                int length2 = jSONArray2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i3);
                    String string2 = jSONObject3.getString(PayU3DS2Constants.KEY);
                    if (!Intrinsics.e(string2, "_valueToSum") && !Intrinsics.e(string2, "fb_currency")) {
                        JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                        ArrayList arrayList2 = new ArrayList();
                        int length3 = jSONArray3.length();
                        for (int i4 = 0; i4 < length3; i4++) {
                            try {
                                arrayList2.add(jSONArray3.getJSONObject(i4).getString("value"));
                            } catch (Exception unused2) {
                                return null;
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(new Pair(string2, arrayList2));
                    }
                }
            }
        }
        return arrayList;
    }

    public static HashMap h(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (!jSONObject.isNull("auto_log_app_events_default")) {
            try {
                map.put("auto_log_app_events_default", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_default")));
            } catch (JSONException unused) {
                com.facebook.k kVar = com.facebook.k.f16347a;
            }
        }
        if (!jSONObject.isNull("auto_log_app_events_enabled")) {
            try {
                map.put("auto_log_app_events_enabled", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_enabled")));
            } catch (JSONException unused2) {
                com.facebook.k kVar2 = com.facebook.k.f16347a;
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public static JSONArray i(String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    public static final o k(String str, boolean z) {
        str.getClass();
        if (!z) {
            ConcurrentHashMap concurrentHashMap = f16324c;
            if (concurrentHashMap.containsKey(str)) {
                return (o) concurrentHashMap.get(str);
            }
        }
        o oVarE = e(str, a());
        if (str.equals(com.facebook.k.b())) {
            f16325d.set(FetchedAppSettingsManager$FetchAppSettingState.SUCCESS);
            f16323a.j();
        }
        return oVarE;
    }

    public final synchronized void j() {
        FetchedAppSettingsManager$FetchAppSettingState fetchedAppSettingsManager$FetchAppSettingState = (FetchedAppSettingsManager$FetchAppSettingState) f16325d.get();
        if (FetchedAppSettingsManager$FetchAppSettingState.NOT_LOADED != fetchedAppSettingsManager$FetchAppSettingState && FetchedAppSettingsManager$FetchAppSettingState.LOADING != fetchedAppSettingsManager$FetchAppSettingState) {
            o oVar = (o) f16324c.get(com.facebook.k.b());
            Handler handler = new Handler(Looper.getMainLooper());
            if (FetchedAppSettingsManager$FetchAppSettingState.ERROR == fetchedAppSettingsManager$FetchAppSettingState) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = f16326e;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    } else {
                        handler.post(new p((com.facebook.appevents.i) concurrentLinkedQueue.poll()));
                    }
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = f16326e;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    } else {
                        handler.post(new p((com.facebook.appevents.i) concurrentLinkedQueue2.poll(), oVar));
                    }
                }
            }
        }
    }
}
