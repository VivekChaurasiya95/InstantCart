package in.swiggy.android.accounts.servicelines;

import android.text.Spanned;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.accounts.viewmodel.i0;
import in.swiggy.android.accounts.viewmodel.l0;
import in.swiggy.android.analytics_sdk.data.RefundsState;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements in.swiggy.android.tejas.oldapi.d, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29635a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f29636c;

    public /* synthetic */ b(c cVar, r rVar) {
        this.f29635a = 0;
        this.f29636c = cVar;
        this.b = rVar;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        this.b.m(this.f29636c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) {
        List<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.d> orderGroups;
        int i2;
        boolean z;
        int i3;
        l0 l0Var;
        Boolean boolValueOf;
        ArrayList arrayList;
        RefundsState refundsState;
        boolean z2;
        boolean z3;
        int i4 = this.f29635a;
        r rVar = this.b;
        switch (i4) {
            case 0:
                c cVar = this.f29636c;
                boolean z4 = cVar.w;
                in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e eVar = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e) aVar.getData();
                cVar.r = eVar != null ? eVar.getCount() : null;
                in.swiggy.android.mvvm.services.k kVar = cVar.f29666a;
                ArrayList arrayList2 = cVar.f29676l;
                ArrayList arrayList3 = cVar.f29675k;
                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e eVar2 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e) aVar.getData();
                List orderGroups2 = eVar2 != null ? eVar2.getOrderGroups() : null;
                int i5 = 1;
                cVar.s = orderGroups2 != null ? !orderGroups2.isEmpty() : false;
                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e eVar3 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e) aVar.getData();
                if (eVar3 != null && (orderGroups = eVar3.getOrderGroups()) != null) {
                    for (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.d dVar : orderGroups) {
                        if (Intrinsics.e(dVar.getOrderType(), "DASH") || Intrinsics.e(dVar.getOrderType(), "HANDPICKED") || Intrinsics.e(dVar.getOrderType(), "INSTAMAX") || Intrinsics.e(dVar.getOrderType(), "INSANELYGOOD")) {
                            int i6 = i5;
                            in.swiggy.android.tejas.oldapi.network.responses.orderhistory.c orderDataV2 = dVar.getOrderDataV2();
                            if (orderDataV2 != null) {
                                cVar.q = dVar.getCreationTime();
                                in.swiggy.android.accounts.servicelines.responsehandler.d dVar2 = (in.swiggy.android.accounts.servicelines.responsehandler.d) cVar.p;
                                if (dVar2.d(orderDataV2)) {
                                    i2 = i6;
                                    if (dVar2.d(orderDataV2)) {
                                        i0 i0VarB = dVar2.b(cVar, orderDataV2, dVar.getOrderId(), dVar.getHistoryStatus(), dVar.getCreationTime(), BusinessLine.Instamart);
                                        cVar.f().injectMembers(i0VarB);
                                        i0VarB.init();
                                        arrayList2.add(i0VarB);
                                    }
                                } else {
                                    i2 = i6;
                                    in.swiggy.android.accounts.viewmodel.q qVarA = dVar2.a(cVar, orderDataV2, dVar.getOrderId(), dVar.getHistoryStatus(), dVar.getCreationTime(), dVar.getStatusCard(), BusinessLine.Instamart);
                                    cVar.a().injectMembers(qVarA);
                                    qVarA.init();
                                    arrayList3.add(qVarA);
                                }
                            } else {
                                i2 = i6;
                                in.swiggy.android.tejas.feature.order.model.network.q refundDetails = dVar.getRefundDetails();
                                in.swiggy.android.tejas.feature.order.model.network.serialized.d orderResponseBody = dVar.getOrderResponseBody();
                                if (orderResponseBody != null) {
                                    in.swiggy.android.tejas.feature.order.model.network.m mVarTransform = cVar.t.transform(orderResponseBody);
                                    in.swiggy.android.tejas.feature.orderdetails.c cVar2 = cVar.u;
                                    in.swiggy.android.tejas.feature.order.model.network.o oVar = new in.swiggy.android.tejas.feature.order.model.network.o(mVarTransform, refundDetails, dVar);
                                    cVar2.getClass();
                                    DashOrderDetails dashOrderDetailsC = in.swiggy.android.tejas.feature.orderdetails.c.c(oVar);
                                    if (dashOrderDetailsC != null) {
                                        cVar.q = dashOrderDetailsC.getOrderCreationTime();
                                        in.swiggy.android.tejas.feature.order.model.network.n body = mVarTransform.getBody();
                                        List paymentInfo = body != null ? body.getPaymentInfo() : null;
                                        if (dashOrderDetailsC.getStatus() == 14 || dashOrderDetailsC.getStatus() == 15 || dashOrderDetailsC.getStatus() == 17) {
                                            String dropAddressString = dashOrderDetailsC.getDropAddressString();
                                            String pickupAddressName = dashOrderDetailsC.getPickupAddressName();
                                            if (pickupAddressName == null) {
                                                pickupAddressName = kVar.getString(in.swiggy.android.accounts.h.purchase_request_label);
                                            }
                                            String area = (dashOrderDetailsC.getType() == 5 && z4) ? null : dashOrderDetailsC.getArea();
                                            double amount = dashOrderDetailsC.getAmount();
                                            List structuredItems = dashOrderDetailsC.getStructuredItems();
                                            List unstructuredItems = dashOrderDetailsC.getUnstructuredItems();
                                            List[] listArr = new List[2];
                                            listArr[0] = structuredItems;
                                            listArr[i2] = unstructuredItems;
                                            Spanned spannedD = s.d(listArr);
                                            long orderCreationTime = dashOrderDetailsC.getOrderCreationTime() / 1000;
                                            boolean isStructured = dashOrderDetailsC.getIsStructured();
                                            boolean isNoRush = dashOrderDetailsC.getIsNoRush();
                                            String historyStatus = dVar.getHistoryStatus();
                                            int type = dashOrderDetailsC.getType();
                                            if (refundDetails == null || !dashOrderDetailsC.getIsRefundInitiated()) {
                                                z = z4;
                                                i3 = 2;
                                                l0Var = null;
                                            } else {
                                                if (paymentInfo != null) {
                                                    List list = paymentInfo;
                                                    if ((list instanceof Collection) && list.isEmpty()) {
                                                        z3 = i2;
                                                    } else {
                                                        Iterator it = list.iterator();
                                                        while (true) {
                                                            if (!it.hasNext()) {
                                                                z3 = i2;
                                                            } else if (!Intrinsics.e(((in.swiggy.android.tejas.feature.order.model.network.p) it.next()).getPaymentMethod(), "Cash")) {
                                                                z3 = 0;
                                                            }
                                                        }
                                                    }
                                                    boolValueOf = Boolean.valueOf(z3);
                                                } else {
                                                    boolValueOf = null;
                                                }
                                                if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                                                    l0Var = null;
                                                    z = z4;
                                                    i3 = 2;
                                                } else {
                                                    if (paymentInfo != null) {
                                                        arrayList = new ArrayList();
                                                        for (Object obj2 : paymentInfo) {
                                                            in.swiggy.android.tejas.feature.order.model.network.p pVar = (in.swiggy.android.tejas.feature.order.model.network.p) obj2;
                                                            int i7 = i2;
                                                            if (Intrinsics.e(pVar.getPaymentStatus(), "REFUND_INITIATED")) {
                                                                z2 = z4;
                                                            } else {
                                                                z2 = z4;
                                                                if (Intrinsics.e(pVar.getPaymentStatus(), "REFUNDED") || Intrinsics.e(pVar.getPaymentStatus(), "REFUND_FAILED")) {
                                                                }
                                                                i2 = i7;
                                                                z4 = z2;
                                                            }
                                                            arrayList.add(obj2);
                                                            i2 = i7;
                                                            z4 = z2;
                                                        }
                                                    } else {
                                                        arrayList = null;
                                                    }
                                                    z = z4;
                                                    int i8 = i2;
                                                    String strL = "";
                                                    if (arrayList != null) {
                                                        int i9 = 0;
                                                        for (Object obj3 : arrayList) {
                                                            int i10 = i9 + 1;
                                                            if (i9 < 0) {
                                                                a0.p();
                                                                throw null;
                                                            }
                                                            strL = com.airbnb.lottie.compose.a.l(strL, ((in.swiggy.android.tejas.feature.order.model.network.p) obj3).getTransactionId());
                                                            if (i9 < arrayList.size() - 1) {
                                                                strL = com.airbnb.lottie.compose.a.l(strL, ",");
                                                            }
                                                            i9 = i10;
                                                        }
                                                    }
                                                    String str = strL;
                                                    if (paymentInfo != null) {
                                                        Iterator it2 = paymentInfo.iterator();
                                                        int i11 = 0;
                                                        while (true) {
                                                            if (it2.hasNext()) {
                                                                Object next = it2.next();
                                                                int i12 = i11 + 1;
                                                                if (i11 < 0) {
                                                                    a0.p();
                                                                    throw null;
                                                                }
                                                                in.swiggy.android.tejas.feature.order.model.network.p pVar2 = (in.swiggy.android.tejas.feature.order.model.network.p) next;
                                                                if (Intrinsics.e(pVar2.getPaymentStatus(), "REFUND_INITIATED") || Intrinsics.e(pVar2.getPaymentStatus(), "REFUND_FAILED")) {
                                                                    refundsState = RefundsState.PROCESSING;
                                                                } else {
                                                                    i11 = i12;
                                                                }
                                                            } else {
                                                                refundsState = RefundsState.COMPLETED;
                                                            }
                                                        }
                                                    } else {
                                                        refundsState = RefundsState.COMPLETED;
                                                    }
                                                    i2 = i8;
                                                    c cVar3 = cVar;
                                                    i3 = 2;
                                                    l0 l0Var2 = new l0(refundsState, cVar3, (in.swiggy.android.tejas.feature.order.history.model.a) null, str, cVar.b(), new a(cVar, dashOrderDetailsC, i2));
                                                    cVar = cVar3;
                                                    l0Var = l0Var2;
                                                }
                                            }
                                            in.swiggy.android.tejas.oldapi.network.responses.orderhistory.c orderDataV3 = dVar.getOrderDataV2();
                                            i0 i0Var = new i0(dropAddressString, null, pickupAddressName, area, null, amount, spannedD, orderCreationTime, false, isStructured, false, null, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, cVar.h(), isNoRush, historyStatus, false, Boolean.FALSE, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), new a(cVar, dashOrderDetailsC, i3), new in.swiggy.address.searchLocation.ui.addressComponent.e(23), new in.swiggy.android.accounts.components.ui.header.f(7), null, new in.swiggy.address.searchLocation.ui.addressComponent.e(24), null, type, null, l0Var, null, null, null, null, BusinessLine.Instamart, orderDataV3 != null ? orderDataV3.getBusinessLine() : null, null, null, null, -360710142, 57);
                                            cVar.f().injectMembers(i0Var);
                                            i0Var.init();
                                            arrayList2.add(i0Var);
                                        } else {
                                            String dropAddressString2 = dashOrderDetailsC.getDropAddressString();
                                            String pickupAddressName2 = dashOrderDetailsC.getPickupAddressName();
                                            if (pickupAddressName2 == null) {
                                                pickupAddressName2 = kVar.getString(in.swiggy.android.accounts.h.purchase_request_label);
                                            }
                                            String str2 = pickupAddressName2;
                                            String area2 = (dashOrderDetailsC.getType() == 5 && z4) ? null : dashOrderDetailsC.getArea();
                                            double amount2 = dashOrderDetailsC.getAmount();
                                            long orderCreationTime2 = dashOrderDetailsC.getOrderCreationTime() / 1000;
                                            List structuredItems2 = dashOrderDetailsC.getStructuredItems();
                                            List unstructuredItems2 = dashOrderDetailsC.getUnstructuredItems();
                                            List[] listArr2 = new List[2];
                                            listArr2[0] = structuredItems2;
                                            listArr2[i2] = unstructuredItems2;
                                            Spanned spannedD2 = s.d(listArr2);
                                            boolean isStructured2 = dashOrderDetailsC.getIsStructured();
                                            boolean isNoRush2 = dashOrderDetailsC.getIsNoRush();
                                            a aVar2 = new a(cVar, dashOrderDetailsC, 3);
                                            a aVar3 = new a(cVar, dashOrderDetailsC, 4);
                                            a aVar4 = new a(dashOrderDetailsC, cVar);
                                            String historyStatus2 = dVar.getHistoryStatus();
                                            int type2 = dashOrderDetailsC.getType();
                                            in.swiggy.android.tejas.oldapi.network.responses.orderhistory.i statusCard = dVar.getStatusCard();
                                            in.swiggy.android.tejas.oldapi.network.responses.orderhistory.c orderDataV4 = dVar.getOrderDataV2();
                                            String businessLine = orderDataV4 != null ? orderDataV4.getBusinessLine() : null;
                                            BusinessLine businessLine2 = BusinessLine.HOME;
                                            in.swiggy.android.accounts.viewmodel.q qVar = new in.swiggy.android.accounts.viewmodel.q(dropAddressString2, null, str2, area2, amount2, orderCreationTime2, spannedD2, false, isStructured2, isNoRush2, aVar2, aVar3, aVar4, historyStatus2, null, type2, null, null, null, statusCard, businessLine, null, 9338884);
                                            cVar.a().injectMembers(qVar);
                                            qVar.init();
                                            arrayList3.add(qVar);
                                        }
                                    }
                                }
                            }
                            z = z4;
                        } else {
                            z = z4;
                            i2 = i5;
                        }
                        i5 = i2;
                        z4 = z;
                    }
                }
                rVar.l(cVar);
                return;
            default:
                rVar.m(this.f29636c);
                return;
        }
    }

    public /* synthetic */ b(r rVar, c cVar, int i2) {
        this.f29635a = i2;
        this.b = rVar;
        this.f29636c = cVar;
    }
}
