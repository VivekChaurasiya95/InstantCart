package in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin;

import android.content.Intent;
import android.content.SharedPreferences;
import com.facebook.appevents.internal.e;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.orderfailed.OrderFailedRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.PaymentSuccessData;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.PostOrderRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.sendlinkaccountstatus.SendLinkAccountStatusRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.storeorderinfoevent.StoreOrderInfoPayload;
import in.swiggy.android.swiggylynx.plugins.payment.paymentcoreplugin.paymentpending.PaymentPendingRequestPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.feature.order.model.network.DashStoreInfo;
import in.swiggy.android.tejas.feature.order.model.network.j;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final a Companion = a.f65545a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        String str;
        String str2;
        String str3;
        DashStoreInfo storeInfo;
        Long id;
        String strValueOf;
        DashStoreInfo storeInfo2;
        String area;
        DashStoreInfo storeInfo3;
        String name;
        in.swiggy.android.tejas.feature.order.model.network.serialized.a aVar;
        List orderJobs;
        in.swiggy.android.tejas.feature.order.model.network.serialized.b bVar;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str4 = cVar.b;
        f fVar = cVar.f26938c;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            fVar.getClass();
            PostOrderRequestPayload postOrderRequestPayload = (PostOrderRequestPayload) fVar;
            d dVar2 = (d) this;
            str4.getClass();
            try {
                dVar2.I(postOrderRequestPayload, str4, swiggyLynxWebView);
                return;
            } catch (Exception e2) {
                w.l("PaymentCorePlugin", e2);
                d.K(swiggyLynxWebView, str4, e2);
                return;
            }
        }
        if (Intrinsics.e(dVar, a.f65546c)) {
            fVar.getClass();
            OrderFailedRequestPayload orderFailedRequestPayload = (OrderFailedRequestPayload) fVar;
            d dVar3 = (d) this;
            str4.getClass();
            try {
                dVar3.F(orderFailedRequestPayload);
                dVar3.D();
                com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                try {
                    swiggyLynxWebView.b(str4, 0, null, aVar2, aVar2.serializer());
                } catch (Exception e3) {
                    e = e3;
                    str4 = str4;
                    w.l("PaymentCorePlugin", e);
                    d.K(swiggyLynxWebView, str4, e);
                }
            } catch (Exception e4) {
                e = e4;
            }
        } else {
            if (Intrinsics.e(dVar, a.f65547d)) {
                d dVar4 = (d) this;
                fVar.getClass();
                str4.getClass();
                try {
                    dVar4.G(fVar, str4, swiggyLynxWebView);
                    return;
                } catch (Exception e5) {
                    w.l("PaymentCorePlugin", e5);
                    d.K(swiggyLynxWebView, str4, e5);
                    return;
                }
            }
            if (Intrinsics.e(dVar, a.f65548e)) {
                fVar.getClass();
                PostOrderRequestPayload postOrderRequestPayload2 = (PostOrderRequestPayload) fVar;
                d dVar5 = (d) this;
                str4.getClass();
                try {
                    dVar5.H(postOrderRequestPayload2, str4, swiggyLynxWebView);
                    return;
                } catch (Exception e6) {
                    w.l("PaymentCorePlugin", e6);
                    d.K(swiggyLynxWebView, str4, e6);
                    return;
                }
            }
            if (Intrinsics.e(dVar, a.f65549f)) {
                fVar.getClass();
                PaymentPendingRequestPayload paymentPendingRequestPayload = (PaymentPendingRequestPayload) fVar;
                SharedPreferences sharedPreferences = ((d) this).f65555f;
                str4.getClass();
                try {
                    String strC = m.t().c(paymentPendingRequestPayload);
                    strC.getClass();
                    sharedPreferences.edit().putString("payment_pending", strC).apply();
                    String str5 = paymentPendingRequestPayload.f65900c;
                    str5.getClass();
                    sharedPreferences.edit().putString("last_order_category", str5).apply();
                    String str6 = paymentPendingRequestPayload.b;
                    str6.getClass();
                    sharedPreferences.edit().putString("last_order_business_line", str6).apply();
                    com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                    try {
                        swiggyLynxWebView.b(str4, 0, null, aVar3, aVar3.serializer());
                    } catch (Exception e7) {
                        e = e7;
                        str4 = str4;
                        w.l("PaymentCorePlugin", e);
                        d.K(swiggyLynxWebView, str4, e);
                    }
                } catch (Exception e8) {
                    e = e8;
                }
            } else {
                if (Intrinsics.e(dVar, a.f65550g)) {
                    fVar.getClass();
                    SendLinkAccountStatusRequestPayload sendLinkAccountStatusRequestPayload = (SendLinkAccountStatusRequestPayload) fVar;
                    d dVar6 = (d) this;
                    str4.getClass();
                    try {
                        dVar6.J(sendLinkAccountStatusRequestPayload, str4, swiggyLynxWebView);
                        return;
                    } catch (Exception e9) {
                        w.l("PaymentCorePlugin", e9);
                        d.K(swiggyLynxWebView, str4, e9);
                        return;
                    }
                }
                if (!Intrinsics.e(dVar, a.f65551h)) {
                    return;
                }
                fVar.getClass();
                StoreOrderInfoPayload storeOrderInfoPayload = (StoreOrderInfoPayload) fVar;
                d dVar7 = (d) this;
                str4.getClass();
                if (!Intrinsics.e(storeOrderInfoPayload.b, "dineout")) {
                    return;
                }
                try {
                    String string = storeOrderInfoPayload.f65591a.toString();
                    JSONObject jSONObject = new JSONObject(string).getJSONArray("orders").getJSONObject(0);
                    String metadata = null;
                    String string2 = jSONObject != null ? jSONObject.getString("order_id") : null;
                    Object objA = m.t().a(string, in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                    objA.getClass();
                    List orders = ((in.swiggy.android.tejas.feature.order.model.network.serialized.d) objA).getOrders();
                    if (orders != null && (aVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.a) CollectionsKt.W(0, orders)) != null && (orderJobs = aVar.getOrderJobs()) != null && (bVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.b) CollectionsKt.W(0, orderJobs)) != null) {
                        metadata = bVar.getMetadata();
                    }
                    j jVar = (j) m.t().a(metadata, j.class);
                    String str7 = (jVar == null || (storeInfo3 = jVar.getStoreInfo()) == null || (name = storeInfo3.getName()) == null) ? "" : name;
                    String str8 = (jVar == null || (storeInfo2 = jVar.getStoreInfo()) == null || (area = storeInfo2.getArea()) == null) ? "" : area;
                    String str9 = (jVar == null || (storeInfo = jVar.getStoreInfo()) == null || (id = storeInfo.getId()) == null || (strValueOf = String.valueOf(id.longValue())) == null) ? "" : strValueOf;
                    SharedPreferences sharedPreferences2 = dVar7.f65555f;
                    in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String str10 = storeOrderInfoPayload.f65592c;
                    if (string2 == null) {
                        string2 = "";
                    }
                    String strT = ((in.swiggy.android.repositories.saveablecontexts.f) dVar7.p).t();
                    if (strT == null) {
                        str2 = "lastPaymentData";
                        str3 = "";
                    } else {
                        str2 = "lastPaymentData";
                        str3 = strT;
                    }
                    e.P(sharedPreferences2, str2, cVarT.c(new PaymentSuccessData(str7, str8, jCurrentTimeMillis, str10, str9, string2, str3)));
                    com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                    str = str4;
                    try {
                        swiggyLynxWebView.b(str, 0, null, aVar4, aVar4.serializer());
                    } catch (Exception e10) {
                        e = e10;
                        w.l("PaymentCorePlugin", e);
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Failed to store order info";
                        }
                        com.swiggy.lynx.model.response.a aVar5 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.a(str, 1, message, aVar5, aVar5.serializer());
                    }
                } catch (Exception e11) {
                    e = e11;
                    str = str4;
                }
            }
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    default void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    default void c() {
    }

    @Override // com.swiggy.lynx.plugin.a
    default boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        return false;
    }

    @Override // com.swiggy.lynx.plugin.a
    default void onActivityResult(int i2, int i3, Intent intent) {
    }
}
