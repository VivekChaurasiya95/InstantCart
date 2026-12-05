package in.swiggy.android.accounts.servicelines;

import android.text.Html;
import android.text.Spanned;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.accounts.viewmodel.i0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.tejas.feature.order.model.network.DashBrandInfo;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderItemDetails;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements in.swiggy.android.tejas.oldapi.d, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29637a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f29638c;

    public /* synthetic */ d(f fVar, r rVar) {
        this.f29637a = 0;
        this.f29638c = fVar;
        this.b = rVar;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        this.b.m(this.f29638c);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0281  */
    /* JADX WARN: Code duplicated, block: B:67:0x0181  */
    /* JADX WARN: Code duplicated, block: B:70:0x019d A[LOOP:2: B:68:0x0197->B:70:0x019d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fe A[LOOP:3: B:82:0x01f8->B:84:0x01fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x0217  */
    /* JADX WARN: Code duplicated, block: B:90:0x021a  */
    /* JADX WARN: Code duplicated, block: B:93:0x025d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0260  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) {
        List<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.d> orderGroups;
        int i2;
        String str;
        String area;
        Iterator it;
        int count;
        DashOrderItemDetails dashOrderItemDetails;
        String name;
        boolean z;
        boolean z2;
        Iterator it2;
        int count2;
        Integer numValueOf;
        int noOfItems;
        List brandInfo;
        int i3 = this.f29637a;
        r rVar = this.b;
        switch (i3) {
            case 0:
                in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e eVar = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e) aVar.getData();
                Integer count3 = eVar != null ? eVar.getCount() : null;
                f fVar = this.f29638c;
                fVar.r = count3;
                in.swiggy.android.mvvm.services.k kVar = fVar.f29666a;
                ArrayList arrayList = fVar.f29676l;
                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e eVar2 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e) aVar.getData();
                if (eVar2 != null && (orderGroups = eVar2.getOrderGroups()) != null) {
                    for (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.d dVar : orderGroups) {
                        if (Intrinsics.e(dVar.getOrderType(), VoucherItemKt.DINEOUT)) {
                            in.swiggy.android.tejas.oldapi.network.responses.orderhistory.c orderDataV2 = dVar.getOrderDataV2();
                            if (orderDataV2 != null) {
                                fVar.q = dVar.getCreationTime();
                                in.swiggy.android.accounts.servicelines.responsehandler.d dVar2 = (in.swiggy.android.accounts.servicelines.responsehandler.d) fVar.p;
                                if (!dVar2.d(orderDataV2)) {
                                    in.swiggy.android.accounts.viewmodel.q qVarA = dVar2.a(fVar, orderDataV2, dVar.getOrderId(), dVar.getHistoryStatus(), dVar.getCreationTime(), dVar.getStatusCard(), BusinessLine.Dineout);
                                    fVar.a().injectMembers(qVarA);
                                    qVarA.init();
                                    fVar.f29675k.add(qVarA);
                                } else if (dVar2.d(orderDataV2)) {
                                    i0 i0VarB = dVar2.b(fVar, orderDataV2, dVar.getOrderId(), dVar.getHistoryStatus(), dVar.getCreationTime(), BusinessLine.Dineout);
                                    fVar.f().injectMembers(i0VarB);
                                    i0VarB.init();
                                    arrayList.add(i0VarB);
                                }
                            } else {
                                in.swiggy.android.tejas.feature.order.model.network.q refundDetails = dVar.getRefundDetails();
                                in.swiggy.android.tejas.feature.order.model.network.serialized.d orderResponseBody = dVar.getOrderResponseBody();
                                if (orderResponseBody != null) {
                                    in.swiggy.android.tejas.feature.order.model.network.m mVarTransform = fVar.s.transform(orderResponseBody);
                                    in.swiggy.android.tejas.feature.orderdetails.c cVar = fVar.t;
                                    in.swiggy.android.tejas.feature.order.model.network.o oVar = new in.swiggy.android.tejas.feature.order.model.network.o(mVarTransform, refundDetails, dVar);
                                    cVar.getClass();
                                    DashOrderDetails dashOrderDetailsC = in.swiggy.android.tejas.feature.orderdetails.c.c(oVar);
                                    if (dashOrderDetailsC != null) {
                                        fVar.q = dashOrderDetailsC.getOrderCreationTime();
                                        if (dashOrderDetailsC.getStatus() == 20 || dashOrderDetailsC.getStatus() == 2 || dashOrderDetailsC.getStatus() == 15 || dashOrderDetailsC.getStatus() == 17) {
                                            String pickupAddressName = dashOrderDetailsC.getPickupAddressName();
                                            if (pickupAddressName == null) {
                                                pickupAddressName = kVar.getString(in.swiggy.android.accounts.h.purchase_request_label);
                                            }
                                            boolean z3 = Intrinsics.e(dashOrderDetailsC.getDealCategory(), "Prebook-Prepaid") && Intrinsics.e(dashOrderDetailsC.getRawMetaType(), VoucherItemKt.DINEOUT);
                                            String dropAddressString = dashOrderDetailsC.getDropAddressString();
                                            if (!z3 || (brandInfo = dashOrderDetailsC.getBrandInfo()) == null) {
                                                i2 = 0;
                                            } else {
                                                ArrayList arrayList2 = new ArrayList();
                                                Iterator it3 = brandInfo.iterator();
                                                while (it3.hasNext()) {
                                                    String name2 = ((DashBrandInfo) it3.next()).getName();
                                                    if (name2 != null) {
                                                        arrayList2.add(name2);
                                                    }
                                                }
                                                i2 = 0;
                                                String strB0 = CollectionsKt.b0(arrayList2, ", ", null, null, null, 62);
                                                if (strB0.length() <= 0) {
                                                    strB0 = null;
                                                }
                                                if (strB0 != null) {
                                                    str = strB0;
                                                }
                                                if (z3) {
                                                    it2 = CollectionsKt.j0(dashOrderDetailsC.getUnstructuredItems(), dashOrderDetailsC.getStructuredItems()).iterator();
                                                    count2 = i2;
                                                    while (it2.hasNext()) {
                                                        count2 += ((DashOrderItemDetails) it2.next()).getCount();
                                                    }
                                                    numValueOf = Integer.valueOf(count2);
                                                    if (count2 <= 0) {
                                                        numValueOf = null;
                                                    }
                                                    if (numValueOf != null) {
                                                        noOfItems = numValueOf.intValue();
                                                    } else {
                                                        noOfItems = dashOrderDetailsC.getNoOfItems();
                                                    }
                                                    area = kVar.g(new Object[]{Integer.valueOf(noOfItems)}, in.swiggy.android.accounts.g.vouchers_count, noOfItems);
                                                } else {
                                                    area = dashOrderDetailsC.getArea();
                                                }
                                                String str2 = area;
                                                String ticketStatus = dashOrderDetailsC.getTicketStatus();
                                                double amount = dashOrderDetailsC.getAmount();
                                                List structuredItems = dashOrderDetailsC.getStructuredItems();
                                                List unstructuredItems = dashOrderDetailsC.getUnstructuredItems();
                                                List[] listArr = new List[2];
                                                listArr[i2] = structuredItems;
                                                listArr[1] = unstructuredItems;
                                                ArrayList arrayListR = b0.r(x.S(listArr));
                                                it = arrayListR.iterator();
                                                count = i2;
                                                while (it.hasNext()) {
                                                    count += ((DashOrderItemDetails) it.next()).getCount();
                                                }
                                                dashOrderItemDetails = (DashOrderItemDetails) CollectionsKt.firstOrNull(arrayListR);
                                                if (dashOrderItemDetails != null) {
                                                    name = dashOrderItemDetails.getName();
                                                } else {
                                                    name = null;
                                                }
                                                if (name == null) {
                                                    name = "";
                                                }
                                                Spanned spannedFromHtml = Html.fromHtml(name + " x " + count);
                                                spannedFromHtml.getClass();
                                                ArrayList arrayListJ0 = CollectionsKt.j0(dashOrderDetailsC.getUnstructuredItems(), dashOrderDetailsC.getStructuredItems());
                                                long orderCreationTime = dashOrderDetailsC.getOrderCreationTime() / 1000;
                                                boolean isStructured = dashOrderDetailsC.getIsStructured();
                                                String historyStatus = dVar.getHistoryStatus();
                                                if (dashOrderDetailsC.getStatus() == 17) {
                                                    z = 1;
                                                } else {
                                                    z = i2;
                                                }
                                                if (dashOrderDetailsC.getStatus() == 20 || dashOrderDetailsC.getTotalDiscountAmount() == null) {
                                                    z2 = i2;
                                                } else {
                                                    Double totalDiscountAmount = dashOrderDetailsC.getTotalDiscountAmount();
                                                    totalDiscountAmount.getClass();
                                                    if (totalDiscountAmount.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                                        z2 = 1;
                                                    } else {
                                                        z2 = i2;
                                                    }
                                                }
                                                i0 i0Var = new i0(dropAddressString, null, str, str2, ticketStatus, amount, spannedFromHtml, orderCreationTime, false, isStructured, false, null, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fVar.h(), false, historyStatus, z, Boolean.valueOf(z2), dashOrderDetailsC.getTotalDiscountAmount(), new e(dashOrderDetailsC, fVar), new in.swiggy.address.searchLocation.ui.addressComponent.e(25), new in.swiggy.android.accounts.components.ui.header.f(8), null, new e(fVar, dashOrderDetailsC), null, 0, null, null, dashOrderDetailsC.getTotalSavingsDiners(), dashOrderDetailsC.getIsPostDDROrder(), null, null, BusinessLine.Dineout, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE), arrayListJ0, null, null, -1635778558, 49);
                                                i0Var.p1 = dashOrderDetailsC.getRawMetaType();
                                                i0Var.y1 = dashOrderDetailsC.getDealCategory();
                                                i0Var.x1 = dVar.getOrderType();
                                                fVar.f().injectMembers(i0Var);
                                                i0Var.init();
                                                arrayList.add(i0Var);
                                            }
                                            str = pickupAddressName;
                                            if (z3) {
                                                it2 = CollectionsKt.j0(dashOrderDetailsC.getUnstructuredItems(), dashOrderDetailsC.getStructuredItems()).iterator();
                                                count2 = i2;
                                                while (it2.hasNext()) {
                                                    count2 += ((DashOrderItemDetails) it2.next()).getCount();
                                                }
                                                numValueOf = Integer.valueOf(count2);
                                                if (count2 <= 0) {
                                                    numValueOf = null;
                                                }
                                                if (numValueOf != null) {
                                                    noOfItems = numValueOf.intValue();
                                                } else {
                                                    noOfItems = dashOrderDetailsC.getNoOfItems();
                                                }
                                                area = kVar.g(new Object[]{Integer.valueOf(noOfItems)}, in.swiggy.android.accounts.g.vouchers_count, noOfItems);
                                            } else {
                                                area = dashOrderDetailsC.getArea();
                                            }
                                            String str3 = area;
                                            String ticketStatus2 = dashOrderDetailsC.getTicketStatus();
                                            double amount2 = dashOrderDetailsC.getAmount();
                                            List structuredItems2 = dashOrderDetailsC.getStructuredItems();
                                            List unstructuredItems2 = dashOrderDetailsC.getUnstructuredItems();
                                            List[] listArr2 = new List[2];
                                            listArr2[i2] = structuredItems2;
                                            listArr2[1] = unstructuredItems2;
                                            ArrayList arrayListR2 = b0.r(x.S(listArr2));
                                            it = arrayListR2.iterator();
                                            count = i2;
                                            while (it.hasNext()) {
                                                count += ((DashOrderItemDetails) it.next()).getCount();
                                            }
                                            dashOrderItemDetails = (DashOrderItemDetails) CollectionsKt.firstOrNull(arrayListR2);
                                            if (dashOrderItemDetails != null) {
                                                name = dashOrderItemDetails.getName();
                                            } else {
                                                name = null;
                                            }
                                            if (name == null) {
                                                name = "";
                                            }
                                            Spanned spannedFromHtml2 = Html.fromHtml(name + " x " + count);
                                            spannedFromHtml2.getClass();
                                            ArrayList arrayListJ1 = CollectionsKt.j0(dashOrderDetailsC.getUnstructuredItems(), dashOrderDetailsC.getStructuredItems());
                                            long orderCreationTime2 = dashOrderDetailsC.getOrderCreationTime() / 1000;
                                            boolean isStructured2 = dashOrderDetailsC.getIsStructured();
                                            String historyStatus2 = dVar.getHistoryStatus();
                                            if (dashOrderDetailsC.getStatus() == 17) {
                                                z = 1;
                                            } else {
                                                z = i2;
                                            }
                                            if (dashOrderDetailsC.getStatus() == 20) {
                                                z2 = i2;
                                            } else {
                                                z2 = i2;
                                            }
                                            i0 i0Var2 = new i0(dropAddressString, null, str, str3, ticketStatus2, amount2, spannedFromHtml2, orderCreationTime2, false, isStructured2, false, null, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fVar.h(), false, historyStatus2, z, Boolean.valueOf(z2), dashOrderDetailsC.getTotalDiscountAmount(), new e(dashOrderDetailsC, fVar), new in.swiggy.address.searchLocation.ui.addressComponent.e(25), new in.swiggy.android.accounts.components.ui.header.f(8), null, new e(fVar, dashOrderDetailsC), null, 0, null, null, dashOrderDetailsC.getTotalSavingsDiners(), dashOrderDetailsC.getIsPostDDROrder(), null, null, BusinessLine.Dineout, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE), arrayListJ1, null, null, -1635778558, 49);
                                            i0Var2.p1 = dashOrderDetailsC.getRawMetaType();
                                            i0Var2.y1 = dashOrderDetailsC.getDealCategory();
                                            i0Var2.x1 = dVar.getOrderType();
                                            fVar.f().injectMembers(i0Var2);
                                            i0Var2.init();
                                            arrayList.add(i0Var2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                rVar.l(fVar);
                break;
            default:
                rVar.m(this.f29638c);
                break;
        }
    }

    public /* synthetic */ d(r rVar, f fVar, int i2) {
        this.f29637a = i2;
        this.b = rVar;
        this.f29638c = fVar;
    }
}
