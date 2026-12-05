package in.swiggy.android.tejas.feature.orderdetails;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.maps.model.LatLng;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.order.model.network.DashAttachment;
import in.swiggy.android.tejas.feature.order.model.network.DashBrandInfo;
import in.swiggy.android.tejas.feature.order.model.network.MetaDeliveryDetail;
import in.swiggy.android.tejas.oldapi.network.responses.orderhistory.OrderHistoryDetailItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010!R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b\u0016\u0010\u000bR$\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0019\u0010*\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b+\u0010\u000bR\u0017\u0010,\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u0004\u001a\u0004\b-\u0010\u0006R\u0019\u0010.\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u0010\t\u001a\u0004\b/\u0010\u000bR\u0019\u00100\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b1\u0010'R\u0017\u00102\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b2\u0010\u001b\u001a\u0004\b3\u0010\u001dR\u0017\u00105\u001a\u0002048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u00109\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b9\u0010\t\u001a\u0004\b:\u0010\u000bR\u0019\u0010;\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b;\u0010\t\u001a\u0004\b<\u0010\u000bR\u0019\u0010=\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b=\u0010\t\u001a\u0004\b>\u0010\u000bR\u0019\u0010?\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b?\u0010%\u001a\u0004\b@\u0010'R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020B0A8\u0006¢\u0006\f\n\u0004\bG\u0010D\u001a\u0004\bH\u0010FR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020B0A8\u0006¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010FR\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020B0A8\u0006¢\u0006\f\n\u0004\bK\u0010D\u001a\u0004\bL\u0010FR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020B0A8\u0006¢\u0006\f\n\u0004\bM\u0010D\u001a\u0004\bN\u0010FR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020B0A8\u0006¢\u0006\f\n\u0004\bO\u0010D\u001a\u0004\bP\u0010FR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0A8\u0006¢\u0006\f\n\u0004\bR\u0010D\u001a\u0004\b\u001b\u0010FR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020S0A8\u0006¢\u0006\f\n\u0004\bT\u0010D\u001a\u0004\bU\u0010FR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020V0A8\u0006¢\u0006\f\n\u0004\bW\u0010D\u001a\u0004\bX\u0010FR\u0019\u0010Y\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0017\u0010]\u001a\u0002048\u0006¢\u0006\f\n\u0004\b]\u00106\u001a\u0004\b^\u00108R\u0019\u0010_\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b_\u0010\t\u001a\u0004\b`\u0010\u000bR\u0019\u0010a\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\ba\u0010\t\u001a\u0004\bb\u0010\u000bR\u0017\u0010c\u001a\u0002048\u0006¢\u0006\f\n\u0004\bc\u00106\u001a\u0004\bd\u00108R\u0019\u0010e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\be\u0010\t\u001a\u0004\bf\u0010\u000bR\u0017\u0010g\u001a\u0002048\u0006¢\u0006\f\n\u0004\bg\u00106\u001a\u0004\bh\u00108R\u0017\u0010j\u001a\u00020i8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0019\u0010n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u0019\u0010s\u001a\u0004\u0018\u00010r8\u0006¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR$\u0010x\u001a\u0004\u0018\u00010w8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0019\u0010~\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b~\u0010\t\u001a\u0004\b\u007f\u0010\u000bR\u001c\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010\t\u001a\u0005\b\u0081\u0001\u0010\u000bR(\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010\t\u001a\u0005\b\u0083\u0001\u0010\u000b\"\u0005\b\u0084\u0001\u0010!R \u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070A8\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010D\u001a\u0005\b\u0086\u0001\u0010FR \u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070A8\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010D\u001a\u0005\b\u0088\u0001\u0010FR\u001a\u0010\u0089\u0001\u001a\u00020\u00078\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010\t\u001a\u0005\b\u008a\u0001\u0010\u000bR\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\r\n\u0005\b\u008b\u0001\u0010Z\u001a\u0004\b6\u0010\\R\u001c\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\t\u001a\u0005\b\u008d\u0001\u0010\u000bR\u001c\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\u000e\n\u0005\b\u008e\u0001\u0010Z\u001a\u0005\b\u008f\u0001\u0010\\R\u001e\u0010\u0090\u0001\u001a\u0004\u0018\u0001048\u0006¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R#\u0010\u0095\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0094\u0001\u0018\u00010A8\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010D\u001a\u0005\b\u0096\u0001\u0010F¨\u0006\u0097\u0001"}, d2 = {"Lin/swiggy/android/tejas/feature/orderdetails/DashOrderDetails;", "Landroid/os/Parcelable;", "", "type", "I", "c0", "()I", "", "orderId", "Ljava/lang/String;", "y", "()Ljava/lang/String;", "status", "O", "setStatus", "(I)V", "noOfItems", "t", "ticketStatus", APIConstants.CHALLENGE_SUCCESS_VALUE, "", "amount", "D", "a", "()D", "", "orderCreationTime", "J", "w", "()J", "pickupAddressName", "C", "setPickupAddressName", "(Ljava/lang/String;)V", "pickupAddressString", "Lcom/google/android/gms/maps/model/LatLng;", "pickupAddressLocation", "Lcom/google/android/gms/maps/model/LatLng;", "getPickupAddressLocation", "()Lcom/google/android/gms/maps/model/LatLng;", "setPickupAddressLocation", "(Lcom/google/android/gms/maps/model/LatLng;)V", "dropAddressName", "i", "dropAddressType", "l", "dropAddressString", "j", "dropAddressLocation", "getDropAddressLocation", "statusUpdatedTime", "R", "", "deliveryPersonInvolved", "Z", "getDeliveryPersonInvolved", "()Z", "deliveryPersonName", "h", "deliveryPersonImage", "getDeliveryPersonImage", "deliveryPersonNumber", "getDeliveryPersonNumber", "deliveryPersonLocation", "getDeliveryPersonLocation", "", "Lin/swiggy/android/tejas/feature/orderdetails/DashOrderItemDetails;", "structuredItems", "Ljava/util/List;", "T", "()Ljava/util/List;", "unstructuredItems", "f0", "pickedStructuredItems", "A", "pickedUnstructuredItems", "B", "unpickedStructuredItems", "d0", "unpickedUnstructuredItems", "e0", "Lin/swiggy/android/tejas/feature/orderdetails/PudoItemDetails;", "pudoItems", "Lin/swiggy/android/tejas/feature/orderdetails/DashPricingDetails;", "pricingDetails", "F", "Lin/swiggy/android/tejas/feature/order/model/network/DashAttachment;", "attachmentList", "c", "itemTotalAmount", "Ljava/lang/Double;", "getItemTotalAmount", "()Ljava/lang/Double;", "isRefundInitiated", "l0", "refundInitiated", "L", "refundProcessed", "N", "isStructured", "m0", EntityTileTextContainer.AREA, "b", "isNoRush", "i0", "Lin/swiggy/android/tejas/feature/orderdetails/DashOrderExtraEventParams;", "dashOrderExtraEventParams", "Lin/swiggy/android/tejas/feature/orderdetails/DashOrderExtraEventParams;", "f", "()Lin/swiggy/android/tejas/feature/orderdetails/DashOrderExtraEventParams;", "historyStatus", "Ljava/lang/Integer;", "m", "()Ljava/lang/Integer;", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/OrderHistoryDetailItem;", "orderHistoryDetail", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/OrderHistoryDetailItem;", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "()Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/OrderHistoryDetailItem;", "Lin/swiggy/android/tejas/feature/order/model/network/MetaDeliveryDetail;", "metaDeliveryDetail", "Lin/swiggy/android/tejas/feature/order/model/network/MetaDeliveryDetail;", "s", "()Lin/swiggy/android/tejas/feature/order/model/network/MetaDeliveryDetail;", "setMetaDeliveryDetail", "(Lin/swiggy/android/tejas/feature/order/model/network/MetaDeliveryDetail;)V", "rawMetaType", "K", "mainOrderType", "p", "dealCategory", "g", "setDealCategory", "itemList", "n", "itemNames", "o", "paymentType", "z", "totalDiscountAmount", "pudoAmount", "G", "totalSavingsDiners", "a0", "isPostDDROrder", "Ljava/lang/Boolean;", "j0", "()Ljava/lang/Boolean;", "Lin/swiggy/android/tejas/feature/order/model/network/DashBrandInfo;", "brandInfo", "e", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DashOrderDetails implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DashOrderDetails> CREATOR = new a();
    private final double amount;
    private final String area;

    @NotNull
    private final List<DashAttachment> attachmentList;
    private final List<DashBrandInfo> brandInfo;

    @NotNull
    private final DashOrderExtraEventParams dashOrderExtraEventParams;
    private String dealCategory;
    private final String deliveryPersonImage;
    private final boolean deliveryPersonInvolved;
    private final LatLng deliveryPersonLocation;
    private final String deliveryPersonName;
    private final String deliveryPersonNumber;
    private final LatLng dropAddressLocation;
    private final String dropAddressName;
    private final String dropAddressString;
    private final int dropAddressType;
    private final Integer historyStatus;
    private final boolean isNoRush;
    private final Boolean isPostDDROrder;
    private final boolean isRefundInitiated;
    private final boolean isStructured;

    @NotNull
    private final List<String> itemList;

    @NotNull
    private final List<String> itemNames;
    private final Double itemTotalAmount;
    private final String mainOrderType;
    private MetaDeliveryDetail metaDeliveryDetail;
    private final int noOfItems;
    private final long orderCreationTime;
    private final OrderHistoryDetailItem orderHistoryDetail;

    @NotNull
    private final String orderId;

    @NotNull
    private final String paymentType;

    @NotNull
    private final List<DashOrderItemDetails> pickedStructuredItems;

    @NotNull
    private final List<DashOrderItemDetails> pickedUnstructuredItems;
    private LatLng pickupAddressLocation;
    private String pickupAddressName;
    private final String pickupAddressString;

    @NotNull
    private final List<DashPricingDetails> pricingDetails;
    private final String pudoAmount;

    @NotNull
    private final List<PudoItemDetails> pudoItems;
    private final String rawMetaType;
    private final String refundInitiated;
    private final String refundProcessed;
    private int status;
    private final long statusUpdatedTime;

    @NotNull
    private final List<DashOrderItemDetails> structuredItems;
    private final String ticketStatus;
    private final Double totalDiscountAmount;
    private final Double totalSavingsDiners;
    private final int type;

    @NotNull
    private final List<DashOrderItemDetails> unpickedStructuredItems;

    @NotNull
    private final List<DashOrderItemDetails> unpickedUnstructuredItems;

    @NotNull
    private final List<DashOrderItemDetails> unstructuredItems;

    public static final class a implements Parcelable.Creator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            boolean z;
            int i2;
            boolean z2;
            int i3;
            Boolean boolValueOf;
            ArrayList arrayList;
            parcel.getClass();
            int i4 = parcel.readInt();
            String string = parcel.readString();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            String string2 = parcel.readString();
            double d2 = parcel.readDouble();
            long j2 = parcel.readLong();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            LatLng latLng = (LatLng) parcel.readParcelable(DashOrderDetails.class.getClassLoader());
            String string5 = parcel.readString();
            int i7 = parcel.readInt();
            String string6 = parcel.readString();
            LatLng latLng2 = (LatLng) parcel.readParcelable(DashOrderDetails.class.getClassLoader());
            long j3 = parcel.readLong();
            if (parcel.readInt() != 0) {
                i2 = 0;
                z = true;
            } else {
                z = false;
                i2 = 0;
            }
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            int i8 = i2;
            String string9 = parcel.readString();
            LatLng latLng3 = (LatLng) parcel.readParcelable(DashOrderDetails.class.getClassLoader());
            int i9 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i9);
            int iA = i8;
            while (iA != i9) {
                iA = h.a(DashOrderItemDetails.CREATOR, parcel, arrayList2, iA, 1);
                i9 = i9;
                i6 = i6;
            }
            int i10 = i6;
            int i11 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i11);
            int iA2 = i8;
            while (iA2 != i11) {
                iA2 = h.a(DashOrderItemDetails.CREATOR, parcel, arrayList3, iA2, 1);
                i11 = i11;
                arrayList2 = arrayList2;
            }
            ArrayList arrayList4 = arrayList2;
            int i12 = parcel.readInt();
            ArrayList arrayList5 = new ArrayList(i12);
            int iA3 = i8;
            while (iA3 != i12) {
                iA3 = h.a(DashOrderItemDetails.CREATOR, parcel, arrayList5, iA3, 1);
                i12 = i12;
                arrayList3 = arrayList3;
            }
            ArrayList arrayList6 = arrayList3;
            int i13 = parcel.readInt();
            ArrayList arrayList7 = new ArrayList(i13);
            int iA4 = i8;
            while (iA4 != i13) {
                iA4 = h.a(DashOrderItemDetails.CREATOR, parcel, arrayList7, iA4, 1);
                i13 = i13;
                arrayList5 = arrayList5;
            }
            ArrayList arrayList8 = arrayList5;
            int i14 = parcel.readInt();
            ArrayList arrayList9 = new ArrayList(i14);
            int iA5 = i8;
            while (iA5 != i14) {
                iA5 = h.a(DashOrderItemDetails.CREATOR, parcel, arrayList9, iA5, 1);
                i14 = i14;
                arrayList7 = arrayList7;
            }
            ArrayList arrayList10 = arrayList7;
            int i15 = parcel.readInt();
            ArrayList arrayList11 = new ArrayList(i15);
            int iA6 = i8;
            while (iA6 != i15) {
                iA6 = h.a(DashOrderItemDetails.CREATOR, parcel, arrayList11, iA6, 1);
                i15 = i15;
                arrayList9 = arrayList9;
            }
            ArrayList arrayList12 = arrayList9;
            int i16 = parcel.readInt();
            ArrayList arrayList13 = new ArrayList(i16);
            int iA7 = i8;
            while (iA7 != i16) {
                iA7 = h.a(PudoItemDetails.CREATOR, parcel, arrayList13, iA7, 1);
                i16 = i16;
                arrayList11 = arrayList11;
            }
            ArrayList arrayList14 = arrayList11;
            int i17 = parcel.readInt();
            ArrayList arrayList15 = new ArrayList(i17);
            int i18 = i8;
            while (i18 != i17) {
                arrayList15.add(parcel.readParcelable(DashOrderDetails.class.getClassLoader()));
                i18++;
                i17 = i17;
            }
            int i19 = parcel.readInt();
            ArrayList arrayList16 = new ArrayList(i19);
            int iA8 = i8;
            while (iA8 != i19) {
                iA8 = h.a(DashAttachment.CREATOR, parcel, arrayList16, iA8, 1);
                i19 = i19;
                arrayList15 = arrayList15;
            }
            ArrayList arrayList17 = arrayList15;
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            boolean z3 = parcel.readInt() != 0 ? 1 : i8;
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            if (parcel.readInt() != 0) {
                i3 = i8;
                z2 = true;
            } else {
                int i20 = i8;
                z2 = i20 == true ? 1 : 0;
                i3 = i20;
            }
            String string12 = parcel.readString();
            boolean z4 = parcel.readInt() != 0 ? 1 : i3;
            Double d3 = dValueOf;
            DashOrderExtraEventParams dashOrderExtraEventParamsCreateFromParcel = DashOrderExtraEventParams.CREATOR.createFromParcel(parcel);
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            OrderHistoryDetailItem orderHistoryDetailItemCreateFromParcel = parcel.readInt() == 0 ? null : OrderHistoryDetailItem.CREATOR.createFromParcel(parcel);
            MetaDeliveryDetail metaDeliveryDetailCreateFromParcel = parcel.readInt() == 0 ? null : MetaDeliveryDetail.CREATOR.createFromParcel(parcel);
            String string13 = parcel.readString();
            int i21 = i10;
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string16 = parcel.readString();
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string17 = parcel.readString();
            Double dValueOf3 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0 ? 1 : i3);
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i22 = parcel.readInt();
                arrayList = new ArrayList(i22);
                int iA9 = i3 == true ? 1 : 0;
                while (iA9 != i22) {
                    iA9 = h.a(DashBrandInfo.CREATOR, parcel, arrayList, iA9, 1);
                    i22 = i22;
                    i21 = i21;
                }
            }
            return new DashOrderDetails(i4, string, i5, i21, string2, d2, j2, string3, string4, latLng, string5, i7, string6, latLng2, j3, z, string7, string8, string9, latLng3, arrayList4, arrayList6, arrayList8, arrayList10, arrayList12, arrayList14, arrayList13, arrayList17, arrayList16, d3, z3, string10, string11, z2, string12, z4, dashOrderExtraEventParamsCreateFromParcel, numValueOf, orderHistoryDetailItemCreateFromParcel, metaDeliveryDetailCreateFromParcel, string13, string14, string15, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, string16, dValueOf2, string17, dValueOf3, boolValueOf, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashOrderDetails[i2];
        }
    }

    public DashOrderDetails(int i2, String str, int i3, int i4, String str2, double d2, long j2, String str3, String str4, LatLng latLng, String str5, int i5, String str6, LatLng latLng2, long j3, boolean z, String str7, String str8, String str9, LatLng latLng3, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7, ArrayList arrayList8, ArrayList arrayList9, Double d3, boolean z2, String str10, String str11, boolean z3, String str12, boolean z4, DashOrderExtraEventParams dashOrderExtraEventParams, Integer num, OrderHistoryDetailItem orderHistoryDetailItem, MetaDeliveryDetail metaDeliveryDetail, String str13, String str14, String str15, ArrayList arrayList10, ArrayList arrayList11, String str16, Double d4, String str17, Double d5, Boolean bool, ArrayList arrayList12) {
        str.getClass();
        dashOrderExtraEventParams.getClass();
        arrayList10.getClass();
        arrayList11.getClass();
        str16.getClass();
        this.type = i2;
        this.orderId = str;
        this.status = i3;
        this.noOfItems = i4;
        this.ticketStatus = str2;
        this.amount = d2;
        this.orderCreationTime = j2;
        this.pickupAddressName = str3;
        this.pickupAddressString = str4;
        this.pickupAddressLocation = latLng;
        this.dropAddressName = str5;
        this.dropAddressType = i5;
        this.dropAddressString = str6;
        this.dropAddressLocation = latLng2;
        this.statusUpdatedTime = j3;
        this.deliveryPersonInvolved = z;
        this.deliveryPersonName = str7;
        this.deliveryPersonImage = str8;
        this.deliveryPersonNumber = str9;
        this.deliveryPersonLocation = latLng3;
        this.structuredItems = arrayList;
        this.unstructuredItems = arrayList2;
        this.pickedStructuredItems = arrayList3;
        this.pickedUnstructuredItems = arrayList4;
        this.unpickedStructuredItems = arrayList5;
        this.unpickedUnstructuredItems = arrayList6;
        this.pudoItems = arrayList7;
        this.pricingDetails = arrayList8;
        this.attachmentList = arrayList9;
        this.itemTotalAmount = d3;
        this.isRefundInitiated = z2;
        this.refundInitiated = str10;
        this.refundProcessed = str11;
        this.isStructured = z3;
        this.area = str12;
        this.isNoRush = z4;
        this.dashOrderExtraEventParams = dashOrderExtraEventParams;
        this.historyStatus = num;
        this.orderHistoryDetail = orderHistoryDetailItem;
        this.metaDeliveryDetail = metaDeliveryDetail;
        this.rawMetaType = str13;
        this.mainOrderType = str14;
        this.dealCategory = str15;
        this.itemList = arrayList10;
        this.itemNames = arrayList11;
        this.paymentType = str16;
        this.totalDiscountAmount = d4;
        this.pudoAmount = str17;
        this.totalSavingsDiners = d5;
        this.isPostDDROrder = bool;
        this.brandInfo = arrayList12;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final List getPickedStructuredItems() {
        return this.pickedStructuredItems;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final List getPickedUnstructuredItems() {
        return this.pickedUnstructuredItems;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getPickupAddressName() {
        return this.pickupAddressName;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getPickupAddressString() {
        return this.pickupAddressString;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final List getPricingDetails() {
        return this.pricingDetails;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final String getPudoAmount() {
        return this.pudoAmount;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final List getPudoItems() {
        return this.pudoItems;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final String getRawMetaType() {
        return this.rawMetaType;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final String getRefundInitiated() {
        return this.refundInitiated;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final String getRefundProcessed() {
        return this.refundProcessed;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final long getStatusUpdatedTime() {
        return this.statusUpdatedTime;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final List getStructuredItems() {
        return this.structuredItems;
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public final String getTicketStatus() {
        return this.ticketStatus;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final Double getTotalDiscountAmount() {
        return this.totalDiscountAmount;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final Double getTotalSavingsDiners() {
        return this.totalSavingsDiners;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getArea() {
        return this.area;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getAttachmentList() {
        return this.attachmentList;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final List getUnpickedStructuredItems() {
        return this.unpickedStructuredItems;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getBrandInfo() {
        return this.brandInfo;
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final List getUnpickedUnstructuredItems() {
        return this.unpickedUnstructuredItems;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DashOrderDetails)) {
            return false;
        }
        DashOrderDetails dashOrderDetails = (DashOrderDetails) obj;
        return this.type == dashOrderDetails.type && Intrinsics.e(this.orderId, dashOrderDetails.orderId) && this.status == dashOrderDetails.status && this.noOfItems == dashOrderDetails.noOfItems && Intrinsics.e(this.ticketStatus, dashOrderDetails.ticketStatus) && Double.compare(this.amount, dashOrderDetails.amount) == 0 && this.orderCreationTime == dashOrderDetails.orderCreationTime && Intrinsics.e(this.pickupAddressName, dashOrderDetails.pickupAddressName) && Intrinsics.e(this.pickupAddressString, dashOrderDetails.pickupAddressString) && Intrinsics.e(this.pickupAddressLocation, dashOrderDetails.pickupAddressLocation) && Intrinsics.e(this.dropAddressName, dashOrderDetails.dropAddressName) && this.dropAddressType == dashOrderDetails.dropAddressType && Intrinsics.e(this.dropAddressString, dashOrderDetails.dropAddressString) && Intrinsics.e(this.dropAddressLocation, dashOrderDetails.dropAddressLocation) && this.statusUpdatedTime == dashOrderDetails.statusUpdatedTime && this.deliveryPersonInvolved == dashOrderDetails.deliveryPersonInvolved && Intrinsics.e(this.deliveryPersonName, dashOrderDetails.deliveryPersonName) && Intrinsics.e(this.deliveryPersonImage, dashOrderDetails.deliveryPersonImage) && Intrinsics.e(this.deliveryPersonNumber, dashOrderDetails.deliveryPersonNumber) && Intrinsics.e(this.deliveryPersonLocation, dashOrderDetails.deliveryPersonLocation) && Intrinsics.e(this.structuredItems, dashOrderDetails.structuredItems) && Intrinsics.e(this.unstructuredItems, dashOrderDetails.unstructuredItems) && Intrinsics.e(this.pickedStructuredItems, dashOrderDetails.pickedStructuredItems) && Intrinsics.e(this.pickedUnstructuredItems, dashOrderDetails.pickedUnstructuredItems) && Intrinsics.e(this.unpickedStructuredItems, dashOrderDetails.unpickedStructuredItems) && Intrinsics.e(this.unpickedUnstructuredItems, dashOrderDetails.unpickedUnstructuredItems) && Intrinsics.e(this.pudoItems, dashOrderDetails.pudoItems) && Intrinsics.e(this.pricingDetails, dashOrderDetails.pricingDetails) && Intrinsics.e(this.attachmentList, dashOrderDetails.attachmentList) && Intrinsics.e(this.itemTotalAmount, dashOrderDetails.itemTotalAmount) && this.isRefundInitiated == dashOrderDetails.isRefundInitiated && Intrinsics.e(this.refundInitiated, dashOrderDetails.refundInitiated) && Intrinsics.e(this.refundProcessed, dashOrderDetails.refundProcessed) && this.isStructured == dashOrderDetails.isStructured && Intrinsics.e(this.area, dashOrderDetails.area) && this.isNoRush == dashOrderDetails.isNoRush && Intrinsics.e(this.dashOrderExtraEventParams, dashOrderDetails.dashOrderExtraEventParams) && Intrinsics.e(this.historyStatus, dashOrderDetails.historyStatus) && Intrinsics.e(this.orderHistoryDetail, dashOrderDetails.orderHistoryDetail) && Intrinsics.e(this.metaDeliveryDetail, dashOrderDetails.metaDeliveryDetail) && Intrinsics.e(this.rawMetaType, dashOrderDetails.rawMetaType) && Intrinsics.e(this.mainOrderType, dashOrderDetails.mainOrderType) && Intrinsics.e(this.dealCategory, dashOrderDetails.dealCategory) && Intrinsics.e(this.itemList, dashOrderDetails.itemList) && Intrinsics.e(this.itemNames, dashOrderDetails.itemNames) && Intrinsics.e(this.paymentType, dashOrderDetails.paymentType) && Intrinsics.e(this.totalDiscountAmount, dashOrderDetails.totalDiscountAmount) && Intrinsics.e(this.pudoAmount, dashOrderDetails.pudoAmount) && Intrinsics.e(this.totalSavingsDiners, dashOrderDetails.totalSavingsDiners) && Intrinsics.e(this.isPostDDROrder, dashOrderDetails.isPostDDROrder) && Intrinsics.e(this.brandInfo, dashOrderDetails.brandInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final DashOrderExtraEventParams getDashOrderExtraEventParams() {
        return this.dashOrderExtraEventParams;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final List getUnstructuredItems() {
        return this.unstructuredItems;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDealCategory() {
        return this.dealCategory;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getDeliveryPersonName() {
        return this.deliveryPersonName;
    }

    public final int hashCode() {
        int iB = l.b(this.noOfItems, l.b(this.status, w.b(Integer.hashCode(this.type) * 31, 31, this.orderId), 31), 31);
        String str = this.ticketStatus;
        int iC = l.c(a1.b(this.amount, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.orderCreationTime);
        String str2 = this.pickupAddressName;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pickupAddressString;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        LatLng latLng = this.pickupAddressLocation;
        int iHashCode3 = (iHashCode2 + (latLng == null ? 0 : latLng.hashCode())) * 31;
        String str4 = this.dropAddressName;
        int iB2 = l.b(this.dropAddressType, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.dropAddressString;
        int iHashCode4 = (iB2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        LatLng latLng2 = this.dropAddressLocation;
        int iC2 = w.c(l.c((iHashCode4 + (latLng2 == null ? 0 : latLng2.hashCode())) * 31, 31, this.statusUpdatedTime), 31, this.deliveryPersonInvolved);
        String str6 = this.deliveryPersonName;
        int iHashCode5 = (iC2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deliveryPersonImage;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.deliveryPersonNumber;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        LatLng latLng3 = this.deliveryPersonLocation;
        int iD = l.d(l.d(l.d(l.d(l.d(l.d(l.d(l.d(l.d((iHashCode7 + (latLng3 == null ? 0 : latLng3.hashCode())) * 31, 31, this.structuredItems), 31, this.unstructuredItems), 31, this.pickedStructuredItems), 31, this.pickedUnstructuredItems), 31, this.unpickedStructuredItems), 31, this.unpickedUnstructuredItems), 31, this.pudoItems), 31, this.pricingDetails), 31, this.attachmentList);
        Double d2 = this.itemTotalAmount;
        int iC3 = w.c((iD + (d2 == null ? 0 : d2.hashCode())) * 31, 31, this.isRefundInitiated);
        String str9 = this.refundInitiated;
        int iHashCode8 = (iC3 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.refundProcessed;
        int iC4 = w.c((iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31, 31, this.isStructured);
        String str11 = this.area;
        int iHashCode9 = (this.dashOrderExtraEventParams.hashCode() + w.c((iC4 + (str11 == null ? 0 : str11.hashCode())) * 31, 31, this.isNoRush)) * 31;
        Integer num = this.historyStatus;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        OrderHistoryDetailItem orderHistoryDetailItem = this.orderHistoryDetail;
        int iHashCode11 = (iHashCode10 + (orderHistoryDetailItem == null ? 0 : orderHistoryDetailItem.hashCode())) * 31;
        MetaDeliveryDetail metaDeliveryDetail = this.metaDeliveryDetail;
        int iHashCode12 = (iHashCode11 + (metaDeliveryDetail == null ? 0 : metaDeliveryDetail.hashCode())) * 31;
        String str12 = this.rawMetaType;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.mainOrderType;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.dealCategory;
        int iB3 = w.b(l.d(l.d((iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31, 31, this.itemList), 31, this.itemNames), 31, this.paymentType);
        Double d3 = this.totalDiscountAmount;
        int iHashCode15 = (iB3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str15 = this.pudoAmount;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Double d4 = this.totalSavingsDiners;
        int iHashCode17 = (iHashCode16 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Boolean bool = this.isPostDDROrder;
        int iHashCode18 = (iHashCode17 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<DashBrandInfo> list = this.brandInfo;
        return iHashCode18 + (list != null ? list.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getDropAddressName() {
        return this.dropAddressName;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final boolean getIsNoRush() {
        return this.isNoRush;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getDropAddressString() {
        return this.dropAddressString;
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final Boolean getIsPostDDROrder() {
        return this.isPostDDROrder;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getDropAddressType() {
        return this.dropAddressType;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public final boolean getIsRefundInitiated() {
        return this.isRefundInitiated;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Integer getHistoryStatus() {
        return this.historyStatus;
    }

    /* JADX INFO: renamed from: m0, reason: from getter */
    public final boolean getIsStructured() {
        return this.isStructured;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final List getItemList() {
        return this.itemList;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final List getItemNames() {
        return this.itemNames;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getMainOrderType() {
        return this.mainOrderType;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final MetaDeliveryDetail getMetaDeliveryDetail() {
        return this.metaDeliveryDetail;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getNoOfItems() {
        return this.noOfItems;
    }

    public final String toString() {
        int i2 = this.type;
        String str = this.orderId;
        int i3 = this.status;
        int i4 = this.noOfItems;
        String str2 = this.ticketStatus;
        double d2 = this.amount;
        long j2 = this.orderCreationTime;
        String str3 = this.pickupAddressName;
        String str4 = this.pickupAddressString;
        LatLng latLng = this.pickupAddressLocation;
        String str5 = this.dropAddressName;
        int i5 = this.dropAddressType;
        String str6 = this.dropAddressString;
        LatLng latLng2 = this.dropAddressLocation;
        long j3 = this.statusUpdatedTime;
        boolean z = this.deliveryPersonInvolved;
        String str7 = this.deliveryPersonName;
        String str8 = this.deliveryPersonImage;
        String str9 = this.deliveryPersonNumber;
        LatLng latLng3 = this.deliveryPersonLocation;
        List<DashOrderItemDetails> list = this.structuredItems;
        List<DashOrderItemDetails> list2 = this.unstructuredItems;
        List<DashOrderItemDetails> list3 = this.pickedStructuredItems;
        List<DashOrderItemDetails> list4 = this.pickedUnstructuredItems;
        List<DashOrderItemDetails> list5 = this.unpickedStructuredItems;
        List<DashOrderItemDetails> list6 = this.unpickedUnstructuredItems;
        List<PudoItemDetails> list7 = this.pudoItems;
        List<DashPricingDetails> list8 = this.pricingDetails;
        List<DashAttachment> list9 = this.attachmentList;
        Double d3 = this.itemTotalAmount;
        boolean z2 = this.isRefundInitiated;
        String str10 = this.refundInitiated;
        String str11 = this.refundProcessed;
        boolean z3 = this.isStructured;
        String str12 = this.area;
        boolean z4 = this.isNoRush;
        DashOrderExtraEventParams dashOrderExtraEventParams = this.dashOrderExtraEventParams;
        Integer num = this.historyStatus;
        OrderHistoryDetailItem orderHistoryDetailItem = this.orderHistoryDetail;
        MetaDeliveryDetail metaDeliveryDetail = this.metaDeliveryDetail;
        String str13 = this.rawMetaType;
        String str14 = this.mainOrderType;
        String str15 = this.dealCategory;
        List<String> list10 = this.itemList;
        List<String> list11 = this.itemNames;
        String str16 = this.paymentType;
        Double d4 = this.totalDiscountAmount;
        String str17 = this.pudoAmount;
        Double d5 = this.totalSavingsDiners;
        Boolean bool = this.isPostDDROrder;
        List<DashBrandInfo> list12 = this.brandInfo;
        StringBuilder sbN = androidx.compose.ui.unit.a.n(i2, "DashOrderDetails(type=", ", orderId=", str, ", status=");
        l.B(i3, i4, ", noOfItems=", ", ticketStatus=", sbN);
        sbN.append(str2);
        sbN.append(", amount=");
        sbN.append(d2);
        l.C(j2, ", orderCreationTime=", ", pickupAddressName=", sbN);
        androidx.compose.ui.unit.a.z(sbN, str3, ", pickupAddressString=", str4, ", pickupAddressLocation=");
        sbN.append(latLng);
        sbN.append(", dropAddressName=");
        sbN.append(str5);
        sbN.append(", dropAddressType=");
        androidx.compose.ui.unit.a.x(sbN, i5, ", dropAddressString=", str6, ", dropAddressLocation=");
        sbN.append(latLng2);
        sbN.append(", statusUpdatedTime=");
        sbN.append(j3);
        sbN.append(", deliveryPersonInvolved=");
        sbN.append(z);
        sbN.append(", deliveryPersonName=");
        sbN.append(str7);
        androidx.compose.ui.unit.a.z(sbN, ", deliveryPersonImage=", str8, ", deliveryPersonNumber=", str9);
        sbN.append(", deliveryPersonLocation=");
        sbN.append(latLng3);
        sbN.append(", structuredItems=");
        sbN.append(list);
        sbN.append(", unstructuredItems=");
        sbN.append(list2);
        sbN.append(", pickedStructuredItems=");
        sbN.append(list3);
        sbN.append(", pickedUnstructuredItems=");
        sbN.append(list4);
        sbN.append(", unpickedStructuredItems=");
        sbN.append(list5);
        sbN.append(", unpickedUnstructuredItems=");
        sbN.append(list6);
        sbN.append(", pudoItems=");
        sbN.append(list7);
        sbN.append(", pricingDetails=");
        sbN.append(list8);
        sbN.append(", attachmentList=");
        sbN.append(list9);
        sbN.append(", itemTotalAmount=");
        sbN.append(d3);
        sbN.append(", isRefundInitiated=");
        sbN.append(z2);
        androidx.compose.ui.unit.a.z(sbN, ", refundInitiated=", str10, ", refundProcessed=", str11);
        sbN.append(", isStructured=");
        sbN.append(z3);
        sbN.append(", area=");
        sbN.append(str12);
        sbN.append(", isNoRush=");
        sbN.append(z4);
        sbN.append(", dashOrderExtraEventParams=");
        sbN.append(dashOrderExtraEventParams);
        sbN.append(", historyStatus=");
        sbN.append(num);
        sbN.append(", orderHistoryDetail=");
        sbN.append(orderHistoryDetailItem);
        sbN.append(", metaDeliveryDetail=");
        sbN.append(metaDeliveryDetail);
        sbN.append(", rawMetaType=");
        sbN.append(str13);
        androidx.compose.ui.unit.a.z(sbN, ", mainOrderType=", str14, ", dealCategory=", str15);
        sbN.append(", itemList=");
        sbN.append(list10);
        sbN.append(", itemNames=");
        sbN.append(list11);
        sbN.append(", paymentType=");
        sbN.append(str16);
        sbN.append(", totalDiscountAmount=");
        sbN.append(d4);
        sbN.append(", pudoAmount=");
        sbN.append(str17);
        sbN.append(", totalSavingsDiners=");
        sbN.append(d5);
        sbN.append(", isPostDDROrder=");
        sbN.append(bool);
        sbN.append(", brandInfo=");
        sbN.append(list12);
        sbN.append(")");
        return sbN.toString();
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final long getOrderCreationTime() {
        return this.orderCreationTime;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.type);
        parcel.writeString(this.orderId);
        parcel.writeInt(this.status);
        parcel.writeInt(this.noOfItems);
        parcel.writeString(this.ticketStatus);
        parcel.writeDouble(this.amount);
        parcel.writeLong(this.orderCreationTime);
        parcel.writeString(this.pickupAddressName);
        parcel.writeString(this.pickupAddressString);
        parcel.writeParcelable(this.pickupAddressLocation, i2);
        parcel.writeString(this.dropAddressName);
        parcel.writeInt(this.dropAddressType);
        parcel.writeString(this.dropAddressString);
        parcel.writeParcelable(this.dropAddressLocation, i2);
        parcel.writeLong(this.statusUpdatedTime);
        parcel.writeInt(this.deliveryPersonInvolved ? 1 : 0);
        parcel.writeString(this.deliveryPersonName);
        parcel.writeString(this.deliveryPersonImage);
        parcel.writeString(this.deliveryPersonNumber);
        parcel.writeParcelable(this.deliveryPersonLocation, i2);
        Iterator itR = x0.r(this.structuredItems, parcel);
        while (itR.hasNext()) {
            ((DashOrderItemDetails) itR.next()).writeToParcel(parcel, i2);
        }
        Iterator itR2 = x0.r(this.unstructuredItems, parcel);
        while (itR2.hasNext()) {
            ((DashOrderItemDetails) itR2.next()).writeToParcel(parcel, i2);
        }
        Iterator itR3 = x0.r(this.pickedStructuredItems, parcel);
        while (itR3.hasNext()) {
            ((DashOrderItemDetails) itR3.next()).writeToParcel(parcel, i2);
        }
        Iterator itR4 = x0.r(this.pickedUnstructuredItems, parcel);
        while (itR4.hasNext()) {
            ((DashOrderItemDetails) itR4.next()).writeToParcel(parcel, i2);
        }
        Iterator itR5 = x0.r(this.unpickedStructuredItems, parcel);
        while (itR5.hasNext()) {
            ((DashOrderItemDetails) itR5.next()).writeToParcel(parcel, i2);
        }
        Iterator itR6 = x0.r(this.unpickedUnstructuredItems, parcel);
        while (itR6.hasNext()) {
            ((DashOrderItemDetails) itR6.next()).writeToParcel(parcel, i2);
        }
        Iterator itR7 = x0.r(this.pudoItems, parcel);
        while (itR7.hasNext()) {
            ((PudoItemDetails) itR7.next()).writeToParcel(parcel, i2);
        }
        Iterator itR8 = x0.r(this.pricingDetails, parcel);
        while (itR8.hasNext()) {
            parcel.writeParcelable((Parcelable) itR8.next(), i2);
        }
        Iterator itR9 = x0.r(this.attachmentList, parcel);
        while (itR9.hasNext()) {
            ((DashAttachment) itR9.next()).writeToParcel(parcel, i2);
        }
        Double d2 = this.itemTotalAmount;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d2);
        }
        parcel.writeInt(this.isRefundInitiated ? 1 : 0);
        parcel.writeString(this.refundInitiated);
        parcel.writeString(this.refundProcessed);
        parcel.writeInt(this.isStructured ? 1 : 0);
        parcel.writeString(this.area);
        parcel.writeInt(this.isNoRush ? 1 : 0);
        this.dashOrderExtraEventParams.writeToParcel(parcel, i2);
        Integer num = this.historyStatus;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        OrderHistoryDetailItem orderHistoryDetailItem = this.orderHistoryDetail;
        if (orderHistoryDetailItem == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            orderHistoryDetailItem.writeToParcel(parcel, i2);
        }
        MetaDeliveryDetail metaDeliveryDetail = this.metaDeliveryDetail;
        if (metaDeliveryDetail == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            metaDeliveryDetail.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.rawMetaType);
        parcel.writeString(this.mainOrderType);
        parcel.writeString(this.dealCategory);
        parcel.writeStringList(this.itemList);
        parcel.writeStringList(this.itemNames);
        parcel.writeString(this.paymentType);
        Double d3 = this.totalDiscountAmount;
        if (d3 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d3);
        }
        parcel.writeString(this.pudoAmount);
        Double d4 = this.totalSavingsDiners;
        if (d4 == null) {
            parcel.writeInt(0);
        } else {
            j4.q(parcel, 1, d4);
        }
        Boolean bool = this.isPostDDROrder;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        List<DashBrandInfo> list = this.brandInfo;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        Iterator itN = j4.n(parcel, 1, list);
        while (itN.hasNext()) {
            ((DashBrandInfo) itN.next()).writeToParcel(parcel, i2);
        }
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final OrderHistoryDetailItem getOrderHistoryDetail() {
        return this.orderHistoryDetail;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getPaymentType() {
        return this.paymentType;
    }
}
