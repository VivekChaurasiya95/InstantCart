package in.swiggy.android.tejas.feature.order.model.network;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/k;", "", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "orderType", "b", "", "Lin/swiggy/android/tejas/feature/order/model/network/l;", "orderJobs", "Ljava/util/List;", "a", "()Ljava/util/List;", "couponCode", "getCouponCode", "", "creationTime", "J", "getCreationTime", "()J", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k {

    @SerializedName("couponCode")
    private final String couponCode;

    @SerializedName("creationTime")
    private final long creationTime;

    @SerializedName("id")
    private final String id;

    @SerializedName("orderJobs")
    @NotNull
    private final List<l> orderJobs;

    @SerializedName("orderType")
    private final String orderType;

    public k(String str, String str2, ArrayList arrayList, String str3, long j2) {
        this.id = str;
        this.orderType = str2;
        this.orderJobs = arrayList;
        this.couponCode = str3;
        this.creationTime = j2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getOrderJobs() {
        return this.orderJobs;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.id, kVar.id) && Intrinsics.e(this.orderType, kVar.orderType) && Intrinsics.e(this.orderJobs, kVar.orderJobs) && Intrinsics.e(this.couponCode, kVar.couponCode) && this.creationTime == kVar.creationTime;
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderType;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.orderJobs);
        String str3 = this.couponCode;
        return Long.hashCode(this.creationTime) + ((iD + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.orderType;
        List<l> list = this.orderJobs;
        String str3 = this.couponCode;
        long j2 = this.creationTime;
        StringBuilder sbW = w.w("DashOrder(id=", str, ", orderType=", str2, ", orderJobs=");
        androidx.activity.a.B(sbW, list, ", couponCode=", str3, ", creationTime=");
        return w.i(j2, ")", sbW);
    }
}
