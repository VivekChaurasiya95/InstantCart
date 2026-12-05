package com.facebook.appevents.iap;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16069a;

    public /* synthetic */ j(int i2) {
        this.f16069a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0225  */
    /* JADX WARN: Code duplicated, block: B:59:0x0231  */
    /* JADX WARN: Code duplicated, block: B:78:0x0276 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0288 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public m a(Context context) {
        Class cls;
        Object objF;
        m mVar;
        Class clsX = t.x("com.android.billingclient.api.BillingClient");
        Class clsX2 = t.x("com.android.billingclient.api.Purchase");
        Class clsX3 = t.x("com.android.billingclient.api.ProductDetails");
        Class clsX4 = t.x("com.android.billingclient.api.PurchaseHistoryRecord");
        Class clsX5 = t.x("com.android.billingclient.api.QueryProductDetailsParams$Product");
        Class clsX6 = t.x("com.android.billingclient.api.BillingResult");
        Class clsX7 = t.x("com.android.billingclient.api.QueryProductDetailsParams");
        Class clsX8 = t.x("com.android.billingclient.api.QueryPurchaseHistoryParams");
        Class clsX9 = t.x("com.android.billingclient.api.QueryPurchasesParams");
        Class clsX10 = t.x("com.android.billingclient.api.QueryProductDetailsParams$Builder");
        Class clsX11 = t.x("com.android.billingclient.api.QueryPurchaseHistoryParams$Builder");
        Class clsX12 = t.x("com.android.billingclient.api.QueryPurchasesParams$Builder");
        Class clsX13 = t.x("com.android.billingclient.api.QueryProductDetailsParams$Product$Builder");
        Class clsX14 = t.x("com.android.billingclient.api.BillingClient$Builder");
        Class clsX15 = t.x("com.android.billingclient.api.PurchasesUpdatedListener");
        Class clsX16 = t.x("com.android.billingclient.api.BillingClientStateListener");
        Class clsX17 = t.x("com.android.billingclient.api.ProductDetailsResponseListener");
        Class clsX18 = t.x("com.android.billingclient.api.PurchasesResponseListener");
        Class clsX19 = t.x("com.android.billingclient.api.PurchaseHistoryResponseListener");
        if (clsX == null || clsX2 == null || clsX3 == null || clsX4 == null || clsX5 == null || clsX6 == null || clsX7 == null || clsX8 == null || clsX9 == null || clsX10 == null || clsX11 == null || clsX12 == null || clsX13 == null || clsX14 == null || clsX15 == null || clsX16 == null || clsX17 == null || clsX18 == null || clsX19 == null) {
            LogInstrumentation.w(m.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
            return null;
        }
        Method methodD = t.D(clsX, "queryPurchasesAsync", clsX9, clsX18);
        Method methodD2 = t.D(clsX9, "newBuilder", new Class[0]);
        Method methodD3 = t.D(clsX12, "build", new Class[0]);
        Method methodD4 = t.D(clsX12, "setProductType", String.class);
        Method methodD5 = t.D(clsX2, "getOriginalJson", new Class[0]);
        Method methodD6 = t.D(clsX, "queryPurchaseHistoryAsync", clsX8, clsX19);
        Method methodD7 = t.D(clsX8, "newBuilder", new Class[0]);
        Method methodD8 = t.D(clsX11, "build", new Class[0]);
        Method methodD9 = t.D(clsX11, "setProductType", String.class);
        Method methodD10 = t.D(clsX4, "getOriginalJson", new Class[0]);
        Method methodD11 = t.D(clsX, "queryProductDetailsAsync", clsX7, clsX17);
        Method methodD12 = t.D(clsX7, "newBuilder", new Class[0]);
        Method methodD13 = t.D(clsX10, "build", new Class[0]);
        Method methodD14 = t.D(clsX10, "setProductList", List.class);
        Method methodD15 = t.D(clsX5, "newBuilder", new Class[0]);
        Method methodD16 = t.D(clsX13, "build", new Class[0]);
        Method methodD17 = t.D(clsX13, "setProductId", String.class);
        Method methodD18 = t.D(clsX13, "setProductType", String.class);
        Method methodD19 = t.D(clsX3, "toString", new Class[0]);
        Method methodD20 = t.D(clsX, "startConnection", clsX16);
        Method methodD21 = t.D(clsX6, "getResponseCode", new Class[0]);
        if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || methodD5 == null || methodD6 == null || methodD7 == null || methodD8 == null || methodD9 == null || methodD10 == null || methodD11 == null || methodD12 == null || methodD13 == null || methodD14 == null || methodD15 == null || methodD16 == null || methodD17 == null || methodD18 == null || methodD19 == null || methodD20 == null || methodD21 == null) {
            LogInstrumentation.w(m.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
            return null;
        }
        Method methodD22 = t.D(clsX, "newBuilder", Context.class);
        Method methodD23 = t.D(clsX14, "setListener", clsX15);
        Method methodD24 = t.D(clsX14, "enablePendingPurchases", new Class[0]);
        Method methodD25 = t.D(clsX14, "build", new Class[0]);
        if (methodD25 != null && methodD23 != null && methodD22 != null && methodD24 != null) {
            cls = clsX;
            Object objF2 = t.F(methodD23, clsX14, t.F(methodD22, clsX, null, context), Proxy.newProxyInstance(clsX15.getClassLoader(), new Class[]{clsX15}, this));
            if (objF2 != null) {
                objF = t.F(methodD25, clsX14, t.F(methodD24, clsX14, objF2, new Object[0]), new Object[0]);
            }
            if (objF == null) {
                LogInstrumentation.w(m.b(), "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            mVar = new m(objF, cls, clsX2, clsX3, clsX4, clsX5, clsX6, clsX7, clsX8, clsX10, clsX11, clsX13, clsX16, clsX17, clsX19, methodD5, methodD6, methodD7, methodD8, methodD9, methodD10, methodD11, methodD12, methodD13, methodD14, methodD15, methodD16, methodD17, methodD18, methodD19, methodD20, methodD21);
            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                try {
                    m.I = mVar;
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, m.class);
                }
            }
            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                try {
                    return m.I;
                } catch (Throwable th2) {
                    com.facebook.internal.instrument.crashshield.a.a(th2, m.class);
                }
            }
            return null;
        }
        cls = clsX;
        objF = null;
        if (objF == null) {
            LogInstrumentation.w(m.b(), "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging");
            return null;
        }
        mVar = new m(objF, cls, clsX2, clsX3, clsX4, clsX5, clsX6, clsX7, clsX8, clsX10, clsX11, clsX13, clsX16, clsX17, clsX19, methodD5, methodD6, methodD7, methodD8, methodD9, methodD10, methodD11, methodD12, methodD13, methodD14, methodD15, methodD16, methodD17, methodD18, methodD19, methodD20, methodD21);
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
            m.I = mVar;
        }
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
            return m.I;
        }
        return null;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        switch (this.f16069a) {
            case 0:
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                    try {
                        obj.getClass();
                        method.getClass();
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, this);
                    }
                }
                break;
            default:
                obj.getClass();
                method.getClass();
                break;
        }
        return null;
        return null;
    }
}
