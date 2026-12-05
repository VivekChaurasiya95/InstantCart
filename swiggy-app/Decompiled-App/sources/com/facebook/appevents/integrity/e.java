package com.facebook.appevents.integrity;

import android.os.Bundle;
import com.facebook.internal.o;
import com.facebook.internal.q;
import com.facebook.k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static boolean b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static HashSet f16129d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f16127a = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f16128c = LazyKt.lazy(ProtectedModeManager$defaultStandardParameterNames$2.b);

    public static final void b(Bundle bundle) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            return;
        }
        try {
            if (b && bundle != null && !bundle.isEmpty() && f16129d != null) {
                ArrayList arrayList = new ArrayList();
                Set<String> setKeySet = bundle.keySet();
                setKeySet.getClass();
                for (String str : setKeySet) {
                    HashSet hashSet = f16129d;
                    hashSet.getClass();
                    if (!hashSet.contains(str)) {
                        str.getClass();
                        arrayList.add(str);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bundle.remove((String) it.next());
                }
                bundle.putString("pm", "1");
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
        }
    }

    public final void a() {
        HashSet hashSet;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            return;
        }
        try {
            o oVarK = q.k(k.b(), false);
            if (oVarK == null) {
                return;
            }
            JSONArray jSONArray = oVarK.f16320l;
            HashSet hashSet2 = null;
            if (set.contains(this) || jSONArray == null) {
                hashSet = null;
            } else {
                try {
                    if (jSONArray.length() != 0) {
                        hashSet = new HashSet();
                        int length = jSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            String string = jSONArray.getString(i2);
                            string.getClass();
                            hashSet.add(string);
                        }
                    }
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, this);
                }
                hashSet = null;
            }
            if (hashSet == null) {
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                    try {
                        hashSet2 = (HashSet) f16128c.getF87262a();
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, this);
                    }
                }
                hashSet = hashSet2;
            }
            f16129d = hashSet;
        } catch (Throwable th3) {
            com.facebook.internal.instrument.crashshield.a.a(th3, this);
        }
    }

    public final boolean c(Bundle bundle) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this) || bundle == null) {
            return false;
        }
        try {
            return bundle.containsKey("pm") && Intrinsics.e(bundle.get("pm"), "1");
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return false;
        }
    }
}
