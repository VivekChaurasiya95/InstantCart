package com.facebook.appevents.suggestedevents;

import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import com.facebook.appevents.g;
import com.facebook.k;
import com.facebook.p;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16217a = new a();
    public static Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Map f16218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Map f16219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static JSONObject f16220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f16221f;

    public static final boolean a(String str, String str2) {
        HashSet hashSet = f.f16232e;
        b bVar = b.f16222a;
        String str3 = null;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(b.class)) {
            try {
                LinkedHashMap linkedHashMap = b.b;
                if (linkedHashMap.containsKey(str)) {
                    str3 = (String) linkedHashMap.get(str);
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, b.class);
            }
        }
        if (str3 == null) {
            return false;
        }
        if (!str3.equals("other")) {
            try {
                k.c().execute(new androidx.work.impl.utils.c(9, str3, str2));
            } catch (Exception unused) {
            }
        }
        return true;
    }

    public static void b(View view, View view2, String str) {
        HashSet hashSet;
        Field declaredField;
        Field declaredField2;
        Object obj;
        view.getClass();
        str.getClass();
        int iHashCode = view.hashCode();
        HashSet hashSet2 = f.f16232e;
        HashSet hashSet3 = null;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(f.class)) {
            hashSet = null;
        } else {
            try {
                hashSet = f.f16232e;
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, f.class);
                hashSet = null;
            }
        }
        if (hashSet.contains(Integer.valueOf(iHashCode))) {
            return;
        }
        f fVar = new f(view, view2, str);
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.codeless.internal.e.class)) {
            try {
                try {
                    declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    try {
                        declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                    } catch (ClassNotFoundException | NoSuchFieldException unused) {
                        declaredField2 = null;
                    }
                } catch (ClassNotFoundException | NoSuchFieldException unused2) {
                    declaredField = null;
                }
                if (declaredField == null || declaredField2 == null) {
                    view.setOnClickListener(fVar);
                } else {
                    declaredField.setAccessible(true);
                    declaredField2.setAccessible(true);
                    try {
                        declaredField.setAccessible(true);
                        obj = declaredField.get(view);
                    } catch (IllegalAccessException unused3) {
                        obj = null;
                    }
                    if (obj == null) {
                        view.setOnClickListener(fVar);
                    } else {
                        declaredField2.set(obj, fVar);
                    }
                }
            } catch (Exception unused4) {
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.codeless.internal.e.class);
            }
        }
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(f.class)) {
            try {
                hashSet3 = f.f16232e;
            } catch (Throwable th3) {
                com.facebook.internal.instrument.crashshield.a.a(th3, f.class);
            }
        }
        hashSet3.add(Integer.valueOf(iHashCode));
    }

    public static final float[] c(String str, JSONObject jSONObject) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(a.class)) {
            try {
                str.getClass();
                if (f16221f) {
                    float[] fArr = new float[30];
                    for (int i2 = 0; i2 < 30; i2++) {
                        fArr[i2] = 0.0f;
                    }
                    try {
                        String lowerCase = str.toLowerCase();
                        lowerCase.getClass();
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("view");
                        JSONObject jSONObject2 = new JSONObject(jSONObjectOptJSONObject == null ? jSONObjectOptJSONObject.toString() : JSONObjectInstrumentation.toString(jSONObjectOptJSONObject));
                        String strOptString = jSONObject.optString("screenname");
                        JSONArray jSONArray = new JSONArray();
                        a aVar = f16217a;
                        aVar.l(jSONArray, jSONObject2);
                        aVar.o(fArr, aVar.j(jSONObject2));
                        JSONObject jSONObjectD = aVar.d(jSONObject2);
                        if (jSONObjectD != null) {
                            strOptString.getClass();
                            String string = JSONObjectInstrumentation.toString(jSONObject2);
                            string.getClass();
                            aVar.o(fArr, aVar.i(jSONObjectD, jSONArray, strOptString, string, lowerCase));
                            return fArr;
                        }
                    } catch (JSONException unused) {
                    }
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, a.class);
                return null;
            }
        }
        return null;
    }

    public static final String e(String str, String str2, String str3) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(a.class)) {
            return null;
        }
        try {
            str.getClass();
            str2.getClass();
            str3.getClass();
            String lowerCase = (str3 + " | " + str2 + ", " + str).toLowerCase();
            lowerCase.getClass();
            return lowerCase;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, a.class);
            return null;
        }
    }

    public static final void f(File file) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(a.class)) {
            return;
        }
        try {
            try {
                f16220e = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                f16220e = new JSONObject(new String(bArr, Charsets.UTF_8));
                b = p0.g(new Pair("ENGLISH", "1"), new Pair("GERMAN", APIConstants.AUTH_OUTSIDE_PAYU), new Pair("SPANISH", LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), new Pair("JAPANESE", APIConstants.TXN_S2S_FLOW_VALUE));
                f16218c = p0.g(new Pair("VIEW_CONTENT", "0"), new Pair("SEARCH", "1"), new Pair("ADD_TO_CART", APIConstants.AUTH_OUTSIDE_PAYU), new Pair("ADD_TO_WISHLIST", LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), new Pair("INITIATE_CHECKOUT", APIConstants.TXN_S2S_FLOW_VALUE), new Pair("ADD_PAYMENT_INFO", "5"), new Pair("PURCHASE", CLConstants.CREDTYPE_DEBIT_DLENGTH), new Pair("LEAD", "7"), new Pair("COMPLETE_REGISTRATION", "8"));
                f16219d = p0.g(new Pair("BUTTON_TEXT", "1"), new Pair("PAGE_TITLE", APIConstants.AUTH_OUTSIDE_PAYU), new Pair("RESOLVED_DOCUMENT_LINK", LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), new Pair("BUTTON_ID", APIConstants.TXN_S2S_FLOW_VALUE));
                f16221f = true;
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, a.class);
            }
        } catch (Exception unused) {
        }
    }

    public static final boolean g() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(a.class)) {
            return false;
        }
        try {
            return f16221f;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, a.class);
            return false;
        }
    }

    public static void k(String str, String str2, float[] fArr) {
        boolean zContains;
        boolean zContains2;
        d dVar = d.f16226a;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(d.class)) {
            zContains = false;
        } else {
            try {
                str.getClass();
                zContains = d.f16227c.contains(str);
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, d.class);
                zContains = false;
            }
        }
        if (zContains) {
            g gVar = new g(k.a(), (String) null);
            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(gVar)) {
                return;
            }
            try {
                Bundle bundle = new Bundle();
                bundle.putString("_is_suggested_event", "1");
                bundle.putString("_button_text", str2);
                gVar.d(str, bundle);
                return;
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, gVar);
                return;
            }
        }
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(d.class)) {
            zContains2 = false;
        } else {
            try {
                str.getClass();
                zContains2 = d.f16228d.contains(str);
            } catch (Throwable th3) {
                com.facebook.internal.instrument.crashshield.a.a(th3, d.class);
                zContains2 = false;
            }
        }
        if (zContains2) {
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putString("event_name", str);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb = new StringBuilder();
                for (float f2 : fArr) {
                    sb.append(f2);
                    sb.append(",");
                }
                jSONObject.put("dense", sb.toString());
                jSONObject.put("button_text", str2);
                bundle2.putString("metadata", JSONObjectInstrumentation.toString(jSONObject));
                String str3 = p.f16375j;
                p pVarM = com.moengage.pushbase.a.M(null, String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{k.b()}, 1)), null, null);
                pVarM.f16380d = bundle2;
                pVarM.c();
            } catch (JSONException unused) {
            }
        }
    }

    public JSONObject d(JSONObject jSONObject) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return jSONObject;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                jSONObject2.getClass();
                JSONObject jSONObjectD = d(jSONObject2);
                if (jSONObjectD != null) {
                    return jSONObjectD;
                }
            }
        } catch (JSONException unused) {
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
        return null;
    }

    public boolean h(String[] strArr, String[] strArr2) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                for (String str : strArr) {
                    for (String str2 : strArr2) {
                        if (StringsKt.K(str2, str, false)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:58:0x0104  */
    /* JADX WARN: Code duplicated, block: B:59:0x0106  */
    /* JADX WARN: Code duplicated, block: B:62:0x0113  */
    /* JADX WARN: Code duplicated, block: B:63:0x0115  */
    /* JADX WARN: Code duplicated, block: B:66:0x0120  */
    /* JADX WARN: Code duplicated, block: B:67:0x0122  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    /* JADX WARN: Code duplicated, block: B:71:0x012f  */
    /* JADX WARN: Code duplicated, block: B:74:0x013c  */
    /* JADX WARN: Code duplicated, block: B:75:0x013e  */
    /* JADX WARN: Code duplicated, block: B:78:0x014b  */
    /* JADX WARN: Code duplicated, block: B:79:0x014d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0158  */
    /* JADX WARN: Code duplicated, block: B:83:0x015a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0165  */
    public float[] i(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float[] fArr;
        float f2;
        String str4;
        String string;
        String string2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float[] fArr2 = null;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            float[] fArr3 = new float[30];
            int i2 = 0;
            while (true) {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (i2 >= 30) {
                    break;
                }
                fArr3[i2] = 0.0f;
                i2++;
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return fArr;
            }
            int length = jSONArray.length();
            boolean z = true;
            fArr3[3] = length > 1 ? length - 1.0f : 0.0f;
            try {
                int length2 = jSONArray.length();
                int i3 = 0;
                while (i3 < length2) {
                    fArr = fArr2;
                    try {
                        try {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                            jSONObject2.getClass();
                            boolean z2 = z;
                            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                                try {
                                    if (((jSONObject2.optInt("classtypebitmask") & 1) << 5) > 0) {
                                        fArr3[9] = fArr3[9] + 1.0f;
                                    }
                                } catch (Throwable th) {
                                    com.facebook.internal.instrument.crashshield.a.a(th, this);
                                }
                            }
                            i3++;
                            fArr2 = fArr;
                            z = z2;
                        } catch (JSONException unused) {
                            fArr3[13] = -1.0f;
                            fArr3[14] = -1.0f;
                            str4 = str + '|' + str3;
                            StringBuilder sb = new StringBuilder();
                            StringBuilder sb2 = new StringBuilder();
                            p(jSONObject, sb2, sb);
                            string = sb.toString();
                            string2 = sb2.toString();
                            if (n("COMPLETE_REGISTRATION", "BUTTON_TEXT", string2)) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            fArr3[15] = f3;
                            if (n("COMPLETE_REGISTRATION", "PAGE_TITLE", str4)) {
                                f4 = 1.0f;
                            } else {
                                f4 = 0.0f;
                            }
                            fArr3[16] = f4;
                            if (n("COMPLETE_REGISTRATION", "BUTTON_ID", string)) {
                                f5 = 1.0f;
                            } else {
                                f5 = 0.0f;
                            }
                            fArr3[17] = f5;
                            if (StringsKt.K(str2, "password", false)) {
                                f6 = 1.0f;
                            } else {
                                f6 = 0.0f;
                            }
                            fArr3[18] = f6;
                            if (m("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2)) {
                                f7 = 1.0f;
                            } else {
                                f7 = 0.0f;
                            }
                            fArr3[19] = f7;
                            if (m("(?i)(sign in)|login|signIn", str2)) {
                                f8 = 1.0f;
                            } else {
                                f8 = 0.0f;
                            }
                            fArr3[20] = f8;
                            if (m("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2)) {
                                f9 = 1.0f;
                            } else {
                                f9 = 0.0f;
                            }
                            fArr3[21] = f9;
                            if (n("PURCHASE", "BUTTON_TEXT", string2)) {
                                f10 = 1.0f;
                            } else {
                                f10 = 0.0f;
                            }
                            fArr3[22] = f10;
                            if (n("PURCHASE", "PAGE_TITLE", str4)) {
                                f11 = 1.0f;
                            } else {
                                f11 = 0.0f;
                            }
                            fArr3[24] = f11;
                            if (m("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2)) {
                                f12 = 1.0f;
                            } else {
                                f12 = 0.0f;
                            }
                            fArr3[25] = f12;
                            if (m("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4)) {
                                f13 = 1.0f;
                            } else {
                                f13 = 0.0f;
                            }
                            fArr3[27] = f13;
                            if (n("LEAD", "BUTTON_TEXT", string2)) {
                                f14 = 1.0f;
                            } else {
                                f14 = 0.0f;
                            }
                            fArr3[28] = f14;
                            if (n("LEAD", "PAGE_TITLE", str4)) {
                                f2 = 1.0f;
                            }
                            fArr3[29] = f2;
                            return fArr3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (JSONException unused2) {
            }
            fArr = fArr2;
            fArr3[13] = -1.0f;
            fArr3[14] = -1.0f;
            str4 = str + '|' + str3;
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder();
            p(jSONObject, sb4, sb3);
            string = sb3.toString();
            string2 = sb4.toString();
            if (n("COMPLETE_REGISTRATION", "BUTTON_TEXT", string2)) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            fArr3[15] = f3;
            if (n("COMPLETE_REGISTRATION", "PAGE_TITLE", str4)) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            fArr3[16] = f4;
            if (n("COMPLETE_REGISTRATION", "BUTTON_ID", string)) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            fArr3[17] = f5;
            if (StringsKt.K(str2, "password", false)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            fArr3[18] = f6;
            if (m("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            fArr3[19] = f7;
            if (m("(?i)(sign in)|login|signIn", str2)) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            fArr3[20] = f8;
            if (m("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2)) {
                f9 = 1.0f;
            } else {
                f9 = 0.0f;
            }
            fArr3[21] = f9;
            if (n("PURCHASE", "BUTTON_TEXT", string2)) {
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            fArr3[22] = f10;
            if (n("PURCHASE", "PAGE_TITLE", str4)) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            fArr3[24] = f11;
            if (m("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2)) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            fArr3[25] = f12;
            if (m("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4)) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            fArr3[27] = f13;
            if (n("LEAD", "BUTTON_TEXT", string2)) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            fArr3[28] = f14;
            if (n("LEAD", "PAGE_TITLE", str4)) {
                f2 = 1.0f;
            }
            fArr3[29] = f2;
            return fArr3;
        } catch (Throwable th3) {
            th = th3;
            fArr = null;
        }
    }

    public float[] j(JSONObject jSONObject) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i2 = 0; i2 < 30; i2++) {
                fArr[i2] = 0.0f;
            }
            String strOptString = jSONObject.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            strOptString.getClass();
            String lowerCase = strOptString.toLowerCase();
            lowerCase.getClass();
            String strOptString2 = jSONObject.optString("hint");
            strOptString2.getClass();
            String lowerCase2 = strOptString2.toLowerCase();
            lowerCase2.getClass();
            String strOptString3 = jSONObject.optString("classname");
            strOptString3.getClass();
            String lowerCase3 = strOptString3.toLowerCase();
            lowerCase3.getClass();
            int iOptInt = jSONObject.optInt("inputtype", -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (h(new String[]{"$", "amount", "price", "total"}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (h(new String[]{"password", "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (h(new String[]{"tel", EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (h(new String[]{"search"}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (iOptInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (iOptInt == 2 || iOptInt == 3) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (iOptInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (StringsKt.K(lowerCase3, "checkbox", false)) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (h(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (StringsKt.K(lowerCase3, "radio", false) && StringsKt.K(lowerCase3, "button", false)) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                    jSONObject2.getClass();
                    o(fArr, j(jSONObject2));
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    public boolean l(JSONArray jSONArray, JSONObject jSONObject) {
        boolean z;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                if (jSONObject.optBoolean("is_interacted")) {
                    return true;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    if (jSONArrayOptJSONArray.getJSONObject(i2).optBoolean("is_interacted")) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                boolean z2 = z;
                JSONArray jSONArray2 = new JSONArray();
                if (z) {
                    int length2 = jSONArrayOptJSONArray.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        jSONArray.put(jSONArrayOptJSONArray.getJSONObject(i3));
                    }
                    return z2;
                }
                int length3 = jSONArrayOptJSONArray.length();
                for (int i4 = 0; i4 < length3; i4++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i4);
                    jSONObject2.getClass();
                    if (l(jSONArray, jSONObject2)) {
                        jSONArray2.put(jSONObject2);
                        z2 = true;
                    }
                }
                jSONObject.put("childviews", jSONArray2);
                return z2;
            } catch (JSONException unused) {
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
            }
        }
        return false;
    }

    public boolean m(String str, String str2) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return false;
        }
    }

    public boolean n(String str, String str2, String str3) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                JSONObject jSONObject = f16220e;
                String strOptString = null;
                if (jSONObject == null) {
                    Intrinsics.l("rules");
                    throw null;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rulesForLanguage");
                if (jSONObjectOptJSONObject3 != null) {
                    Map map = b;
                    if (map == null) {
                        Intrinsics.l("languageInfo");
                        throw null;
                    }
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject((String) map.get("ENGLISH"));
                    if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("rulesForEvent")) != null) {
                        Map map2 = f16218c;
                        if (map2 == null) {
                            Intrinsics.l("eventInfo");
                            throw null;
                        }
                        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject((String) map2.get(str));
                        if (jSONObjectOptJSONObject5 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject5.optJSONObject("positiveRules")) != null) {
                            Map map3 = f16219d;
                            if (map3 == null) {
                                Intrinsics.l("textTypeInfo");
                                throw null;
                            }
                            strOptString = jSONObjectOptJSONObject2.optString((String) map3.get(str2));
                        }
                    }
                }
                if (strOptString != null) {
                    return m(strOptString, str3);
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return false;
            }
        }
        return false;
    }

    public void o(float[] fArr, float[] fArr2) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            int length = fArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                fArr[i2] = fArr[i2] + fArr2[i2];
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public void p(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            String strOptString = jSONObject.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "");
            strOptString.getClass();
            String lowerCase = strOptString.toLowerCase();
            lowerCase.getClass();
            String strOptString2 = jSONObject.optString("hint", "");
            strOptString2.getClass();
            String lowerCase2 = strOptString2.toLowerCase();
            lowerCase2.getClass();
            if (lowerCase.length() > 0) {
                sb.append(lowerCase);
                sb.append(" ");
            }
            if (lowerCase2.length() > 0) {
                sb2.append(lowerCase2);
                sb2.append(" ");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    jSONObject2.getClass();
                    p(jSONObject2, sb, sb2);
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
