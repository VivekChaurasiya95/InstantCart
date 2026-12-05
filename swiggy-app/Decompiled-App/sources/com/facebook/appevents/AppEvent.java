package com.facebook.appevents;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.internal.r;
import com.facebook.internal.x;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0005\u0006J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/facebook/appevents/AppEvent;", "Ljava/io/Serializable;", "", "writeReplace", "()Ljava/lang/Object;", "com/facebook/internal/x", "SerializationProxyV2", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class AppEvent implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashSet f15929f = new HashSet();
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f15930a;
    public final JSONObject b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15933e;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/facebook/appevents/AppEvent$SerializationProxyV2;", "Ljava/io/Serializable;", "", "readResolve", "()Ljava/lang/Object;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SerializationProxyV2 implements Serializable {
        private static final long serialVersionUID = 20160803001L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15934a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f15935c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f15936d;

        public SerializationProxyV2(String str, String str2, boolean z, boolean z2) {
            str.getClass();
            str2.getClass();
            this.f15934a = str;
            this.b = str2;
            this.f15935c = z;
            this.f15936d = z2;
        }

        private final Object readResolve() throws ObjectStreamException, JSONException {
            return new AppEvent(this.f15934a, this.b, this.f15935c, this.f15936d);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b4 A[PHI: r10
  0x00b4: PHI (r10v21 java.lang.String) = (r10v1 java.lang.String), (r10v1 java.lang.String), (r10v20 java.lang.String) binds: [B:37:0x00b2, B:57:0x00f5, B:54:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    public AppEvent(String str, String str2, Double d2, Bundle bundle, boolean z, boolean z2, UUID uuid, l lVar) throws JSONException {
        JSONObject jSONObject;
        String str3;
        str.getClass();
        str2.getClass();
        this.f15931c = z;
        this.f15932d = z2;
        this.f15933e = str2;
        String str4 = null;
        if (lVar != null) {
            try {
                LinkedHashMap linkedHashMap = lVar.f16170a;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(linkedHashMap.size()));
                for (Object obj : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(((OperationalDataEnum) ((Map.Entry) obj).getKey()).getValue(), ((Map.Entry) obj).getValue());
                }
                jSONObject = new JSONObject(p0.o(linkedHashMap2));
            } catch (Exception unused) {
                jSONObject = null;
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        this.b = jSONObject;
        x.L0(str2);
        JSONObject jSONObject2 = new JSONObject();
        com.facebook.appevents.restrictivedatafilter.b bVar = com.facebook.appevents.restrictivedatafilter.b.f16214a;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(com.facebook.appevents.restrictivedatafilter.b.class)) {
            str3 = null;
        } else {
            try {
                if (com.facebook.appevents.restrictivedatafilter.b.b) {
                    com.facebook.appevents.restrictivedatafilter.b bVar2 = com.facebook.appevents.restrictivedatafilter.b.f16214a;
                    boolean zContains = false;
                    if (!set.contains(bVar2)) {
                        try {
                            zContains = com.facebook.appevents.restrictivedatafilter.b.f16216d.contains(str2);
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, bVar2);
                        }
                    }
                    if (zContains) {
                        str3 = "_removed_";
                    } else {
                        str3 = str2;
                    }
                } else {
                    str3 = str2;
                }
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.restrictivedatafilter.b.class);
                str3 = null;
            }
        }
        if (Intrinsics.e(str3, str2)) {
            com.facebook.appevents.integrity.f fVar = com.facebook.appevents.integrity.f.f16130a;
            Set set2 = com.facebook.internal.instrument.crashshield.a.f16296a;
            if (set2.contains(com.facebook.appevents.integrity.f.class)) {
                str2 = str4;
            } else {
                try {
                    if (com.facebook.appevents.integrity.f.b) {
                        com.facebook.appevents.integrity.f fVar2 = com.facebook.appevents.integrity.f.f16130a;
                        if (!set2.contains(fVar2)) {
                            try {
                                for (String str5 : com.facebook.appevents.integrity.f.f16131c.keySet()) {
                                    HashSet hashSet = (HashSet) com.facebook.appevents.integrity.f.f16131c.get(str5);
                                    if (hashSet != null && hashSet.contains(str2)) {
                                        str4 = str5;
                                        break;
                                    }
                                }
                            } catch (Throwable th3) {
                                com.facebook.internal.instrument.crashshield.a.a(th3, fVar2);
                            }
                        }
                        if (str4 != null) {
                            str2 = str4;
                        }
                    }
                } catch (Throwable th4) {
                    com.facebook.internal.instrument.crashshield.a.a(th4, com.facebook.appevents.integrity.f.class);
                }
            }
            str3 = str2;
        }
        jSONObject2.put("_eventName", str3);
        jSONObject2.put("_logTime", System.currentTimeMillis() / 1000);
        jSONObject2.put("_ui", str);
        if (uuid != null) {
            jSONObject2.put("_session_id", uuid);
        }
        if (bundle != null) {
            String str6 = this.f15933e;
            HashMap map = new HashMap();
            for (String str7 : bundle.keySet()) {
                str7.getClass();
                x.L0(str7);
                Object obj2 = bundle.get(str7);
                if (!(obj2 instanceof String) && !(obj2 instanceof Number)) {
                    throw new FacebookException(String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj2, str7}, 2)));
                }
                map.put(str7, obj2.toString());
            }
            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.integrity.c.class)) {
                try {
                    if (com.facebook.appevents.integrity.c.b && !map.isEmpty()) {
                        try {
                            List<String> listE0 = CollectionsKt.E0(map.keySet());
                            JSONObject jSONObject3 = new JSONObject();
                            for (String str8 : listE0) {
                                Object obj3 = map.get(str8);
                                if (obj3 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                String str9 = (String) obj3;
                                com.facebook.appevents.integrity.c cVar = com.facebook.appevents.integrity.c.f16122a;
                                if (cVar.a(str8) || cVar.a(str9)) {
                                    map.remove(str8);
                                    if (!com.facebook.appevents.integrity.c.f16123c) {
                                        str9 = "";
                                    }
                                    jSONObject3.put(str8, str9);
                                }
                            }
                            if (jSONObject3.length() != 0) {
                                String string = JSONObjectInstrumentation.toString(jSONObject3);
                                string.getClass();
                                map.put("_onDeviceParams", string);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                } catch (Throwable th5) {
                    com.facebook.internal.instrument.crashshield.a.a(th5, com.facebook.appevents.integrity.c.class);
                }
            }
            Map mapK = u.k(map);
            com.facebook.appevents.restrictivedatafilter.b bVar3 = com.facebook.appevents.restrictivedatafilter.b.f16214a;
            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.restrictivedatafilter.b.class)) {
                try {
                    mapK.getClass();
                    str6.getClass();
                    if (com.facebook.appevents.restrictivedatafilter.b.b) {
                        HashMap map2 = new HashMap();
                        for (String str10 : new ArrayList(mapK.keySet())) {
                            String strA = com.facebook.appevents.restrictivedatafilter.b.f16214a.a(str6, str10);
                            if (strA != null) {
                                map2.put(str10, strA);
                                mapK.remove(str10);
                            }
                        }
                        if (!map2.isEmpty()) {
                            try {
                                JSONObject jSONObject4 = new JSONObject();
                                for (Map.Entry entry : map2.entrySet()) {
                                    jSONObject4.put((String) entry.getKey(), (String) entry.getValue());
                                }
                                mapK.put("_restrictedParams", JSONObjectInstrumentation.toString(jSONObject4));
                            } catch (JSONException unused3) {
                            }
                        }
                    }
                } catch (Throwable th6) {
                    com.facebook.internal.instrument.crashshield.a.a(th6, com.facebook.appevents.restrictivedatafilter.b.class);
                }
            }
            Map mapK2 = u.k(map);
            com.facebook.appevents.eventdeactivation.b bVar4 = com.facebook.appevents.eventdeactivation.b.f16026a;
            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.eventdeactivation.b.class)) {
                try {
                    mapK2.getClass();
                    str6.getClass();
                    if (com.facebook.appevents.eventdeactivation.b.b) {
                        ArrayList<String> arrayList = new ArrayList(mapK2.keySet());
                        for (com.facebook.appevents.eventdeactivation.a aVar : new ArrayList(com.facebook.appevents.eventdeactivation.b.f16027c)) {
                            if (Intrinsics.e(aVar.b(), str6)) {
                                for (String str11 : arrayList) {
                                    if (((ArrayList) aVar.a()).contains(str11)) {
                                        mapK2.remove(str11);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th7) {
                    com.facebook.internal.instrument.crashshield.a.a(th7, com.facebook.appevents.eventdeactivation.b.class);
                }
            }
            for (String str12 : map.keySet()) {
                jSONObject2.put(str12, map.get(str12));
            }
        }
        if (d2 != null) {
            jSONObject2.put("_valueToSum", d2.doubleValue());
        }
        if (this.f15932d) {
            jSONObject2.put("_inBackground", "1");
        }
        if (this.f15931c) {
            jSONObject2.put("_implicitlyLogged", "1");
        } else {
            com.moengage.pushbase.a aVar2 = r.f16328d;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String string2 = JSONObjectInstrumentation.toString(jSONObject2);
            string2.getClass();
            com.moengage.pushbase.a.J(loggingBehavior, "AppEvents", "Created app event '%s'", string2);
        }
        this.f15930a = jSONObject2;
    }

    private final Object writeReplace() throws ObjectStreamException {
        JSONObject jSONObject = this.f15930a;
        String string = jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        JSONObject jSONObject2 = this.b;
        String string2 = jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2);
        string2.getClass();
        return new SerializationProxyV2(string, string2, this.f15931c, this.f15932d);
    }

    public final String toString() {
        JSONObject jSONObject = this.f15930a;
        return String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{jSONObject.optString("_eventName"), Boolean.valueOf(this.f15931c), JSONObjectInstrumentation.toString(jSONObject)}, 3));
    }

    public AppEvent(String str, String str2, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject(str);
        this.f15930a = jSONObject;
        this.b = new JSONObject(str2);
        this.f15931c = z;
        String strOptString = jSONObject.optString("_eventName");
        strOptString.getClass();
        this.f15933e = strOptString;
        this.f15932d = z2;
    }
}
