package in.swiggy.android.tejas.oldapi.network.responses.orderhistory;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.gandalf.widgets.v2.OrderStatus;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/h$a;", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/h;", "", "orderId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "e", "status", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/g;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", "a", "()Ljava/util/List;", "Lin/swiggy/android/tejas/feature/order/history/model/d;", "ratingInfoIM", "Lin/swiggy/android/tejas/feature/order/history/model/d;", "c", "()Lin/swiggy/android/tejas/feature/order/history/model/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class a extends h {

        @NotNull
        private final List<g> items;

        @SerializedName("order_id")
        @NotNull
        private final String orderId;

        @SerializedName("rating_info")
        private final in.swiggy.android.tejas.feature.order.history.model.d ratingInfoIM;

        @NotNull
        private final String status;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a() {
            super(0);
            EmptyList emptyList = EmptyList.f87280a;
            emptyList.getClass();
            this.orderId = "";
            this.title = "";
            this.status = "";
            this.items = emptyList;
            this.ratingInfoIM = null;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getItems() {
            return this.items;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final in.swiggy.android.tejas.feature.order.history.model.d getRatingInfoIM() {
            return this.ratingInfoIM;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.e(this.orderId, aVar.orderId) && Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.status, aVar.status) && Intrinsics.e(this.items, aVar.items) && Intrinsics.e(this.ratingInfoIM, aVar.ratingInfoIM);
        }

        public final int hashCode() {
            int iD = l.d(w.b(w.b(this.orderId.hashCode() * 31, 31, this.title), 31, this.status), 31, this.items);
            in.swiggy.android.tejas.feature.order.history.model.d dVar = this.ratingInfoIM;
            return iD + (dVar == null ? 0 : dVar.hashCode());
        }

        public final String toString() {
            String str = this.orderId;
            String str2 = this.title;
            String str3 = this.status;
            List<g> list = this.items;
            in.swiggy.android.tejas.feature.order.history.model.d dVar = this.ratingInfoIM;
            StringBuilder sbW = w.w("DashShipment(orderId=", str, ", title=", str2, ", status=");
            androidx.activity.a.A(sbW, str3, ", items=", list, ", ratingInfoIM=");
            sbW.append(dVar);
            sbW.append(")");
            return sbW.toString();
        }
    }

    public /* synthetic */ h(int i2) {
        this();
    }

    private h() {
    }

    public static final class b extends h {
        private final in.swiggy.android.tejas.feature.order.history.model.a action;

        @NotNull
        private final String childOrderId;
        private final in.swiggy.android.tejas.feature.order.history.model.h deliveryRating;
        private final in.swiggy.android.tejas.feature.order.history.model.h foodRating;
        private final boolean isActiveOrder;
        private boolean isRefundAvailable;
        private final String orderStatus;
        private Integer orderStatusIcon;
        private String orderStatusText;
        private final String orderedItems;
        private boolean showOrderStatus;

        @NotNull
        private final String title;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(String str, String str2, String str3, String str4, boolean z, in.swiggy.android.tejas.feature.order.history.model.a aVar, in.swiggy.android.tejas.feature.order.history.model.h hVar, in.swiggy.android.tejas.feature.order.history.model.h hVar2, int i2) {
            str = (i2 & 1) != 0 ? "" : str;
            str2 = (i2 & 2) != 0 ? "" : str2;
            str3 = (i2 & 4) != 0 ? null : str3;
            str4 = (i2 & 8) != 0 ? null : str4;
            int i3 = 0;
            z = (i2 & 16) != 0 ? false : z;
            aVar = (i2 & 64) != 0 ? null : aVar;
            hVar = (i2 & 128) != 0 ? null : hVar;
            hVar2 = (i2 & 256) != 0 ? null : hVar2;
            str.getClass();
            str2.getClass();
            super(i3);
            this.childOrderId = str;
            this.title = str2;
            this.orderStatus = str3;
            this.orderedItems = str4;
            this.isActiveOrder = z;
            this.isRefundAvailable = false;
            this.action = aVar;
            this.foodRating = hVar;
            this.deliveryRating = hVar2;
        }

        public final in.swiggy.android.tejas.feature.order.history.model.a a() {
            return this.action;
        }

        public final String b() {
            return this.childOrderId;
        }

        public final in.swiggy.android.tejas.feature.order.history.model.h c() {
            return this.deliveryRating;
        }

        public final in.swiggy.android.tejas.feature.order.history.model.h d() {
            return this.foodRating;
        }

        public final String e() {
            return this.orderStatus;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.e(this.childOrderId, bVar.childOrderId) && Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.orderStatus, bVar.orderStatus) && Intrinsics.e(this.orderedItems, bVar.orderedItems) && this.isActiveOrder == bVar.isActiveOrder && this.isRefundAvailable == bVar.isRefundAvailable && Intrinsics.e(this.action, bVar.action) && Intrinsics.e(this.foodRating, bVar.foodRating) && Intrinsics.e(this.deliveryRating, bVar.deliveryRating);
        }

        public final Integer f() {
            return this.orderStatusIcon;
        }

        public final String g() {
            return this.orderStatusText;
        }

        public final String h() {
            return this.orderedItems;
        }

        public final int hashCode() {
            int iB = w.b(this.childOrderId.hashCode() * 31, 31, this.title);
            String str = this.orderStatus;
            int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.orderedItems;
            int iC = w.c(w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isActiveOrder), 31, this.isRefundAvailable);
            in.swiggy.android.tejas.feature.order.history.model.a aVar = this.action;
            int iHashCode2 = (iC + (aVar == null ? 0 : aVar.hashCode())) * 31;
            in.swiggy.android.tejas.feature.order.history.model.h hVar = this.foodRating;
            int iHashCode3 = (iHashCode2 + (hVar == null ? 0 : hVar.hashCode())) * 31;
            in.swiggy.android.tejas.feature.order.history.model.h hVar2 = this.deliveryRating;
            return iHashCode3 + (hVar2 != null ? hVar2.hashCode() : 0);
        }

        public final String i() {
            return this.title;
        }

        public final boolean j() {
            return this.isActiveOrder;
        }

        public final boolean k() {
            return this.isRefundAvailable;
        }

        public final void l(Integer num) {
            this.orderStatusIcon = num;
        }

        public final void m(String str) {
            this.orderStatusText = str;
        }

        public final void n(boolean z) {
            this.isRefundAvailable = z;
        }

        public final void o(boolean z) {
            this.showOrderStatus = z;
        }

        public final String toString() {
            String str = this.childOrderId;
            String str2 = this.title;
            String str3 = this.orderStatus;
            String str4 = this.orderedItems;
            boolean z = this.isActiveOrder;
            boolean z2 = this.isRefundAvailable;
            in.swiggy.android.tejas.feature.order.history.model.a aVar = this.action;
            in.swiggy.android.tejas.feature.order.history.model.h hVar = this.foodRating;
            in.swiggy.android.tejas.feature.order.history.model.h hVar2 = this.deliveryRating;
            StringBuilder sbW = w.w("FoodShipment(childOrderId=", str, ", title=", str2, ", orderStatus=");
            androidx.compose.ui.unit.a.z(sbW, str3, ", orderedItems=", str4, ", isActiveOrder=");
            com.airbnb.lottie.compose.a.A(sbW, z, ", isRefundAvailable=", z2, ", action=");
            sbW.append(aVar);
            sbW.append(", foodRating=");
            sbW.append(hVar);
            sbW.append(", deliveryRating=");
            sbW.append(hVar2);
            sbW.append(")");
            return sbW.toString();
        }

        public b() {
            this(null, null, null, null, false, null, null, null, 511);
        }
    }

    public static final class c extends h {

        @NotNull
        private final BusinessLine businessLine;
        private final boolean isActiveOrder;
        private boolean isRefundAvailable;

        @NotNull
        private final String itemSummary;

        @NotNull
        private final String orderId;

        @NotNull
        private final List<in.swiggy.android.tejas.oldapi.models.order.e> orderItems;

        @NotNull
        private final OrderStatus orderStatus;
        private Integer orderStatusIcon;
        private String orderStatusText;
        private boolean showOrderStatus;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, BusinessLine businessLine, OrderStatus orderStatus, ArrayList arrayList, String str3, int i2) {
            super(0);
            str = (i2 & 1) != 0 ? "" : str;
            str2 = (i2 & 2) != 0 ? "" : str2;
            businessLine = (i2 & 4) != 0 ? BusinessLine.BUSINESS_LINE_INVALID.INSTANCE : businessLine;
            orderStatus = (i2 & 8) != 0 ? OrderStatus.ORDER_STATUS_INVALID.INSTANCE : orderStatus;
            List<in.swiggy.android.tejas.oldapi.models.order.e> list = (i2 & 16) != 0 ? EmptyList.f87280a : arrayList;
            str3 = (i2 & 128) != 0 ? "" : str3;
            str.getClass();
            str2.getClass();
            businessLine.getClass();
            orderStatus.getClass();
            list.getClass();
            str3.getClass();
            this.orderId = str;
            this.title = str2;
            this.businessLine = businessLine;
            this.orderStatus = orderStatus;
            this.orderItems = list;
            this.isActiveOrder = false;
            this.isRefundAvailable = false;
            this.itemSummary = str3;
        }

        public final List a() {
            return this.orderItems;
        }

        public final OrderStatus b() {
            return this.orderStatus;
        }

        public final Integer c() {
            return this.orderStatusIcon;
        }

        public final String d() {
            return this.orderStatusText;
        }

        public final String e() {
            return this.title;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.e(this.orderId, cVar.orderId) && Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.businessLine, cVar.businessLine) && Intrinsics.e(this.orderStatus, cVar.orderStatus) && Intrinsics.e(this.orderItems, cVar.orderItems) && this.isActiveOrder == cVar.isActiveOrder && this.isRefundAvailable == cVar.isRefundAvailable && Intrinsics.e(this.itemSummary, cVar.itemSummary);
        }

        public final boolean f() {
            return this.isRefundAvailable;
        }

        public final void g(Integer num) {
            this.orderStatusIcon = num;
        }

        public final void h(String str) {
            this.orderStatusText = str;
        }

        public final int hashCode() {
            return this.itemSummary.hashCode() + w.c(w.c(l.d((this.orderStatus.hashCode() + ((this.businessLine.hashCode() + w.b(this.orderId.hashCode() * 31, 31, this.title)) * 31)) * 31, 31, this.orderItems), 31, this.isActiveOrder), 31, this.isRefundAvailable);
        }

        public final void i(boolean z) {
            this.isRefundAvailable = z;
        }

        public final void j(boolean z) {
            this.showOrderStatus = z;
        }

        public final String toString() {
            String str = this.orderId;
            String str2 = this.title;
            BusinessLine businessLine = this.businessLine;
            OrderStatus orderStatus = this.orderStatus;
            List<in.swiggy.android.tejas.oldapi.models.order.e> list = this.orderItems;
            boolean z = this.isActiveOrder;
            boolean z2 = this.isRefundAvailable;
            String str3 = this.itemSummary;
            StringBuilder sbW = w.w("GiftingShipment(orderId=", str, ", title=", str2, ", businessLine=");
            sbW.append(businessLine);
            sbW.append(", orderStatus=");
            sbW.append(orderStatus);
            sbW.append(", orderItems=");
            sbW.append(list);
            sbW.append(", isActiveOrder=");
            sbW.append(z);
            sbW.append(", isRefundAvailable=");
            sbW.append(z2);
            sbW.append(", itemSummary=");
            sbW.append(str3);
            sbW.append(")");
            return sbW.toString();
        }

        public c() {
            this(null, null, null, null, null, null, 255);
        }
    }
}
