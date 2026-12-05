package com.facebook.appevents.iap;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f16066a;

    public h(Runnable runnable) {
        this.f16066a = runnable;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        AtomicBoolean atomicBoolean;
        Method methodD;
        AtomicBoolean atomicBoolean2;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (!set.contains(this)) {
            try {
                obj.getClass();
                method.getClass();
                if (Intrinsics.e(method.getName(), "onBillingSetupFinished")) {
                    Object objC = objArr != null ? x.C(0, objArr) : null;
                    Class clsX = t.x("com.android.billingclient.api.BillingResult");
                    if (clsX != null && (methodD = t.D(clsX, "getResponseCode", new Class[0])) != null && Intrinsics.e(t.F(methodD, clsX, objC, new Object[0]), 0)) {
                        p pVar = l.f16072l;
                        if (set.contains(l.class)) {
                            atomicBoolean2 = null;
                        } else {
                            try {
                                atomicBoolean2 = l.n;
                            } catch (Throwable th) {
                                com.facebook.internal.instrument.crashshield.a.a(th, l.class);
                                atomicBoolean2 = null;
                            }
                        }
                        atomicBoolean2.set(true);
                        this.f16066a.run();
                    }
                } else {
                    String name = method.getName();
                    name.getClass();
                    if (kotlin.text.x.p(name, "onBillingServiceDisconnected", false)) {
                        p pVar2 = l.f16072l;
                        if (set.contains(l.class)) {
                            atomicBoolean = null;
                        } else {
                            try {
                                atomicBoolean = l.n;
                            } catch (Throwable th2) {
                                com.facebook.internal.instrument.crashshield.a.a(th2, l.class);
                                atomicBoolean = null;
                            }
                        }
                        atomicBoolean.set(false);
                    }
                }
            } catch (Throwable th3) {
                com.facebook.internal.instrument.crashshield.a.a(th3, this);
                return null;
            }
        }
        return null;
    }
}
