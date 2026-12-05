package in.swiggy.android.tejas.oldapi.network.responses.orderhistory;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/c;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "f", "()Ljava/lang/String;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "b", "status", "e", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/f;", "total", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/f;", "g", "()Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/f;", "businessLine", "a", "", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/h$a;", "shipments", "Ljava/util/List;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/util/List;", "refundStatus", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("business_line")
    @NotNull
    private final String businessLine;

    @NotNull
    private final String description;

    @SerializedName("refund_status")
    @NotNull
    private final String refundStatus;

    @NotNull
    private final List<h.a> shipments;

    @NotNull
    private final String status;

    @NotNull
    private final String title;

    @NotNull
    private final f total;

    public c() {
        f fVar = new f(0);
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.title = "";
        this.description = "";
        this.status = "";
        this.total = fVar;
        this.businessLine = "";
        this.shipments = emptyList;
        this.refundStatus = "";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBusinessLine() {
        return this.businessLine;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRefundStatus() {
        return this.refundStatus;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getShipments() {
        return this.shipments;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.description, cVar.description) && Intrinsics.e(this.status, cVar.status) && Intrinsics.e(this.total, cVar.total) && Intrinsics.e(this.businessLine, cVar.businessLine) && Intrinsics.e(this.shipments, cVar.shipments) && Intrinsics.e(this.refundStatus, cVar.refundStatus);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final f getTotal() {
        return this.total;
    }

    public final int hashCode() {
        return this.refundStatus.hashCode() + l.d(w.b((this.total.hashCode() + w.b(w.b(this.title.hashCode() * 31, 31, this.description), 31, this.status)) * 31, 31, this.businessLine), 31, this.shipments);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.description;
        String str3 = this.status;
        f fVar = this.total;
        String str4 = this.businessLine;
        List<h.a> list = this.shipments;
        String str5 = this.refundStatus;
        StringBuilder sbW = w.w("OrderDataV2(title=", str, ", description=", str2, ", status=");
        sbW.append(str3);
        sbW.append(", total=");
        sbW.append(fVar);
        sbW.append(", businessLine=");
        androidx.activity.a.A(sbW, str4, ", shipments=", list, ", refundStatus=");
        return l.v(sbW, str5, ")");
    }
}
