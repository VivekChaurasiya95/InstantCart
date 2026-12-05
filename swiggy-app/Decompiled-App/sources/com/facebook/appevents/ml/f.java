package com.facebook.appevents.ml;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.camera.camera2.internal.i;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.l;
import com.facebook.k;
import com.facebook.p;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.j;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f16198a = new f();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f16199c = a0.j("other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f16200d = a0.j("none", "address", "health");

    public static final void b() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(f.class)) {
            return;
        }
        try {
            try {
                k.c().execute(new i(7));
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, f.class);
        }
    }

    public static final File e(ModelManager$Task modelManager$Task) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(f.class)) {
            try {
                modelManager$Task.getClass();
                d dVar = (d) b.get(modelManager$Task.toUseCase());
                if (dVar != null) {
                    return dVar.f16194f;
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, f.class);
                return null;
            }
        }
        return null;
    }

    public static final String[] g(ModelManager$Task modelManager$Task, float[][] fArr, String[] strArr) {
        b bVar;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(f.class)) {
            try {
                modelManager$Task.getClass();
                d dVar = (d) b.get(modelManager$Task.toUseCase());
                if (dVar != null && (bVar = dVar.f16195g) != null) {
                    float[] fArr2 = dVar.f16193e;
                    int length = strArr.length;
                    int length2 = fArr[0].length;
                    a aVar = new a(new int[]{length, length2});
                    for (int i2 = 0; i2 < length; i2++) {
                        System.arraycopy(fArr[i2], 0, aVar.f16176c, i2 * length2, length2);
                    }
                    a aVarA = bVar.a(aVar, strArr, modelManager$Task.toKey());
                    if (aVarA != null && fArr2 != null && aVarA.f16176c.length != 0 && fArr2.length != 0) {
                        int i3 = e.f16197a[modelManager$Task.ordinal()];
                        f fVar = f16198a;
                        if (i3 == 1) {
                            return fVar.i(aVarA, fArr2);
                        }
                        if (i3 == 2) {
                            return fVar.h(aVarA, fArr2);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, f.class);
                return null;
            }
        }
        return null;
    }

    public final void a(JSONObject jSONObject) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    d dVarN = com.payu.crashlogger.e.n(jSONObject.getJSONObject(itKeys.next()));
                    if (dVarN != null) {
                        b.put(dVarN.f16190a, dVarN);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0082 A[Catch: all -> 0x008f, TryCatch #2 {all -> 0x008f, blocks: (B:5:0x000a, B:6:0x001d, B:8:0x0023, B:10:0x0042, B:12:0x0052, B:24:0x0082, B:23:0x007e, B:27:0x0091, B:29:0x009d, B:31:0x00ad, B:34:0x00bf, B:36:0x00c5, B:15:0x005b, B:19:0x006d), top: B:42:0x000a, inners: #1 }] */
    public final void c() {
        Locale locale;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int iMax = 0;
            String str = null;
            for (Map.Entry entry : b.entrySet()) {
                String str2 = (String) entry.getKey();
                d dVar = (d) entry.getValue();
                if (Intrinsics.e(str2, ModelManager$Task.MTML_APP_EVENT_PREDICTION.toUseCase())) {
                    str = dVar.b;
                    iMax = Math.max(iMax, dVar.f16192d);
                    if (l.b(FeatureManager$Feature.SuggestedEvents) && !com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                        try {
                            try {
                                locale = k.a().getResources().getConfiguration().locale;
                            } catch (Exception unused) {
                                locale = null;
                            }
                            if (locale != null) {
                                String language = locale.getLanguage();
                                language.getClass();
                                if (StringsKt.K(language, "en", false)) {
                                    dVar.f16196h = new i(8);
                                    arrayList.add(dVar);
                                }
                            } else {
                                dVar.f16196h = new i(8);
                                arrayList.add(dVar);
                            }
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, this);
                        }
                    }
                }
                if (Intrinsics.e(str2, ModelManager$Task.MTML_INTEGRITY_DETECT.toUseCase())) {
                    str = dVar.b;
                    iMax = Math.max(iMax, dVar.f16192d);
                    if (l.b(FeatureManager$Feature.IntelligentIntegrity)) {
                        dVar.f16196h = new i(9);
                        arrayList.add(dVar);
                    }
                }
            }
            if (str == null || iMax <= 0 || arrayList.isEmpty()) {
                return;
            }
            com.payu.crashlogger.e.t(new d("MTML", str, null, iMax, null), arrayList);
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
        }
    }

    public final JSONObject d() {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
                String str = p.f16375j;
                p pVarL = com.moengage.pushbase.a.L(null, "app/model_asset", null);
                pVarL.f16380d = bundle;
                JSONObject jSONObject = pVarL.c().b;
                if (jSONObject != null) {
                    return f(jSONObject);
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final JSONObject f(JSONObject jSONObject) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("data");
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                    jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                    jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                    jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                    if (jSONObject3.has("rules_uri")) {
                        jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                    }
                    jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
                }
                return jSONObject2;
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    public final String[] h(a aVar, float[] fArr) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                int[] iArr = aVar.f16175a;
                int i2 = iArr[0];
                int i3 = iArr[1];
                float[] fArr2 = aVar.f16176c;
                if (i3 == fArr.length) {
                    IntRange intRangeK = r.k(0, i2);
                    ArrayList arrayList = new ArrayList(b0.q(intRangeK, 10));
                    Iterator it = intRangeK.iterator();
                    while (((j) it).f87490c) {
                        int iNextInt = ((k0) it).nextInt();
                        Object obj = "none";
                        int length = fArr.length;
                        int i4 = 0;
                        int i5 = 0;
                        while (i4 < length) {
                            int i6 = i5 + 1;
                            if (fArr2[(iNextInt * i3) + i5] >= fArr[i4]) {
                                obj = f16200d.get(i5);
                            }
                            i4++;
                            i5 = i6;
                        }
                        arrayList.add((String) obj);
                    }
                    return (String[]) arrayList.toArray(new String[0]);
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final String[] i(a aVar, float[] fArr) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                int[] iArr = aVar.f16175a;
                int i2 = iArr[0];
                int i3 = iArr[1];
                float[] fArr2 = aVar.f16176c;
                if (i3 == fArr.length) {
                    IntRange intRangeK = r.k(0, i2);
                    ArrayList arrayList = new ArrayList(b0.q(intRangeK, 10));
                    Iterator it = intRangeK.iterator();
                    while (((j) it).f87490c) {
                        int iNextInt = ((k0) it).nextInt();
                        Object obj = "other";
                        int length = fArr.length;
                        int i4 = 0;
                        int i5 = 0;
                        while (i4 < length) {
                            int i6 = i5 + 1;
                            if (fArr2[(iNextInt * i3) + i5] >= fArr[i4]) {
                                obj = f16199c.get(i5);
                            }
                            i4++;
                            i5 = i6;
                        }
                        arrayList.add((String) obj);
                    }
                    return (String[]) arrayList.toArray(new String[0]);
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
