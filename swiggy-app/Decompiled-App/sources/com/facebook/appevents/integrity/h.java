package com.facebook.appevents.integrity;

import android.os.Bundle;
import com.facebook.internal.x;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static boolean b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f16135a = new h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f16136c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f16137d = new HashMap();

    public static final void d(Bundle bundle) {
        h hVar = f16135a;
        HashMap map = f16137d;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(h.class)) {
            return;
        }
        try {
            if (b && bundle != null) {
                ArrayList arrayList = new ArrayList();
                for (String str : bundle.keySet()) {
                    String strValueOf = String.valueOf(bundle.get(str));
                    HashMap map2 = f16136c;
                    boolean z = false;
                    boolean z2 = map2.get(str) != null;
                    boolean z3 = map.get(str) != null;
                    if (z2 || z3) {
                        Set set = (Set) map2.get(str);
                        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(hVar) && set != null) {
                            try {
                                Set set2 = set;
                                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                    Iterator it = set2.iterator();
                                    while (it.hasNext()) {
                                        if (new Regex((String) it.next()).f(strValueOf)) {
                                            z = true;
                                            break;
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                com.facebook.internal.instrument.crashshield.a.a(th, hVar);
                            }
                        }
                        boolean zB = hVar.b(strValueOf, (Set) map.get(str));
                        if (!z && !zB) {
                            str.getClass();
                            arrayList.add(str);
                        }
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    bundle.remove((String) it2.next());
                }
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, h.class);
        }
    }

    public final void a(JSONArray jSONArray) {
        HashMap map = f16136c;
        HashMap map2 = f16137d;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this) || jSONArray == null) {
            return;
        }
        try {
            if (b) {
                return;
            }
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                String string = jSONObject.getString(PayU3DS2Constants.KEY);
                if (string != null && string.length() != 0) {
                    try {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                        int length2 = jSONArray2.length();
                        for (int i3 = 0; i3 < length2; i3++) {
                            boolean z = jSONArray2.getJSONObject(i3).getBoolean("require_exact_match");
                            HashSet hashSetC = c(jSONArray2.getJSONObject(i3).getJSONArray("potential_matches"));
                            if (z) {
                                HashSet hashSet = (HashSet) map2.get(string);
                                if (hashSet != null) {
                                    hashSet.addAll(hashSetC);
                                    hashSetC = hashSet;
                                }
                                map2.put(string, hashSetC);
                            } else {
                                HashSet hashSet2 = (HashSet) map.get(string);
                                if (hashSet2 != null) {
                                    hashSet2.addAll(hashSetC);
                                    hashSetC = hashSet2;
                                }
                                map.put(string, hashSetC);
                            }
                        }
                    } catch (Exception unused) {
                        map2.remove(string);
                        map.remove(string);
                    }
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final boolean b(String str, Set set) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this) && set != null) {
            try {
                Set<String> set2 = set;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    for (String str2 : set2) {
                        Locale locale = Locale.ROOT;
                        String lowerCase = str2.toLowerCase(locale);
                        lowerCase.getClass();
                        String lowerCase2 = str.toLowerCase(locale);
                        lowerCase2.getClass();
                        if (lowerCase.equals(lowerCase2)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
            }
        }
        return false;
    }

    public final HashSet c(JSONArray jSONArray) {
        try {
            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                return null;
            }
            try {
                HashSet hashSetG = x.G(jSONArray);
                return hashSetG == null ? new HashSet() : hashSetG;
            } catch (Exception unused) {
                return new HashSet();
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }
}
