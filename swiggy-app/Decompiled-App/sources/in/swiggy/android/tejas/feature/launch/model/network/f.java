package in.swiggy.android.tejas.feature.launch.model.network;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/model/network/f;", "", "", "orderJobId", "Ljava/lang/String;", "getOrderJobId", "()Ljava/lang/String;", "setOrderJobId", "(Ljava/lang/String;)V", EntityTileTextContainer.TITLE, "getTitle", "setTitle", "subtitle", "getSubtitle", "setSubtitle", "orderType", "getOrderType", "setOrderType", "orderState", "getOrderState", "setOrderState", "", "etamins", "Ljava/lang/Integer;", "getEtamins", "()Ljava/lang/Integer;", "setEtamins", "(Ljava/lang/Integer;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("order_job_id")
    private String orderJobId = null;

    @SerializedName(EntityTileTextContainer.TITLE)
    private String title = null;

    @SerializedName("subtitle")
    private String subtitle = null;

    @SerializedName(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE)
    private String orderType = null;

    @SerializedName("orderJobStatus")
    private String orderState = null;

    @SerializedName("etaInMinutes")
    private Integer etamins = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.orderJobId, fVar.orderJobId) && Intrinsics.e(this.title, fVar.title) && Intrinsics.e(this.subtitle, fVar.subtitle) && Intrinsics.e(this.orderType, fVar.orderType) && Intrinsics.e(this.orderState, fVar.orderState) && Intrinsics.e(this.etamins, fVar.etamins);
    }

    public final int hashCode() {
        String str = this.orderJobId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.orderType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.orderState;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.etamins;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        String str = this.orderJobId;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.orderType;
        String str5 = this.orderState;
        Integer num = this.etamins;
        StringBuilder sbW = w.w("OrderItem(orderJobId=", str, ", title=", str2, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", orderType=", str4, ", orderState=");
        sbW.append(str5);
        sbW.append(", etamins=");
        sbW.append(num);
        sbW.append(")");
        return sbW.toString();
    }
}
