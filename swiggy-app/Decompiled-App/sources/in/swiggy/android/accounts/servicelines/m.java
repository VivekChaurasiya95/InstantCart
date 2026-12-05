package in.swiggy.android.accounts.servicelines;

import android.text.Spanned;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.w;
import in.swiggy.android.accounts.viewmodel.i0;
import in.swiggy.android.accounts.viewmodel.l0;
import in.swiggy.android.analytics_sdk.data.RefundsState;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import in.swiggy.android.tejas.feature.orderdetails.PudoItemDetails;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements in.swiggy.android.tejas.oldapi.d, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29649a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f29650c;

    public /* synthetic */ m(p pVar, r rVar) {
        this.f29649a = 0;
        this.f29650c = pVar;
        this.b = rVar;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        this.b.m(this.f29650c);
    }

    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) throws Throwable {
        List<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.d> orderGroups;
        l0 l0Var;
        Boolean boolValueOf;
        Throwable th;
        ArrayList arrayList;
        RefundsState refundsState;
        boolean z;
        int i2 = this.f29649a;
        r rVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e eVar = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e) aVar.getData();
                Integer count = eVar != null ? eVar.getCount() : null;
                final p pVar = this.f29650c;
                pVar.q = count;
                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e eVar2 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e) aVar.getData();
                List orderGroups2 = eVar2 != null ? eVar2.getOrderGroups() : null;
                final int i3 = 1;
                final int i4 = 0;
                pVar.r = (orderGroups2 == null || orderGroups2.isEmpty() || orderGroups2.size() < 10) ? false : true;
                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e eVar3 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e) aVar.getData();
                if (eVar3 != null && (orderGroups = eVar3.getOrderGroups()) != null) {
                    for (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.d dVar : orderGroups) {
                        in.swiggy.android.tejas.feature.order.model.network.q refundDetails = dVar.getRefundDetails();
                        in.swiggy.android.tejas.feature.order.model.network.serialized.d orderResponseBody = dVar.getOrderResponseBody();
                        if (orderResponseBody != null) {
                            in.swiggy.android.tejas.feature.order.model.network.m mVarTransform = pVar.s.transform(orderResponseBody);
                            in.swiggy.android.tejas.feature.orderdetails.c cVar = pVar.t;
                            in.swiggy.android.tejas.feature.order.model.network.o oVar = new in.swiggy.android.tejas.feature.order.model.network.o(mVarTransform, refundDetails, dVar);
                            cVar.getClass();
                            final DashOrderDetails dashOrderDetailsC = in.swiggy.android.tejas.feature.orderdetails.c.c(oVar);
                            if (dashOrderDetailsC != null) {
                                pVar.p = dashOrderDetailsC.getOrderCreationTime();
                                in.swiggy.android.tejas.feature.order.model.network.n body = mVarTransform.getBody();
                                List paymentInfo = body != null ? body.getPaymentInfo() : null;
                                String type = !dashOrderDetailsC.getPudoItems().isEmpty() ? ((PudoItemDetails) CollectionsKt.U(dashOrderDetailsC.getPudoItems())).getType() : pVar.f29666a.getString(in.swiggy.android.accounts.h.swiggy_go_order);
                                String strM = w.m(dashOrderDetailsC.getPickupAddressName(), " → ", dashOrderDetailsC.getDropAddressName());
                                final int i5 = 2;
                                if (dashOrderDetailsC.getStatus() == 14 || dashOrderDetailsC.getStatus() == 15 || dashOrderDetailsC.getStatus() == 17) {
                                    String dropAddressString = dashOrderDetailsC.getDropAddressString();
                                    double amount = dashOrderDetailsC.getAmount();
                                    Spanned spannedD = s.d(dashOrderDetailsC.getStructuredItems(), dashOrderDetailsC.getUnstructuredItems());
                                    long orderCreationTime = dashOrderDetailsC.getOrderCreationTime() / 1000;
                                    boolean isNoRush = dashOrderDetailsC.getIsNoRush();
                                    String historyStatus = dVar.getHistoryStatus();
                                    String pudoAmount = dashOrderDetailsC.getPudoAmount();
                                    int type2 = dashOrderDetailsC.getType();
                                    if (refundDetails == null || !dashOrderDetailsC.getIsRefundInitiated()) {
                                        l0Var = null;
                                    } else {
                                        if (paymentInfo != null) {
                                            List list = paymentInfo;
                                            if ((list instanceof Collection) && list.isEmpty()) {
                                                z = true;
                                            } else {
                                                Iterator it = list.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        z = true;
                                                    } else if (!Intrinsics.e(((in.swiggy.android.tejas.feature.order.model.network.p) it.next()).getPaymentMethod(), "Cash")) {
                                                        z = false;
                                                    }
                                                }
                                            }
                                            boolValueOf = Boolean.valueOf(z);
                                        } else {
                                            boolValueOf = null;
                                        }
                                        if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                                            l0Var = null;
                                        } else {
                                            if (paymentInfo != null) {
                                                arrayList = new ArrayList();
                                                for (Object obj2 : paymentInfo) {
                                                    in.swiggy.android.tejas.feature.order.model.network.p pVar2 = (in.swiggy.android.tejas.feature.order.model.network.p) obj2;
                                                    if (Intrinsics.e(pVar2.getPaymentStatus(), "REFUND_INITIATED") || Intrinsics.e(pVar2.getPaymentStatus(), "REFUNDED") || Intrinsics.e(pVar2.getPaymentStatus(), "REFUND_FAILED")) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                                th = null;
                                            } else {
                                                th = null;
                                                arrayList = null;
                                            }
                                            String strL = "";
                                            if (arrayList != null) {
                                                int i6 = 0;
                                                for (Object obj3 : arrayList) {
                                                    int i7 = i6 + 1;
                                                    if (i6 < 0) {
                                                        a0.p();
                                                        throw th;
                                                    }
                                                    strL = com.airbnb.lottie.compose.a.l(strL, ((in.swiggy.android.tejas.feature.order.model.network.p) obj3).getTransactionId());
                                                    if (i6 < arrayList.size() - 1) {
                                                        strL = com.airbnb.lottie.compose.a.l(strL, ",");
                                                    }
                                                    i6 = i7;
                                                }
                                            }
                                            String str = strL;
                                            if (paymentInfo != null) {
                                                Iterator it2 = paymentInfo.iterator();
                                                int i8 = 0;
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        Object next = it2.next();
                                                        int i9 = i8 + 1;
                                                        if (i8 < 0) {
                                                            a0.p();
                                                            throw th;
                                                        }
                                                        in.swiggy.android.tejas.feature.order.model.network.p pVar3 = (in.swiggy.android.tejas.feature.order.model.network.p) next;
                                                        if (Intrinsics.e(pVar3.getPaymentStatus(), "REFUND_INITIATED") || Intrinsics.e(pVar3.getPaymentStatus(), "REFUND_FAILED")) {
                                                            refundsState = RefundsState.PROCESSING;
                                                        } else {
                                                            i8 = i9;
                                                        }
                                                    } else {
                                                        refundsState = RefundsState.COMPLETED;
                                                    }
                                                }
                                            } else {
                                                refundsState = RefundsState.COMPLETED;
                                            }
                                            l0Var = new l0(refundsState, pVar, (in.swiggy.android.tejas.feature.order.history.model.a) null, str, pVar.b(), new Function0() { // from class: in.swiggy.android.accounts.servicelines.n
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    int i10 = i4;
                                                    DashOrderDetails dashOrderDetails = dashOrderDetailsC;
                                                    p pVar4 = pVar;
                                                    switch (i10) {
                                                        case 0:
                                                            ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).X(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                            break;
                                                        case 1:
                                                            ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).W(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                            break;
                                                        case 2:
                                                            ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).W(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                            break;
                                                        case 3:
                                                            in.swiggy.android.accounts.fragmentservices.interfaces.a aVar2 = pVar4.f29667c;
                                                            in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar2;
                                                            fVar.e0(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                            break;
                                                        default:
                                                            ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).V(dashOrderDetails.getOrderId(), false);
                                                            break;
                                                    }
                                                    return Unit.f87273a;
                                                }
                                            });
                                        }
                                    }
                                    i0 i0Var = new i0(dropAddressString, null, type, strM, null, amount, spannedD, orderCreationTime, false, true, false, null, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, pVar.h(), isNoRush, historyStatus, false, null, null, new Function0() { // from class: in.swiggy.android.accounts.servicelines.n
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i10 = i3;
                                            DashOrderDetails dashOrderDetails = dashOrderDetailsC;
                                            p pVar4 = pVar;
                                            switch (i10) {
                                                case 0:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).X(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                case 1:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).W(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                case 2:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).W(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                case 3:
                                                    in.swiggy.android.accounts.fragmentservices.interfaces.a aVar2 = pVar4.f29667c;
                                                    in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar2;
                                                    fVar.e0(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                default:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).V(dashOrderDetails.getOrderId(), false);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, new in.swiggy.address.searchLocation.ui.addressComponent.e(29), new in.swiggy.android.accounts.components.ui.header.f(10), null, new o(0), pudoAmount, type2, null, l0Var, null, null, null, null, null, null, null, null, null, -393347070, 63);
                                    pVar.f().injectMembers(i0Var);
                                    i0Var.init();
                                    pVar.f29676l.add(i0Var);
                                } else {
                                    final int i10 = 3;
                                    final int i11 = 4;
                                    in.swiggy.android.accounts.viewmodel.q qVar = new in.swiggy.android.accounts.viewmodel.q(dashOrderDetailsC.getDropAddressString(), null, type, strM, dashOrderDetailsC.getAmount(), dashOrderDetailsC.getOrderCreationTime() / 1000, s.d(dashOrderDetailsC.getStructuredItems(), dashOrderDetailsC.getUnstructuredItems()), false, true, dashOrderDetailsC.getIsNoRush(), new Function0() { // from class: in.swiggy.android.accounts.servicelines.n
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i12 = i5;
                                            DashOrderDetails dashOrderDetails = dashOrderDetailsC;
                                            p pVar4 = pVar;
                                            switch (i12) {
                                                case 0:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).X(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                case 1:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).W(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                case 2:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).W(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                case 3:
                                                    in.swiggy.android.accounts.fragmentservices.interfaces.a aVar2 = pVar4.f29667c;
                                                    in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar2;
                                                    fVar.e0(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                default:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).V(dashOrderDetails.getOrderId(), false);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, new Function0() { // from class: in.swiggy.android.accounts.servicelines.n
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i12 = i10;
                                            DashOrderDetails dashOrderDetails = dashOrderDetailsC;
                                            p pVar4 = pVar;
                                            switch (i12) {
                                                case 0:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).X(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                case 1:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).W(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                case 2:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).W(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                case 3:
                                                    in.swiggy.android.accounts.fragmentservices.interfaces.a aVar2 = pVar4.f29667c;
                                                    in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar2;
                                                    fVar.e0(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                default:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).V(dashOrderDetails.getOrderId(), false);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, new Function0() { // from class: in.swiggy.android.accounts.servicelines.n
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i12 = i11;
                                            DashOrderDetails dashOrderDetails = dashOrderDetailsC;
                                            p pVar4 = pVar;
                                            switch (i12) {
                                                case 0:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).X(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                case 1:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).W(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                case 2:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).W(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                case 3:
                                                    in.swiggy.android.accounts.fragmentservices.interfaces.a aVar2 = pVar4.f29667c;
                                                    in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar2;
                                                    fVar.e0(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                                                    break;
                                                default:
                                                    ((in.swiggy.android.accounts.fragmentservices.impl.f) pVar4.f29667c).V(dashOrderDetails.getOrderId(), false);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, dVar.getHistoryStatus(), dashOrderDetailsC.getPudoAmount(), dashOrderDetailsC.getType(), null, null, null, null, null, null, 16646148);
                                    pVar.a().injectMembers(qVar);
                                    qVar.init();
                                    pVar.f29675k.add(qVar);
                                }
                            }
                        }
                    }
                }
                rVar.l(pVar);
                return;
            default:
                rVar.m(this.f29650c);
                return;
        }
    }

    public /* synthetic */ m(r rVar, p pVar, int i2) {
        this.f29649a = i2;
        this.b = rVar;
        this.f29650c = pVar;
    }
}
