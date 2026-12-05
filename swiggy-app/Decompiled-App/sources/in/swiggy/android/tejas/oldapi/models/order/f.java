package in.swiggy.android.tejas.oldapi.models.order;

import com.swiggy.gandalf.widgets.v2.OrderStatus;
import com.swiggy.gandalf.widgets.v2.RefundStatus;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final List<in.swiggy.android.tejas.feature.order.history.model.a> actions;
    private final boolean isActiveOrder;
    private final boolean isHelpDisabled;

    @NotNull
    private final String orderId;

    @NotNull
    private final OrderStatus orderStatus;

    @NotNull
    private final String orderedTime;

    @NotNull
    private final RefundStatus refundStatus;

    @NotNull
    private final List<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c> shipments;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String timestamp;

    @NotNull
    private final String title;

    @NotNull
    private final String totalAmount;

    public f(String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, RefundStatus refundStatus, ArrayList arrayList2, boolean z, boolean z2, OrderStatus orderStatus) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        refundStatus.getClass();
        orderStatus.getClass();
        this.orderId = str;
        this.timestamp = str2;
        this.orderedTime = str3;
        this.title = str4;
        this.subtitle = str5;
        this.totalAmount = str6;
        this.shipments = arrayList;
        this.refundStatus = refundStatus;
        this.actions = arrayList2;
        this.isActiveOrder = z;
        this.isHelpDisabled = z2;
        this.orderStatus = orderStatus;
    }

    public final List a() {
        return this.actions;
    }

    public final String b() {
        return this.orderId;
    }

    public final OrderStatus c() {
        return this.orderStatus;
    }

    public final String d() {
        return this.orderedTime;
    }

    public final RefundStatus e() {
        return this.refundStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.orderId, fVar.orderId) && Intrinsics.e(this.timestamp, fVar.timestamp) && Intrinsics.e(this.orderedTime, fVar.orderedTime) && Intrinsics.e(this.title, fVar.title) && Intrinsics.e(this.subtitle, fVar.subtitle) && Intrinsics.e(this.totalAmount, fVar.totalAmount) && Intrinsics.e(this.shipments, fVar.shipments) && Intrinsics.e(this.refundStatus, fVar.refundStatus) && Intrinsics.e(this.actions, fVar.actions) && this.isActiveOrder == fVar.isActiveOrder && this.isHelpDisabled == fVar.isHelpDisabled && Intrinsics.e(this.orderStatus, fVar.orderStatus);
    }

    public final List f() {
        return this.shipments;
    }

    public final String g() {
        return this.subtitle;
    }

    public final String h() {
        return this.timestamp;
    }

    public final int hashCode() {
        return this.orderStatus.hashCode() + w.c(w.c(androidx.camera.camera2.internal.l.d((this.refundStatus.hashCode() + androidx.camera.camera2.internal.l.d(w.b(w.b(w.b(w.b(w.b(this.orderId.hashCode() * 31, 31, this.timestamp), 31, this.orderedTime), 31, this.title), 31, this.subtitle), 31, this.totalAmount), 31, this.shipments)) * 31, 31, this.actions), 31, this.isActiveOrder), 31, this.isHelpDisabled);
    }

    public final String i() {
        return this.title;
    }

    public final String j() {
        return this.totalAmount;
    }

    public final boolean k() {
        return this.isActiveOrder;
    }

    public final boolean l() {
        return this.isHelpDisabled;
    }

    public final String toString() {
        String str = this.orderId;
        String str2 = this.timestamp;
        String str3 = this.orderedTime;
        String str4 = this.title;
        String str5 = this.subtitle;
        String str6 = this.totalAmount;
        List<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c> list = this.shipments;
        RefundStatus refundStatus = this.refundStatus;
        List<in.swiggy.android.tejas.feature.order.history.model.a> list2 = this.actions;
        boolean z = this.isActiveOrder;
        boolean z2 = this.isHelpDisabled;
        OrderStatus orderStatus = this.orderStatus;
        StringBuilder sbW = w.w("GiftingOrderSummary(orderId=", str, ", timestamp=", str2, ", orderedTime=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", title=", str4, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", totalAmount=", str6, ", shipments=");
        sbW.append(list);
        sbW.append(", refundStatus=");
        sbW.append(refundStatus);
        sbW.append(", actions=");
        sbW.append(list2);
        sbW.append(", isActiveOrder=");
        sbW.append(z);
        sbW.append(", isHelpDisabled=");
        sbW.append(z2);
        sbW.append(", orderStatus=");
        sbW.append(orderStatus);
        sbW.append(")");
        return sbW.toString();
    }
}
