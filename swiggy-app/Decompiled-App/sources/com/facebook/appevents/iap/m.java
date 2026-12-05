package com.facebook.appevents.iap;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements g {
    public static m I;
    public final Method A;
    public final Method B;
    public final Method C;
    public final Method D;
    public final Method E;
    public final Method F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16084a;
    public final Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f16085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f16086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f16087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class f16088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class f16089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f16090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Class f16091i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Class f16092j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Class f16093k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Class f16094l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Class f16095m;
    public final Class n;
    public final Class o;
    public final Method p;
    public final Method q;
    public final Method r;
    public final Method s;
    public final Method t;
    public final Method u;
    public final Method v;
    public final Method w;
    public final Method x;
    public final Method y;
    public final Method z;
    public static final j G = new j(1);
    public static final AtomicBoolean H = new AtomicBoolean(false);
    public static final ConcurrentHashMap J = new ConcurrentHashMap();
    public static final ConcurrentHashMap K = new ConcurrentHashMap();
    public static final ConcurrentHashMap L = new ConcurrentHashMap();

    public m(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Class cls14, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, Method method17) {
        this.f16084a = obj;
        this.b = cls;
        this.f16085c = cls2;
        this.f16086d = cls3;
        this.f16087e = cls4;
        this.f16088f = cls5;
        this.f16089g = cls6;
        this.f16090h = cls7;
        this.f16091i = cls8;
        this.f16092j = cls9;
        this.f16093k = cls10;
        this.f16094l = cls11;
        this.f16095m = cls12;
        this.n = cls13;
        this.o = cls14;
        this.p = method;
        this.q = method2;
        this.r = method3;
        this.s = method4;
        this.t = method5;
        this.u = method6;
        this.v = method7;
        this.w = method8;
        this.x = method9;
        this.y = method10;
        this.z = method11;
        this.A = method12;
        this.B = method13;
        this.C = method14;
        this.D = method15;
        this.E = method16;
        this.F = method17;
    }

    public static final String b() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
            return null;
        }
        return "com.facebook.appevents.iap.m";
    }

    @Override // com.facebook.appevents.iap.g
    public final void a(InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType, Runnable runnable) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            inAppPurchaseUtils$IAPProductType.getClass();
            c(new androidx.camera.camera2.internal.compat.g(18, this, inAppPurchaseUtils$IAPProductType, runnable));
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void c(Runnable runnable) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            if (H.get()) {
                runnable.run();
            } else {
                l(runnable);
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final Object d() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            return this.f16084a;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    public final String e(String str) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                kotlin.text.n nVarB = new Regex("jsonString='(.*?)'").b(str);
                if (nVarB != null) {
                    return (String) CollectionsKt.W(1, nVarB.a());
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final Object f(InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType, ArrayList arrayList) {
        Class cls = this.f16092j;
        Class cls2 = this.f16094l;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        Object objF = t.F(this.A, cls2, t.F(this.C, cls2, t.F(this.B, cls2, t.F(this.z, this.f16088f, null, new Object[0]), str), inAppPurchaseUtils$IAPProductType.getType()), new Object[0]);
                        if (objF != null) {
                            arrayList2.add(objF);
                        }
                    }
                    return t.F(this.x, cls, t.F(this.y, cls, t.F(this.w, this.f16090h, null, new Object[0]), arrayList2), new Object[0]);
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final Object g(InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType) {
        Class cls = this.f16093k;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            return t.F(this.s, cls, t.F(this.t, cls, t.F(this.r, this.f16091i, null, new Object[0]), inAppPurchaseUtils$IAPProductType.getType()), new Object[0]);
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    public final void h(Object[] objArr, Object[] objArr2) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this) || objArr2 == null) {
            return;
        }
        try {
            if (objArr2.length == 0) {
                return;
            }
            Object obj = objArr2[0];
            if (Intrinsics.e(t.F(this.F, this.f16089g, obj, new Object[0]), 0)) {
                H.set(true);
                if (objArr.length == 0) {
                    return;
                }
                Object obj2 = objArr[0];
                if (obj2 instanceof Runnable) {
                    ((Runnable) obj2).run();
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void i(Object[] objArr, Object[] objArr2) {
        String strE;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            Object objC = x.C(0, objArr);
            Object objC2 = objArr2 != null ? x.C(1, objArr2) : null;
            if (objC2 != null && (objC2 instanceof List)) {
                Iterator it = ((List) objC2).iterator();
                while (it.hasNext()) {
                    try {
                        Object objF = t.F(this.D, this.f16086d, it.next(), new Object[0]);
                        String str = objF instanceof String ? (String) objF : null;
                        if (str != null && (strE = e(str)) != null) {
                            JSONObject jSONObject = new JSONObject(strE);
                            if (jSONObject.has("productId")) {
                                String string = jSONObject.getString("productId");
                                ConcurrentHashMap concurrentHashMap = L;
                                string.getClass();
                                concurrentHashMap.put(string, jSONObject);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                if (objC == null || !(objC instanceof Runnable)) {
                    return;
                }
                ((Runnable) objC).run();
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void j(Object[] objArr, Object[] objArr2) {
        Throwable th;
        Object objC;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            Object objC2 = x.C(0, objArr);
            if (objC2 != null && (objC2 instanceof InAppPurchaseUtils$IAPProductType)) {
                Object objC3 = x.C(1, objArr);
                if (objC3 instanceof Runnable) {
                    if (objArr2 != null) {
                        try {
                            objC = x.C(1, objArr2);
                        } catch (Throwable th2) {
                            th = th2;
                            this = this;
                        }
                    } else {
                        objC = null;
                    }
                    if (objC != null && (objC instanceof List)) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((List) objC).iterator();
                        while (it.hasNext()) {
                            try {
                                Object objF = t.F(this.u, this.f16087e, it.next(), new Object[0]);
                                String str = objF instanceof String ? (String) objF : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has("productId")) {
                                        String string = jSONObject.getString("productId");
                                        if (!L.containsKey(string)) {
                                            string.getClass();
                                            arrayList.add(string);
                                        }
                                        if (objC2 == InAppPurchaseUtils$IAPProductType.INAPP) {
                                            ConcurrentHashMap concurrentHashMap = J;
                                            string.getClass();
                                            concurrentHashMap.put(string, jSONObject);
                                        } else {
                                            ConcurrentHashMap concurrentHashMap2 = K;
                                            string.getClass();
                                            concurrentHashMap2.put(string, jSONObject);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        if (arrayList.isEmpty()) {
                            try {
                                ((Runnable) objC3).run();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType = (InAppPurchaseUtils$IAPProductType) objC2;
                            Runnable runnable = (Runnable) objC3;
                            try {
                                try {
                                    if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                                        return;
                                    }
                                    try {
                                        this = this;
                                        try {
                                            this.c(new androidx.camera.camera2.internal.compat.c(this, runnable, inAppPurchaseUtils$IAPProductType, arrayList, 7));
                                            return;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            try {
                                                com.facebook.internal.instrument.crashshield.a.a(th, this);
                                                return;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                th = th;
                                                com.facebook.internal.instrument.crashshield.a.a(th, this);
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        this = this;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    this = this;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                this = this;
                            }
                        }
                    }
                    return;
                }
                return;
                th = th;
                com.facebook.internal.instrument.crashshield.a.a(th, this);
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    public final void k(Object[] objArr, Object[] objArr2) {
        Throwable th;
        Object objC;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            Object objC2 = x.C(0, objArr);
            if (objC2 != null && (objC2 instanceof InAppPurchaseUtils$IAPProductType)) {
                Object objC3 = x.C(1, objArr);
                if (objC3 instanceof Runnable) {
                    if (objArr2 != null) {
                        try {
                            objC = x.C(1, objArr2);
                        } catch (Throwable th2) {
                            th = th2;
                            this = this;
                        }
                    } else {
                        objC = null;
                    }
                    if (objC != null && (objC instanceof List)) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((List) objC).iterator();
                        while (it.hasNext()) {
                            Object objF = t.F(this.p, this.f16085c, it.next(), new Object[0]);
                            String str = objF instanceof String ? (String) objF : null;
                            if (str != null) {
                                JSONObject jSONObject = new JSONObject(str);
                                if (jSONObject.has("productId")) {
                                    String string = jSONObject.getString("productId");
                                    if (!L.containsKey(string)) {
                                        string.getClass();
                                        arrayList.add(string);
                                    }
                                    if (objC2 == InAppPurchaseUtils$IAPProductType.INAPP) {
                                        ConcurrentHashMap concurrentHashMap = J;
                                        string.getClass();
                                        concurrentHashMap.put(string, jSONObject);
                                    } else {
                                        ConcurrentHashMap concurrentHashMap2 = K;
                                        string.getClass();
                                        concurrentHashMap2.put(string, jSONObject);
                                    }
                                }
                            }
                        }
                        if (arrayList.isEmpty()) {
                            try {
                                ((Runnable) objC3).run();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType = (InAppPurchaseUtils$IAPProductType) objC2;
                            Runnable runnable = (Runnable) objC3;
                            try {
                                try {
                                    if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                                        return;
                                    }
                                    try {
                                        this = this;
                                        try {
                                            this.c(new androidx.camera.camera2.internal.compat.c(this, runnable, inAppPurchaseUtils$IAPProductType, arrayList, 7));
                                            return;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            try {
                                                com.facebook.internal.instrument.crashshield.a.a(th, this);
                                                return;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                th = th;
                                                com.facebook.internal.instrument.crashshield.a.a(th, this);
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        this = this;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    this = this;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                this = this;
                            }
                        }
                    }
                    return;
                }
                return;
                th = th;
                com.facebook.internal.instrument.crashshield.a.a(th, this);
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    public final void l(Runnable runnable) {
        Class cls = this.f16095m;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new k(this, new Object[]{runnable}, 1));
            t.F(this.E, this.b, d(), objNewProxyInstance);
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
