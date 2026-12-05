package in.swiggy.android.tejas.feature.orderdetails;

import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.tejas.feature.order.model.network.DashBill;
import in.swiggy.android.tejas.feature.order.model.network.DashBillWrapper;
import in.swiggy.android.tejas.feature.order.model.network.DashBilledItem;
import in.swiggy.android.tejas.feature.order.model.network.DashBilledParticular;
import in.swiggy.android.tejas.feature.order.model.network.DashBrandInfo;
import in.swiggy.android.tejas.feature.order.model.network.DashCharges;
import in.swiggy.android.tejas.feature.order.model.network.DashChargesType;
import in.swiggy.android.tejas.feature.order.model.network.DashDiscount;
import in.swiggy.android.tejas.feature.order.model.network.DashDiscountType;
import in.swiggy.android.tejas.feature.order.model.network.DashLocation;
import in.swiggy.android.tejas.feature.order.model.network.DashPackageDetails;
import in.swiggy.android.tejas.feature.order.model.network.DashStoreCategoryInfo;
import in.swiggy.android.tejas.feature.order.model.network.DashStoreInfo;
import in.swiggy.android.tejas.feature.order.model.network.MetaDeliveryDetail;
import in.swiggy.android.tejas.feature.order.model.network.e;
import in.swiggy.android.tejas.feature.order.model.network.g;
import in.swiggy.android.tejas.feature.order.model.network.h;
import in.swiggy.android.tejas.feature.order.model.network.i;
import in.swiggy.android.tejas.feature.order.model.network.j;
import in.swiggy.android.tejas.feature.order.model.network.k;
import in.swiggy.android.tejas.feature.order.model.network.l;
import in.swiggy.android.tejas.feature.order.model.network.m;
import in.swiggy.android.tejas.feature.order.model.network.n;
import in.swiggy.android.tejas.feature.order.model.network.o;
import in.swiggy.android.tejas.feature.order.model.network.p;
import in.swiggy.android.tejas.feature.order.model.network.q;
import in.swiggy.android.tejas.feature.order.model.network.r;
import in.swiggy.android.tejas.feature.order.model.network.t;
import in.swiggy.android.tejas.feature.order.model.network.u;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;
import in.swiggy.android.tejas.oldapi.network.responses.orderhistory.OrderHistoryDetailItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    public static final String TYPE_UNSTRUCTURED = "unstructure";

    public static LatLng a(Double d2, Double d3) {
        if (d2 == null || d3 == null) {
            return null;
        }
        return new LatLng(d2.doubleValue(), d3.doubleValue());
    }

    public static void b(ArrayList arrayList, ArrayList arrayList2, List list, HashMap map) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = gVar.getAddons().iterator();
            while (it2.hasNext()) {
                String name = ((in.swiggy.android.tejas.feature.order.model.network.b) it2.next()).getName();
                if (name != null) {
                    arrayList3.add(name);
                }
            }
            Iterator it3 = gVar.getVariants().iterator();
            while (it3.hasNext()) {
                String name2 = ((t) it3.next()).getName();
                if (name2 != null) {
                    arrayList4.add(name2);
                }
            }
            if (Intrinsics.e(gVar.getType(), TYPE_UNSTRUCTURED)) {
                arrayList2.add(new DashOrderItemDetails(gVar.getName(), gVar.getQuantity(), null, arrayList3, arrayList4, null, null));
            } else {
                u uVar = (u) map.get(gVar.getItemId());
                arrayList.add(new DashOrderItemDetails(gVar.getName(), gVar.getQuantity(), uVar != null ? Double.valueOf(uVar.a()) : null, arrayList3, arrayList4, uVar != null ? uVar.b() : null, gVar.getGuestCount()));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:145:0x0276  */
    /* JADX WARN: Code duplicated, block: B:279:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:382:0x067c  */
    public static DashOrderDetails c(o oVar) {
        n body;
        List<k> orders;
        int i2;
        char c2;
        in.swiggy.android.tejas.feature.order.model.network.c address;
        in.swiggy.android.tejas.feature.order.model.network.c address2;
        String name;
        String address3;
        DashStoreInfo storeInfo;
        String area;
        String area2;
        String annotation;
        in.swiggy.android.tejas.feature.order.model.network.c address4;
        LatLng latLng;
        String str;
        LatLng latLng2;
        DashStoreInfo storeInfo2;
        List<DashStoreCategoryInfo> categories;
        in.swiggy.android.tejas.feature.order.model.network.c address5;
        in.swiggy.android.tejas.feature.order.model.network.c address6;
        in.swiggy.android.tejas.feature.order.model.network.c address7;
        DashStoreInfo storeInfo3;
        DashLocation location;
        DashStoreInfo storeInfo4;
        DashStoreInfo storeInfo5;
        DashStoreInfo storeInfo6;
        List unpickedItems;
        List pickedItems;
        List<g> items;
        List items2;
        boolean z;
        String paymentType;
        boolean z2;
        Double value;
        String str2;
        Double d2;
        Double d3;
        Double d4;
        String str3;
        String strB0;
        String str4;
        String str5;
        ArrayList arrayList;
        List brandInfos;
        DashBillWrapper bill;
        DashBillWrapper bill2;
        DashBillWrapper bill3;
        DashBillWrapper bill4;
        DashStoreInfo storeInfo7;
        DashStoreInfo storeInfo8;
        List items3;
        List items4;
        DashBillWrapper bill5;
        List items5;
        DashBilledItem item;
        DashPackageDetails packageDetails;
        in.swiggy.android.tejas.feature.order.model.network.c dropAddress;
        in.swiggy.android.tejas.feature.order.model.network.c dropAddress2;
        in.swiggy.android.tejas.feature.order.model.network.c pickUpAddress;
        in.swiggy.android.tejas.feature.order.model.network.c pickUpAddress2;
        in.swiggy.android.tejas.feature.order.model.network.c pickUpAddress3;
        DashBillWrapper bill6;
        List charges;
        DashStoreInfo storeInfo9;
        DashBillWrapper bill7;
        List discounts;
        Boolean isStructured;
        n body2;
        List paymentInfo;
        p pVar;
        n body3;
        List paymentInfo2;
        n body4;
        List paymentInfo3;
        DashBillWrapper bill8;
        List<PaymentDetailUnit> billView;
        ArrayList arrayList2;
        in.swiggy.android.tejas.feature.order.model.network.c address8;
        DashBillWrapper bill9;
        List<DashBilledParticular> items6;
        e deDetails;
        e deDetails2;
        e deDetails3;
        e deDetails4;
        h location2;
        DashBillWrapper bill10;
        Double totalBill;
        i ctx;
        List items7;
        oVar.getClass();
        m mVarA = oVar.a();
        if (mVarA == null || (body = mVarA.getBody()) == null || (orders = body.getOrders()) == null) {
            return null;
        }
        for (k kVar : orders) {
            int size = kVar.getOrderJobs().size();
            for (int i3 = 0; i3 < size; i3++) {
                l lVar = (l) kVar.getOrderJobs().get(i3);
                String jobId = lVar.getJobId();
                if (jobId != null && (!Intrinsics.e(lVar.getStatus(), "CANCELLED") || (i3 == size - 1 && Intrinsics.e(lVar.getStatus(), "CANCELLED")))) {
                    a aVar = Companion;
                    String status = lVar.getStatus();
                    aVar.getClass();
                    int iA = a.a(status);
                    in.swiggy.android.tejas.oldapi.network.responses.orderhistory.d dVarC = oVar.c();
                    int iA2 = a.a(dVarC != null ? dVarC.getHistoryStatus() : null);
                    j metadata = lVar.getMetadata();
                    int size2 = (metadata == null || (items7 = metadata.getItems()) == null) ? 0 : items7.size();
                    j metadata2 = lVar.getMetadata();
                    String ticketStatus = (metadata2 == null || (ctx = metadata2.getCtx()) == null) ? null : ctx.getTicketStatus();
                    j metadata3 = lVar.getMetadata();
                    double dDoubleValue = (metadata3 == null || (bill10 = metadata3.getBill()) == null || (totalBill = bill10.getTotalBill()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : totalBill.doubleValue();
                    j metadata4 = lVar.getMetadata();
                    String orderTotal = metadata4 != null ? metadata4.getOrderTotal() : null;
                    long creationTime = lVar.getCreationTime();
                    r statusMeta = lVar.getStatusMeta();
                    LatLng latLngA = (statusMeta == null || (deDetails4 = statusMeta.getDeDetails()) == null || (location2 = deDetails4.getLocation()) == null) ? null : a(location2.getLatitude(), location2.getLongitude());
                    long updatedTime = lVar.getUpdatedTime();
                    r statusMeta2 = lVar.getStatusMeta();
                    boolean z3 = (statusMeta2 != null ? statusMeta2.getDeDetails() : null) != null;
                    r statusMeta3 = lVar.getStatusMeta();
                    String name2 = (statusMeta3 == null || (deDetails3 = statusMeta3.getDeDetails()) == null) ? null : deDetails3.getName();
                    r statusMeta4 = lVar.getStatusMeta();
                    String imageUrl = (statusMeta4 == null || (deDetails2 = statusMeta4.getDeDetails()) == null) ? null : deDetails2.getImageUrl();
                    r statusMeta5 = lVar.getStatusMeta();
                    String number = (statusMeta5 == null || (deDetails = statusMeta5.getDeDetails()) == null) ? null : deDetails.getNumber();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    l lVar2 = lVar;
                    HashMap map = new HashMap();
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    j metadata5 = lVar2.getMetadata();
                    if (metadata5 != null && (bill9 = metadata5.getBill()) != null && (items6 = bill9.getItems()) != null) {
                        for (DashBilledParticular dashBilledParticular : items6) {
                            DashBilledItem item2 = dashBilledParticular.getItem();
                            String id = item2 != null ? item2.getId() : null;
                            DashBill bill11 = dashBilledParticular.getBill();
                            Double price = bill11 != null ? bill11.getPrice() : null;
                            DashBill bill12 = dashBilledParticular.getBill();
                            Double quantity = bill12 != null ? bill12.getQuantity() : null;
                            if (id != null && price != null && quantity != null) {
                            }
                            size2 = size2;
                            ticketStatus = ticketStatus;
                            dDoubleValue = dDoubleValue;
                            creationTime = creationTime;
                        }
                    }
                    int i4 = size2;
                    String str6 = ticketStatus;
                    double d5 = dDoubleValue;
                    long j2 = creationTime;
                    j metadata6 = lVar2.getMetadata();
                    String type = metadata6 != null ? metadata6.getType() : null;
                    if (type != null) {
                        switch (type) {
                            case "HANDPICKED":
                                i2 = 5;
                                break;
                            case "INSTAMART":
                                i2 = 4;
                                break;
                            case "INSANELYGOOD":
                                i2 = 7;
                                break;
                            case "PUDO":
                                i2 = 3;
                                break;
                            case "INSTAMAX":
                                i2 = 6;
                                break;
                            case "CUSTOM":
                                i2 = 2;
                                break;
                            default:
                                i2 = 1;
                                break;
                        }
                    } else {
                        i2 = 1;
                    }
                    j metadata7 = lVar2.getMetadata();
                    if ("Home".equalsIgnoreCase((metadata7 == null || (address8 = metadata7.getAddress()) == null) ? null : address8.getAnnotation())) {
                        c2 = 1;
                    } else {
                        j metadata8 = lVar2.getMetadata();
                        if ("Work".equalsIgnoreCase((metadata8 == null || (address2 = metadata8.getAddress()) == null) ? null : address2.getAnnotation())) {
                            c2 = 2;
                        } else {
                            j metadata9 = lVar2.getMetadata();
                            c2 = "Friends and Family".equalsIgnoreCase((metadata9 == null || (address = metadata9.getAddress()) == null) ? null : address.getAnnotation()) ? (char) 4 : (char) 3;
                        }
                    }
                    ArrayList arrayList13 = new ArrayList();
                    ArrayList arrayList14 = new ArrayList();
                    j metadata10 = lVar2.getMetadata();
                    if (Intrinsics.e(metadata10 != null ? metadata10.getType() : null, OrderInfo.ORDER_TYPE_PUDO)) {
                        Iterator it = lVar2.getMetadata().getItems().iterator();
                        while (it.hasNext()) {
                            g gVar = (g) it.next();
                            DashPackageDetails packageDetails2 = gVar.getPackageDetails();
                            Iterator it2 = it;
                            u uVar = (u) map.get(gVar.getItemId());
                            arrayList9.add(new PudoItemDetails(packageDetails2 != null ? packageDetails2.getType() : null, packageDetails2 != null ? packageDetails2.getDetails() : null, packageDetails2 != null ? packageDetails2.getValue() : null, gVar.getImages(), uVar != null ? uVar.b() : null));
                            it = it2;
                        }
                        in.swiggy.android.tejas.feature.order.model.network.c pickUpAddress4 = lVar2.getMetadata().getPickUpAddress();
                        if (pickUpAddress4 != null) {
                            name = pickUpAddress4.getAnnotation();
                            if (name == null) {
                                name = pickUpAddress4.getName();
                            }
                        } else {
                            name = null;
                        }
                        in.swiggy.android.tejas.feature.order.model.network.c pickUpAddress5 = lVar2.getMetadata().getPickUpAddress();
                        String addressLine = pickUpAddress5 != null ? pickUpAddress5.getAddressLine() : null;
                        in.swiggy.android.tejas.feature.order.model.network.c pickUpAddress6 = lVar2.getMetadata().getPickUpAddress();
                        area2 = pickUpAddress6 != null ? pickUpAddress6.getArea() : null;
                        in.swiggy.android.tejas.feature.order.model.network.c pickUpAddress7 = lVar2.getMetadata().getPickUpAddress();
                        LatLng latLngA2 = pickUpAddress7 != null ? a(pickUpAddress7.getLatitude(), pickUpAddress7.getLongitude()) : null;
                        in.swiggy.android.tejas.feature.order.model.network.c dropAddress3 = lVar2.getMetadata().getDropAddress();
                        if (dropAddress3 != null) {
                            annotation = dropAddress3.getAnnotation();
                            if (annotation == null) {
                                annotation = dropAddress3.getName();
                            }
                        } else {
                            annotation = null;
                        }
                        in.swiggy.android.tejas.feature.order.model.network.c dropAddress4 = lVar2.getMetadata().getDropAddress();
                        String addressLine2 = dropAddress4 != null ? dropAddress4.getAddressLine() : null;
                        in.swiggy.android.tejas.feature.order.model.network.c dropAddress5 = lVar2.getMetadata().getDropAddress();
                        LatLng latLng3 = latLngA2;
                        LatLng latLngA3 = dropAddress5 != null ? a(dropAddress5.getLatitude(), dropAddress5.getLongitude()) : null;
                        arrayList10.addAll(lVar2.getMetadata().getAttachments());
                        arrayList6 = arrayList6;
                        address3 = addressLine;
                        latLng = latLng3;
                        str = addressLine2;
                        latLng2 = latLngA3;
                    } else {
                        j metadata11 = lVar2.getMetadata();
                        if (metadata11 != null && (items2 = metadata11.getItems()) != null) {
                            b(arrayList3, arrayList4, items2, map);
                        }
                        j metadata12 = lVar2.getMetadata();
                        if (metadata12 != null && (items = metadata12.getItems()) != null) {
                            for (g gVar2 : items) {
                                String itemId = gVar2.getItemId();
                                String name3 = gVar2.getName();
                                if (itemId != null) {
                                    arrayList13.add(itemId);
                                }
                                if (name3 != null) {
                                    arrayList14.add(name3);
                                }
                            }
                        }
                        j metadata13 = lVar2.getMetadata();
                        if (metadata13 != null && (pickedItems = metadata13.getPickedItems()) != null) {
                            b(arrayList5, arrayList6, pickedItems, map);
                        }
                        j metadata14 = lVar2.getMetadata();
                        if (metadata14 != null && (unpickedItems = metadata14.getUnpickedItems()) != null) {
                            b(arrayList7, arrayList8, unpickedItems, map);
                        }
                        j metadata15 = lVar2.getMetadata();
                        name = (metadata15 == null || (storeInfo6 = metadata15.getStoreInfo()) == null) ? null : storeInfo6.getName();
                        j metadata16 = lVar2.getMetadata();
                        address3 = (metadata16 == null || (storeInfo5 = metadata16.getStoreInfo()) == null) ? null : storeInfo5.getAddress();
                        if (Intrinsics.e(kVar.getOrderType(), VoucherItemKt.DINEOUT)) {
                            j metadata17 = lVar2.getMetadata();
                            if (metadata17 == null || (storeInfo4 = metadata17.getStoreInfo()) == null) {
                                area2 = null;
                            } else {
                                area = storeInfo4.getLocality();
                                area2 = area;
                            }
                        } else {
                            j metadata18 = lVar2.getMetadata();
                            if (metadata18 == null || (storeInfo = metadata18.getStoreInfo()) == null) {
                                area2 = null;
                            } else {
                                area = storeInfo.getArea();
                                area2 = area;
                            }
                        }
                        j metadata19 = lVar2.getMetadata();
                        LatLng latLngA4 = (metadata19 == null || (storeInfo3 = metadata19.getStoreInfo()) == null || (location = storeInfo3.getLocation()) == null) ? null : a(location.getLatitude(), location.getLongitude());
                        j metadata20 = lVar2.getMetadata();
                        if (metadata20 == null || (address7 = metadata20.getAddress()) == null || (name = address7.getAnnotation()) == null) {
                            j metadata21 = lVar2.getMetadata();
                            if (metadata21 == null || (address4 = metadata21.getAddress()) == null) {
                                annotation = null;
                            } else {
                                String name4 = address4.getName();
                                annotation = name4;
                            }
                        } else {
                            annotation = name4;
                        }
                        j metadata22 = lVar2.getMetadata();
                        String addressLine3 = (metadata22 == null || (address6 = metadata22.getAddress()) == null) ? null : address6.getAddressLine();
                        j metadata23 = lVar2.getMetadata();
                        LatLng latLngA5 = (metadata23 == null || (address5 = metadata23.getAddress()) == null) ? null : a(address5.getLatitude(), address5.getLongitude());
                        j metadata24 = lVar2.getMetadata();
                        if (metadata24 != null && (storeInfo2 = metadata24.getStoreInfo()) != null && (categories = storeInfo2.getCategories()) != null) {
                            for (DashStoreCategoryInfo dashStoreCategoryInfo : categories) {
                                LatLng latLng4 = latLngA5;
                                String categoryName = dashStoreCategoryInfo.getCategoryName();
                                Long categoryId = dashStoreCategoryInfo.getCategoryId();
                                if (categoryName != null) {
                                    arrayList11.add(categoryName);
                                }
                                if (categoryId != null) {
                                    arrayList12.add(Long.valueOf(categoryId.longValue()));
                                }
                                latLngA5 = latLng4;
                            }
                        }
                        latLng = latLngA4;
                        str = addressLine3;
                        latLng2 = latLngA5;
                    }
                    String str7 = annotation;
                    ArrayList arrayList15 = new ArrayList();
                    j metadata25 = lVar2.getMetadata();
                    if (metadata25 != null && (billView = metadata25.getBillView()) != null) {
                        for (PaymentDetailUnit paymentDetailUnit : billView) {
                            TextSpan text = paymentDetailUnit.getText();
                            l lVar3 = lVar2;
                            if (text != null) {
                                String text2 = text.getText();
                                arrayList2 = arrayList10;
                                if (text2 != null) {
                                    TextSpan amount = paymentDetailUnit.getAmount();
                                    arrayList15.add(new DashPricingDetails(text2, amount != null ? amount.getText() : null, paymentDetailUnit.getIcon()));
                                }
                                lVar2 = lVar3;
                                arrayList10 = arrayList2;
                                arrayList3 = arrayList3;
                                arrayList7 = arrayList7;
                            } else {
                                arrayList2 = arrayList10;
                            }
                            arrayList3 = arrayList3;
                            lVar2 = lVar3;
                            arrayList10 = arrayList2;
                            arrayList3 = arrayList3;
                            arrayList7 = arrayList7;
                        }
                    }
                    l lVar4 = lVar2;
                    ArrayList arrayList16 = arrayList10;
                    ArrayList arrayList17 = arrayList3;
                    ArrayList arrayList18 = arrayList7;
                    j metadata26 = lVar4.getMetadata();
                    Double totalItemCost = (metadata26 == null || (bill8 = metadata26.getBill()) == null) ? null : bill8.getTotalItemCost();
                    m mVarA2 = oVar.a();
                    if (mVarA2 == null || (body4 = mVarA2.getBody()) == null || (paymentInfo3 = body4.getPaymentInfo()) == null) {
                        z = false;
                    } else {
                        List list = paymentInfo3;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            z = false;
                        } else {
                            Iterator it3 = list.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    String paymentStatus = ((p) it3.next()).getPaymentStatus();
                                    if (Intrinsics.e(paymentStatus, "REFUND_INITIATED") || Intrinsics.e(paymentStatus, "REFUNDED") || Intrinsics.e(paymentStatus, "REFUND_FAILED")) {
                                        z = true;
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        }
                    }
                    m mVarA3 = oVar.a();
                    String strB1 = (mVarA3 == null || (body3 = mVarA3.getBody()) == null || (paymentInfo2 = body3.getPaymentInfo()) == null) ? null : CollectionsKt.b0(paymentInfo2, null, null, null, new in.swiggy.android.tejas.feature.dishfirst.b(24), 31);
                    m mVarA4 = oVar.a();
                    if (mVarA4 == null || (body2 = mVarA4.getBody()) == null || (paymentInfo = body2.getPaymentInfo()) == null || (pVar = (p) CollectionsKt.firstOrNull(paymentInfo)) == null || (paymentType = pVar.getPaymentType()) == null) {
                        paymentType = "";
                    }
                    q qVarB = oVar.b();
                    String refundIntiated = qVarB != null ? qVarB.getRefundIntiated() : null;
                    q qVarB2 = oVar.b();
                    String refundProcessed = qVarB2 != null ? qVarB2.getRefundProcessed() : null;
                    j metadata27 = lVar4.getMetadata();
                    boolean zBooleanValue = (metadata27 == null || (isStructured = metadata27.getIsStructured()) == null) ? false : isStructured.booleanValue();
                    j metadata28 = lVar4.getMetadata();
                    Double d6 = totalItemCost;
                    boolean zE = Intrinsics.e(metadata28 != null ? metadata28.getDeliveryType() : null, "NO_RUSH");
                    j metadata29 = lVar4.getMetadata();
                    if (metadata29 == null || (bill7 = metadata29.getBill()) == null || (discounts = bill7.getDiscounts()) == null) {
                        z2 = zE;
                        value = null;
                        str2 = null;
                        d2 = null;
                        d3 = null;
                    } else {
                        Iterator it4 = discounts.iterator();
                        value = null;
                        String name5 = null;
                        Double value2 = null;
                        Double value3 = null;
                        while (it4.hasNext()) {
                            DashDiscount dashDiscount = (DashDiscount) it4.next();
                            DashDiscountType type2 = dashDiscount != null ? dashDiscount.getType() : null;
                            boolean z4 = zE;
                            Iterator it5 = it4;
                            int i5 = type2 == null ? -1 : d.$EnumSwitchMapping$0[type2.ordinal()];
                            if (i5 == 1) {
                                name5 = dashDiscount.getName();
                                value2 = dashDiscount.getValue();
                            } else if (i5 == 2) {
                                value3 = dashDiscount.getValue();
                            } else if (i5 == 3) {
                                value = dashDiscount.getValue();
                            }
                            it4 = it5;
                            zE = z4;
                        }
                        z2 = zE;
                        str2 = name5;
                        d2 = value2;
                        d3 = value3;
                    }
                    j metadata30 = lVar4.getMetadata();
                    String storeType = (metadata30 == null || (storeInfo9 = metadata30.getStoreInfo()) == null) ? null : storeInfo9.getStoreType();
                    j metadata31 = lVar4.getMetadata();
                    if (metadata31 == null || (bill6 = metadata31.getBill()) == null || (charges = bill6.getCharges()) == null) {
                        d4 = null;
                    } else {
                        Iterator it6 = charges.iterator();
                        Double dValueOf = null;
                        while (it6.hasNext()) {
                            DashCharges dashCharges = (DashCharges) it6.next();
                            it6 = it6;
                            Double d7 = dValueOf;
                            if (dashCharges.getType() == DashChargesType.DELIVERY_CHARGE) {
                                Double value4 = dashCharges.getValue();
                                dValueOf = (value4 == null || value == null) ? null : Double.valueOf(value4.doubleValue() - value.doubleValue());
                            } else {
                                dValueOf = d7;
                            }
                        }
                        d4 = dValueOf;
                    }
                    j metadata32 = lVar4.getMetadata();
                    String city = (metadata32 == null || (pickUpAddress3 = metadata32.getPickUpAddress()) == null) ? null : pickUpAddress3.getCity();
                    j metadata33 = lVar4.getMetadata();
                    String area3 = (metadata33 == null || (pickUpAddress2 = metadata33.getPickUpAddress()) == null) ? null : pickUpAddress2.getArea();
                    j metadata34 = lVar4.getMetadata();
                    String addressLine4 = (metadata34 == null || (pickUpAddress = metadata34.getPickUpAddress()) == null) ? null : pickUpAddress.getAddressLine();
                    j metadata35 = lVar4.getMetadata();
                    String area4 = (metadata35 == null || (dropAddress2 = metadata35.getDropAddress()) == null) ? null : dropAddress2.getArea();
                    j metadata36 = lVar4.getMetadata();
                    String addressLine5 = (metadata36 == null || (dropAddress = metadata36.getDropAddress()) == null) ? null : dropAddress.getAddressLine();
                    j metadata37 = lVar4.getMetadata();
                    String type3 = (metadata37 == null || (bill5 = metadata37.getBill()) == null || (items5 = bill5.getItems()) == null) ? null : (items5.isEmpty() || (item = ((DashBilledParticular) items5.get(0)).getItem()) == null || (packageDetails = item.getPackageDetails()) == null) ? null : packageDetails.getType();
                    j metadata38 = lVar4.getMetadata();
                    List items8 = metadata38 != null ? metadata38.getItems() : null;
                    if (items8 == null || items8.isEmpty()) {
                        str3 = null;
                        strB0 = null;
                    } else {
                        j metadata39 = lVar4.getMetadata();
                        String strB2 = (metadata39 == null || (items4 = metadata39.getItems()) == null) ? null : CollectionsKt.b0(items4, null, null, null, new in.swiggy.android.tejas.feature.dishfirst.b(25), 31);
                        j metadata40 = lVar4.getMetadata();
                        strB0 = (metadata40 == null || (items3 = metadata40.getItems()) == null) ? null : CollectionsKt.b0(items3, null, null, null, new in.swiggy.android.tejas.feature.dishfirst.b(26), 31);
                        str3 = strB2;
                    }
                    j metadata41 = lVar4.getMetadata();
                    Long id2 = (metadata41 == null || (storeInfo8 = metadata41.getStoreInfo()) == null) ? null : storeInfo8.getId();
                    j metadata42 = lVar4.getMetadata();
                    String name6 = (metadata42 == null || (storeInfo7 = metadata42.getStoreInfo()) == null) ? null : storeInfo7.getName();
                    j metadata43 = lVar4.getMetadata();
                    DashOrderExtraEventParams dashOrderExtraEventParams = new DashOrderExtraEventParams(id2, name6, arrayList11, arrayList12, (metadata43 == null || (bill4 = metadata43.getBill()) == null) ? null : bill4.getTotalBill(), d4, str2, d2, d3, city, area3, addressLine4, area4, addressLine5, type3, str3, strB0, strB1, Integer.valueOf(i4), storeType);
                    j metadata44 = lVar4.getMetadata();
                    Double totalDiscountAmount = (metadata44 == null || (bill3 = metadata44.getBill()) == null) ? null : bill3.getTotalDiscountAmount();
                    j metadata45 = lVar4.getMetadata();
                    Double totalSavingsDiners = (metadata45 == null || (bill2 = metadata45.getBill()) == null) ? null : bill2.getTotalSavingsDiners();
                    j metadata46 = lVar4.getMetadata();
                    Boolean isPostDDROrder = (metadata46 == null || (bill = metadata46.getBill()) == null) ? null : bill.getIsPostDDROrder();
                    j metadata47 = lVar4.getMetadata();
                    String dealCategory = metadata47 != null ? metadata47.getDealCategory() : null;
                    j metadata48 = lVar4.getMetadata();
                    if (metadata48 == null || (brandInfos = metadata48.getBrandInfos()) == null) {
                        str4 = paymentType;
                        str5 = refundIntiated;
                        arrayList = null;
                    } else {
                        List list2 = brandInfos;
                        arrayList = new ArrayList(b0.q(list2, 10));
                        Iterator it7 = list2.iterator();
                        while (it7.hasNext()) {
                            DashBrandInfo dashBrandInfo = (DashBrandInfo) it7.next();
                            arrayList.add(new DashBrandInfo(dashBrandInfo.getId(), dashBrandInfo.getName(), dashBrandInfo.getLogo()));
                            it7 = it7;
                            paymentType = paymentType;
                            refundIntiated = refundIntiated;
                        }
                        str4 = paymentType;
                        str5 = refundIntiated;
                    }
                    in.swiggy.android.tejas.oldapi.network.responses.orderhistory.d dVarC2 = oVar.c();
                    OrderHistoryDetailItem detailItem = dVarC2 != null ? dVarC2.getDetailItem() : null;
                    j metadata49 = lVar4.getMetadata();
                    MetaDeliveryDetail metaDeliveryDetail = metadata49 != null ? metadata49.getMetaDeliveryDetail() : null;
                    j metadata50 = lVar4.getMetadata();
                    return new DashOrderDetails(i2, jobId, iA, i4, str6, d5, j2, name, address3, latLng, str7, c2, str, latLng2, updatedTime, z3, name2, imageUrl, number, latLngA, arrayList17, arrayList4, arrayList5, arrayList6, arrayList18, arrayList8, arrayList9, arrayList15, arrayList16, d6, z, str5, refundProcessed, zBooleanValue, area2, z2, dashOrderExtraEventParams, Integer.valueOf(iA2), detailItem, metaDeliveryDetail, metadata50 != null ? metadata50.getType() : null, kVar.getOrderType(), dealCategory, arrayList13, arrayList14, str4, totalDiscountAmount, orderTotal, totalSavingsDiners, isPostDDROrder, arrayList);
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return c((o) obj);
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        public static int a(String str) {
            if (str == null) {
                return 18;
            }
            switch (str.hashCode()) {
                case -1932444611:
                    return !str.equals("PLACED") ? 18 : 0;
                case -1750699932:
                    return !str.equals("DELIVERED") ? 18 : 14;
                case -1669082995:
                    return !str.equals("SCHEDULED") ? 18 : 19;
                case -1538046701:
                    return !str.equals("ITEM_CONFIRMED") ? 18 : 9;
                case -1419540099:
                    return !str.equals("DELIVERY_CREATED") ? 18 : 3;
                case -1367711769:
                    return !str.equals("DELIVERY_REACHED") ? 18 : 13;
                case -1294445123:
                    return !str.equals("DELIVERY_PAY") ? 18 : 7;
                case -1285767568:
                    return !str.equals("ITEM_CONFIRMATION_REQUESTED") ? 18 : 8;
                case -1031784143:
                    return !str.equals("CANCELLED") ? 18 : 15;
                case -757858365:
                    return !str.equals("CART_CONFIRMATION_REQUESTED") ? 18 : 10;
                case 219084980:
                    return !str.equals("DELIVERY_CONFIRMED") ? 18 : 5;
                case 464345312:
                    return !str.equals("CART_CONFIRMED") ? 18 : 11;
                case 679558918:
                    return !str.equals("DELIVERY_PICKEDUP") ? 18 : 12;
                case 780867033:
                    return !str.equals("DELIVERY_DELIVERED") ? 18 : 14;
                case 1048597945:
                    return !str.equals("DELIVERY_ASSIGNED") ? 18 : 4;
                case 1112665858:
                    return !str.equals("DELIVERY_ARRIVED") ? 18 : 6;
                case 1383663147:
                    return !str.equals("COMPLETED") ? 18 : 20;
                case 1862415390:
                    return !str.equals("PAYMENT_PENDING") ? 18 : 1;
                case 1982485311:
                    return !str.equals("CONFIRMED") ? 18 : 2;
                case 2066319421:
                    return !str.equals("FAILED") ? 18 : 17;
                default:
                    return 18;
            }
        }

        private a() {
        }
    }
}
