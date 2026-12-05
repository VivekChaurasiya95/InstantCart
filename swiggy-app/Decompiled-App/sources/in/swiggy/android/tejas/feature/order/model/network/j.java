package in.swiggy.android.tejas.feature.order.model.network;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R(\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00102\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0004\u001a\u0004\b3\u0010\u0006\"\u0004\b4\u0010\bR$\u00105\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0006\"\u0004\b7\u0010\bR$\u00109\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010?\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010\u000b\u001a\u0004\b@\u0010\r\"\u0004\bA\u0010\u000fR$\u0010B\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010\u000b\u001a\u0004\bC\u0010\r\"\u0004\bD\u0010\u000fR(\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010 \u001a\u0004\bG\u0010\"\"\u0004\bH\u0010$R(\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010 \u001a\u0004\bK\u0010\"\"\u0004\bL\u0010$R$\u0010M\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010\u0004\u001a\u0004\bN\u0010\u0006\"\u0004\bO\u0010\bR$\u0010Q\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010X\u001a\u0004\u0018\u00010W8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R*\u0010_\u001a\n\u0012\u0004\u0012\u00020^\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010 \u001a\u0004\b`\u0010\"\"\u0004\ba\u0010$¨\u0006b"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/j;", "", "", "type", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/feature/order/model/network/c;", "address", "Lin/swiggy/android/tejas/feature/order/model/network/c;", "a", "()Lin/swiggy/android/tejas/feature/order/model/network/c;", "setAddress", "(Lin/swiggy/android/tejas/feature/order/model/network/c;)V", "cartId", "getCartId", "setCartId", "orderTotal", "l", "setOrderTotal", "Lin/swiggy/android/tejas/feature/order/model/network/DashStoreInfo;", "storeInfo", "Lin/swiggy/android/tejas/feature/order/model/network/DashStoreInfo;", "o", "()Lin/swiggy/android/tejas/feature/order/model/network/DashStoreInfo;", "setStoreInfo", "(Lin/swiggy/android/tejas/feature/order/model/network/DashStoreInfo;)V", "", "Lin/swiggy/android/tejas/feature/order/model/network/g;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", "j", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "pickedItems", "n", "setPickedItems", "unpickedItems", "q", "setUnpickedItems", "Lin/swiggy/android/tejas/feature/order/model/network/DashBillWrapper;", "bill", "Lin/swiggy/android/tejas/feature/order/model/network/DashBillWrapper;", "c", "()Lin/swiggy/android/tejas/feature/order/model/network/DashBillWrapper;", "setBill", "(Lin/swiggy/android/tejas/feature/order/model/network/DashBillWrapper;)V", "ticketType", "getTicketType", "setTicketType", "dealCategory", "g", "setDealCategory", "", "isStructured", "Ljava/lang/Boolean;", "r", "()Ljava/lang/Boolean;", "setStructured", "(Ljava/lang/Boolean;)V", "pickUpAddress", "m", "setPickUpAddress", "dropAddress", "i", "setDropAddress", "Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "billView", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setBillView", "Lin/swiggy/android/tejas/feature/order/model/network/DashAttachment;", "attachments", "b", "setAttachments", "deliveryType", "h", "setDeliveryType", "Lin/swiggy/android/tejas/feature/order/model/network/MetaDeliveryDetail;", "metaDeliveryDetail", "Lin/swiggy/android/tejas/feature/order/model/network/MetaDeliveryDetail;", "k", "()Lin/swiggy/android/tejas/feature/order/model/network/MetaDeliveryDetail;", "setMetaDeliveryDetail", "(Lin/swiggy/android/tejas/feature/order/model/network/MetaDeliveryDetail;)V", "Lin/swiggy/android/tejas/feature/order/model/network/i;", "ctx", "Lin/swiggy/android/tejas/feature/order/model/network/i;", "f", "()Lin/swiggy/android/tejas/feature/order/model/network/i;", "setCtx", "(Lin/swiggy/android/tejas/feature/order/model/network/i;)V", "Lin/swiggy/android/tejas/feature/order/model/network/DashBrandInfo;", "brandInfos", "e", "setBrandInfos", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j {

    @SerializedName("address")
    private c address;

    @SerializedName("attachments")
    @NotNull
    private List<DashAttachment> attachments;

    @SerializedName("bill")
    private DashBillWrapper bill;

    @SerializedName("billView")
    @NotNull
    private List<PaymentDetailUnit> billView;

    @SerializedName("brandInfo")
    private List<DashBrandInfo> brandInfos;

    @SerializedName("cartId")
    private String cartId;

    @SerializedName("ctx")
    private i ctx;

    @SerializedName("dealCategory")
    private String dealCategory;

    @SerializedName("deliveryType")
    private String deliveryType;

    @SerializedName("dropAddress")
    private c dropAddress;

    @SerializedName("structured")
    private Boolean isStructured;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    @NotNull
    private List<g> items;

    @SerializedName("deliveryDetails")
    private MetaDeliveryDetail metaDeliveryDetail;

    @SerializedName("orderTotal")
    private String orderTotal;

    @SerializedName("pickUpAddress")
    private c pickUpAddress;

    @SerializedName("picked_items")
    @NotNull
    private List<g> pickedItems;

    @SerializedName("storeInfo")
    private DashStoreInfo storeInfo;

    @SerializedName("ticketType")
    private String ticketType;

    @SerializedName("type")
    private String type;

    @SerializedName("unpicked_items")
    @NotNull
    private List<g> unpickedItems;

    public j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        this.type = null;
        this.address = null;
        this.cartId = null;
        this.orderTotal = null;
        this.storeInfo = null;
        this.items = arrayList;
        this.pickedItems = arrayList2;
        this.unpickedItems = arrayList3;
        this.bill = null;
        this.ticketType = null;
        this.dealCategory = null;
        this.isStructured = null;
        this.pickUpAddress = null;
        this.dropAddress = null;
        this.billView = arrayList4;
        this.attachments = arrayList5;
        this.deliveryType = null;
        this.metaDeliveryDetail = null;
        this.ctx = null;
        this.brandInfos = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getAttachments() {
        return this.attachments;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DashBillWrapper getBill() {
        return this.bill;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getBillView() {
        return this.billView;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getBrandInfos() {
        return this.brandInfos;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.type, jVar.type) && Intrinsics.e(this.address, jVar.address) && Intrinsics.e(this.cartId, jVar.cartId) && Intrinsics.e(this.orderTotal, jVar.orderTotal) && Intrinsics.e(this.storeInfo, jVar.storeInfo) && Intrinsics.e(this.items, jVar.items) && Intrinsics.e(this.pickedItems, jVar.pickedItems) && Intrinsics.e(this.unpickedItems, jVar.unpickedItems) && Intrinsics.e(this.bill, jVar.bill) && Intrinsics.e(this.ticketType, jVar.ticketType) && Intrinsics.e(this.dealCategory, jVar.dealCategory) && Intrinsics.e(this.isStructured, jVar.isStructured) && Intrinsics.e(this.pickUpAddress, jVar.pickUpAddress) && Intrinsics.e(this.dropAddress, jVar.dropAddress) && Intrinsics.e(this.billView, jVar.billView) && Intrinsics.e(this.attachments, jVar.attachments) && Intrinsics.e(this.deliveryType, jVar.deliveryType) && Intrinsics.e(this.metaDeliveryDetail, jVar.metaDeliveryDetail) && Intrinsics.e(this.ctx, jVar.ctx) && Intrinsics.e(this.brandInfos, jVar.brandInfos);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final i getCtx() {
        return this.ctx;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDealCategory() {
        return this.dealCategory;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getDeliveryType() {
        return this.deliveryType;
    }

    public final int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        c cVar = this.address;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        String str2 = this.cartId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.orderTotal;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        DashStoreInfo dashStoreInfo = this.storeInfo;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode4 + (dashStoreInfo == null ? 0 : dashStoreInfo.hashCode())) * 31, 31, this.items), 31, this.pickedItems), 31, this.unpickedItems);
        DashBillWrapper dashBillWrapper = this.bill;
        int iHashCode5 = (iD + (dashBillWrapper == null ? 0 : dashBillWrapper.hashCode())) * 31;
        String str4 = this.ticketType;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dealCategory;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isStructured;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        c cVar2 = this.pickUpAddress;
        int iHashCode9 = (iHashCode8 + (cVar2 == null ? 0 : cVar2.hashCode())) * 31;
        c cVar3 = this.dropAddress;
        int iD2 = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode9 + (cVar3 == null ? 0 : cVar3.hashCode())) * 31, 31, this.billView), 31, this.attachments);
        String str6 = this.deliveryType;
        int iHashCode10 = (iD2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        MetaDeliveryDetail metaDeliveryDetail = this.metaDeliveryDetail;
        int iHashCode11 = (iHashCode10 + (metaDeliveryDetail == null ? 0 : metaDeliveryDetail.hashCode())) * 31;
        i iVar = this.ctx;
        int iHashCode12 = (iHashCode11 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        List<DashBrandInfo> list = this.brandInfos;
        return iHashCode12 + (list != null ? list.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final c getDropAddress() {
        return this.dropAddress;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final MetaDeliveryDetail getMetaDeliveryDetail() {
        return this.metaDeliveryDetail;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getOrderTotal() {
        return this.orderTotal;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final c getPickUpAddress() {
        return this.pickUpAddress;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final List getPickedItems() {
        return this.pickedItems;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final DashStoreInfo getStoreInfo() {
        return this.storeInfo;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final List getUnpickedItems() {
        return this.unpickedItems;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Boolean getIsStructured() {
        return this.isStructured;
    }

    public final String toString() {
        String str = this.type;
        c cVar = this.address;
        String str2 = this.cartId;
        String str3 = this.orderTotal;
        DashStoreInfo dashStoreInfo = this.storeInfo;
        List<g> list = this.items;
        List<g> list2 = this.pickedItems;
        List<g> list3 = this.unpickedItems;
        DashBillWrapper dashBillWrapper = this.bill;
        String str4 = this.ticketType;
        String str5 = this.dealCategory;
        Boolean bool = this.isStructured;
        c cVar2 = this.pickUpAddress;
        c cVar3 = this.dropAddress;
        List<PaymentDetailUnit> list4 = this.billView;
        List<DashAttachment> list5 = this.attachments;
        String str6 = this.deliveryType;
        MetaDeliveryDetail metaDeliveryDetail = this.metaDeliveryDetail;
        i iVar = this.ctx;
        List<DashBrandInfo> list6 = this.brandInfos;
        StringBuilder sb = new StringBuilder("DashMetadata(type=");
        sb.append(str);
        sb.append(", address=");
        sb.append(cVar);
        sb.append(", cartId=");
        androidx.compose.ui.unit.a.z(sb, str2, ", orderTotal=", str3, ", storeInfo=");
        sb.append(dashStoreInfo);
        sb.append(", items=");
        sb.append(list);
        sb.append(", pickedItems=");
        com.google.android.gms.internal.ads.a.y(sb, list2, ", unpickedItems=", list3, ", bill=");
        sb.append(dashBillWrapper);
        sb.append(", ticketType=");
        sb.append(str4);
        sb.append(", dealCategory=");
        com.appsflyer.internal.k.B(sb, str5, ", isStructured=", bool, ", pickUpAddress=");
        sb.append(cVar2);
        sb.append(", dropAddress=");
        sb.append(cVar3);
        sb.append(", billView=");
        com.google.android.gms.internal.ads.a.y(sb, list4, ", attachments=", list5, ", deliveryType=");
        sb.append(str6);
        sb.append(", metaDeliveryDetail=");
        sb.append(metaDeliveryDetail);
        sb.append(", ctx=");
        sb.append(iVar);
        sb.append(", brandInfos=");
        sb.append(list6);
        sb.append(")");
        return sb.toString();
    }
}
