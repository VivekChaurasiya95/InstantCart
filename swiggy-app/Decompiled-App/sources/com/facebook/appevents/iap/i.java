package com.facebook.appevents.iap;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InAppPurchaseUtils$IAPProductType f16067a;
    public final Runnable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f16068c;

    public i(l lVar, InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType, Runnable runnable) {
        inAppPurchaseUtils$IAPProductType.getClass();
        this.f16068c = lVar;
        this.f16067a = inAppPurchaseUtils$IAPProductType;
        this.b = runnable;
    }

    public final void a(Object obj, Method method, Object[] objArr) {
        InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType;
        l lVar;
        Class cls;
        Method method2;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            obj.getClass();
            method.getClass();
            if (Intrinsics.e(method.getName(), "onPurchaseHistoryResponse")) {
                Object objC = objArr != null ? x.C(1, objArr) : null;
                if (objC != null && (objC instanceof List)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((List) objC).iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        inAppPurchaseUtils$IAPProductType = this.f16067a;
                        lVar = this.f16068c;
                        if (!zHasNext) {
                            break;
                        }
                        Object next = it.next();
                        try {
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(l.class)) {
                                cls = null;
                            } else {
                                try {
                                    cls = lVar.f16076d;
                                } catch (Throwable th) {
                                    com.facebook.internal.instrument.crashshield.a.a(th, l.class);
                                    cls = null;
                                }
                            }
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(l.class)) {
                                method2 = null;
                            } else {
                                try {
                                    method2 = lVar.f16080h;
                                } catch (Throwable th2) {
                                    com.facebook.internal.instrument.crashshield.a.a(th2, l.class);
                                    method2 = null;
                                }
                            }
                            Object objF = t.F(method2, cls, next, new Object[0]);
                            String str = objF instanceof String ? (String) objF : null;
                            if (str != null) {
                                JSONObject jSONObject = new JSONObject(str);
                                if (jSONObject.has("productId")) {
                                    String string = jSONObject.getString("productId");
                                    string.getClass();
                                    arrayList.add(string);
                                    if (inAppPurchaseUtils$IAPProductType == InAppPurchaseUtils$IAPProductType.INAPP) {
                                        p pVar = l.f16072l;
                                        p.g().put(string, jSONObject);
                                    } else {
                                        p pVar2 = l.f16072l;
                                        p.i().put(string, jSONObject);
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    boolean zIsEmpty = arrayList.isEmpty();
                    Runnable runnable = this.b;
                    if (zIsEmpty) {
                        runnable.run();
                        return;
                    }
                    Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
                    if (set.contains(l.class)) {
                        return;
                    }
                    try {
                        if (set.contains(lVar)) {
                            return;
                        }
                        try {
                            lVar.c(new androidx.camera.camera2.internal.compat.c(lVar, runnable, inAppPurchaseUtils$IAPProductType, arrayList, 6));
                        } catch (Throwable th3) {
                            com.facebook.internal.instrument.crashshield.a.a(th3, lVar);
                        }
                    } catch (Throwable th4) {
                        com.facebook.internal.instrument.crashshield.a.a(th4, l.class);
                    }
                }
            }
        } catch (Throwable th5) {
            com.facebook.internal.instrument.crashshield.a.a(th5, this);
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            a(obj, method, objArr);
            return Unit.f87273a;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }
}
