package com.facebook.appevents.iap;

import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p f16110g = new p();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static s f16111h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f16112a;
    public final Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f16113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f16114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f16115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Method f16116f;

    public s(Class cls, Class cls2, Method method, Method method2, Method method3, Method method4) {
        this.f16112a = cls;
        this.b = cls2;
        this.f16113c = method;
        this.f16114d = method2;
        this.f16115e = method3;
        this.f16116f = method4;
    }

    public final Object a(InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType, ArrayList arrayList) {
        Object objF;
        Object objF2;
        Class cls = this.b;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                inAppPurchaseUtils$IAPProductType.getClass();
                Object objF3 = t.F(this.f16113c, this.f16112a, null, new Object[0]);
                if (objF3 != null && (objF = t.F(this.f16114d, cls, objF3, inAppPurchaseUtils$IAPProductType.getType())) != null && (objF2 = t.F(this.f16115e, cls, objF, arrayList)) != null) {
                    return t.F(this.f16116f, cls, objF2, new Object[0]);
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
