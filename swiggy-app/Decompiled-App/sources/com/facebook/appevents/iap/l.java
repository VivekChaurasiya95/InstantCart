package com.facebook.appevents.iap;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static l f16073m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16074a;
    public final Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f16075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f16076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f16077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class f16078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Method f16079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Method f16080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f16081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Method f16082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s f16083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p f16072l = new p();
    public static final AtomicBoolean n = new AtomicBoolean(false);
    public static final ConcurrentHashMap o = new ConcurrentHashMap();
    public static final ConcurrentHashMap p = new ConcurrentHashMap();
    public static final ConcurrentHashMap q = new ConcurrentHashMap();

    public l(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Method method, Method method2, Method method3, Method method4, s sVar) {
        this.f16074a = obj;
        this.b = cls;
        this.f16075c = cls2;
        this.f16076d = cls3;
        this.f16077e = cls4;
        this.f16078f = cls5;
        this.f16079g = method;
        this.f16080h = method2;
        this.f16081i = method3;
        this.f16082j = method4;
        this.f16083k = sVar;
    }

    public static final String b() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(l.class)) {
            return null;
        }
        return "com.facebook.appevents.iap.l";
    }

    @Override // com.facebook.appevents.iap.g
    public final void a(InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType, Runnable runnable) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            inAppPurchaseUtils$IAPProductType.getClass();
            c(new androidx.camera.camera2.internal.compat.g(17, this, inAppPurchaseUtils$IAPProductType, runnable));
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void c(Runnable runnable) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            if (n.get()) {
                runnable.run();
            } else {
                e(runnable);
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
            return this.f16074a;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    public final void e(Runnable runnable) {
        Method methodD;
        Class cls = this.b;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            Class clsX = t.x("com.android.billingclient.api.BillingClientStateListener");
            if (clsX == null || (methodD = t.D(cls, "startConnection", clsX)) == null) {
                return;
            }
            t.F(methodD, cls, d(), Proxy.newProxyInstance(clsX.getClassLoader(), new Class[]{clsX}, new h(runnable)));
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
