package in.swiggy.android.tejas.feature.order.model.network.serialized;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\bR\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/serialized/a;", "", "", "id", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "orderType", "e", "setOrderType", "", "Lin/swiggy/android/tejas/feature/order/model/network/serialized/b;", "orderJobs", "Ljava/util/List;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/util/List;", "setOrderJobs", "(Ljava/util/List;)V", "couponCode", "a", "setCouponCode", "", "creationTime", "J", "b", "()J", "setCreationTime", "(J)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName(alternate = {"orderId"}, value = "order_id")
    private String id = null;

    @SerializedName(alternate = {"orderType"}, value = DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE)
    private String orderType = null;

    @SerializedName(alternate = {"orderJobs"}, value = "order_jobs")
    private List<b> orderJobs = null;

    @SerializedName(alternate = {"couponCode"}, value = "coupon_code")
    private String couponCode = null;

    @SerializedName(alternate = {"createdAt"}, value = "created_at")
    private long creationTime = 0;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getCreationTime() {
        return this.creationTime;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getOrderJobs() {
        return this.orderJobs;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && Intrinsics.e(this.orderType, aVar.orderType) && Intrinsics.e(this.orderJobs, aVar.orderJobs) && Intrinsics.e(this.couponCode, aVar.couponCode) && this.creationTime == aVar.creationTime;
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<b> list = this.orderJobs;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.couponCode;
        return Long.hashCode(this.creationTime) + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.orderType;
        List<b> list = this.orderJobs;
        String str3 = this.couponCode;
        long j2 = this.creationTime;
        StringBuilder sbW = w.w("DashSerializedOrder(id=", str, ", orderType=", str2, ", orderJobs=");
        androidx.activity.a.B(sbW, list, ", couponCode=", str3, ", creationTime=");
        return w.i(j2, ")", sbW);
    }
}
