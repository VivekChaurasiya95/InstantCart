package com.facebook.appevents.iap;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16070a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f16071c;

    public /* synthetic */ k(g gVar, Object obj, int i2) {
        this.f16070a = i2;
        this.f16071c = gVar;
        this.b = obj;
    }

    public void a(Object obj, Method method, Object[] objArr) {
        Class cls;
        Method method2;
        l lVar = (l) this.f16071c;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            obj.getClass();
            method.getClass();
            if (Intrinsics.e(method.getName(), "onSkuDetailsResponse")) {
                Object objC = objArr != null ? x.C(1, objArr) : null;
                if (objC != null && (objC instanceof List)) {
                    for (Object obj2 : (List) objC) {
                        try {
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(l.class)) {
                                cls = null;
                            } else {
                                try {
                                    cls = lVar.f16075c;
                                } catch (Throwable th) {
                                    com.facebook.internal.instrument.crashshield.a.a(th, l.class);
                                    cls = null;
                                }
                            }
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(l.class)) {
                                method2 = null;
                            } else {
                                try {
                                    method2 = lVar.f16079g;
                                } catch (Throwable th2) {
                                    com.facebook.internal.instrument.crashshield.a.a(th2, l.class);
                                    method2 = null;
                                }
                            }
                            Object objF = t.F(method2, cls, obj2, new Object[0]);
                            String str = objF instanceof String ? (String) objF : null;
                            if (str != null) {
                                JSONObject jSONObject = new JSONObject(str);
                                if (jSONObject.has("productId")) {
                                    String string = jSONObject.getString("productId");
                                    p pVar = l.f16072l;
                                    ConcurrentHashMap concurrentHashMapH = p.h();
                                    string.getClass();
                                    concurrentHashMapH.put(string, jSONObject);
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    ((Runnable) this.b).run();
                }
            }
        } catch (Throwable th3) {
            com.facebook.internal.instrument.crashshield.a.a(th3, this);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        switch (this.f16070a) {
            case 0:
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
            default:
                Object[] objArr2 = (Object[]) this.b;
                m mVar = (m) this.f16071c;
                obj.getClass();
                method.getClass();
                String name = method.getName();
                if (name != null) {
                    switch (name.hashCode()) {
                        case -1642587947:
                            if (name.equals("onPurchaseHistoryResponse") && !com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                try {
                                    mVar.j(objArr2, objArr);
                                } catch (Throwable th2) {
                                    com.facebook.internal.instrument.crashshield.a.a(th2, m.class);
                                }
                            }
                            break;
                        case -1599362358:
                            if (name.equals("onQueryPurchasesResponse") && !com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                try {
                                    mVar.k(objArr2, objArr);
                                } catch (Throwable th3) {
                                    com.facebook.internal.instrument.crashshield.a.a(th3, m.class);
                                }
                            }
                            break;
                        case -79406125:
                            if (name.equals("onBillingSetupFinished") && !com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                try {
                                    mVar.h(objArr2, objArr);
                                } catch (Throwable th4) {
                                    com.facebook.internal.instrument.crashshield.a.a(th4, m.class);
                                }
                            }
                            break;
                        case 1227540564:
                            if (name.equals("onBillingServiceDisconnected")) {
                                Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
                                if (!set.contains(m.class)) {
                                    try {
                                        if (!set.contains(mVar)) {
                                            try {
                                                m.H.set(false);
                                            } catch (Throwable th5) {
                                                com.facebook.internal.instrument.crashshield.a.a(th5, mVar);
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        com.facebook.internal.instrument.crashshield.a.a(th6, m.class);
                                    }
                                }
                            }
                            break;
                        case 1940131955:
                            if (name.equals("onProductDetailsResponse") && !com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                try {
                                    mVar.i(objArr2, objArr);
                                } catch (Throwable th7) {
                                    com.facebook.internal.instrument.crashshield.a.a(th7, m.class);
                                }
                            }
                            break;
                    }
                }
                return null;
        }
    }
}
