package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010*\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantItemNudge;", "Ljava/io/Serializable;", "", "minValue", "Ljava/lang/Double;", "getMinValue", "()Ljava/lang/Double;", "maxValue", "b", "", HexAttribute.HEX_ATTR_THREAD_PRI, "Ljava/lang/Integer;", "getPriority", "()Ljava/lang/Integer;", "", "couponCode", "Ljava/lang/String;", "getCouponCode", "()Ljava/lang/String;", "lockedMessage", "a", "unlockedMessage", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "minItemCount", "I", "getMinItemCount", "()I", "maxItemCount", "getMaxItemCount", "type", "getType", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DiscountInfo;", "discountInfo", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DiscountInfo;", "getDiscountInfo", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DiscountInfo;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MovComputationType;", "movComputationType", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MovComputationType;", "c", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MovComputationType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantItemNudge implements Serializable {
    private final String couponCode;
    private final CTA cta;
    private final DiscountInfo discountInfo;
    private final String lockedMessage;
    private final int maxItemCount;
    private final Double maxValue;
    private final int minItemCount;
    private final Double minValue;

    @NotNull
    private final MovComputationType movComputationType;
    private final Integer priority;
    private final String type;
    private final String unlockedMessage;

    public RestaurantItemNudge(Double d2, Double d3, Integer num, String str, String str2, String str3, int i2, int i3, String str4, CTA cta, DiscountInfo discountInfo, MovComputationType movComputationType) {
        movComputationType.getClass();
        this.minValue = d2;
        this.maxValue = d3;
        this.priority = num;
        this.couponCode = str;
        this.lockedMessage = str2;
        this.unlockedMessage = str3;
        this.minItemCount = i2;
        this.maxItemCount = i3;
        this.type = str4;
        this.cta = cta;
        this.discountInfo = discountInfo;
        this.movComputationType = movComputationType;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLockedMessage() {
        return this.lockedMessage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getMaxValue() {
        return this.maxValue;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final MovComputationType getMovComputationType() {
        return this.movComputationType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getUnlockedMessage() {
        return this.unlockedMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestaurantItemNudge)) {
            return false;
        }
        RestaurantItemNudge restaurantItemNudge = (RestaurantItemNudge) obj;
        return Intrinsics.e(this.minValue, restaurantItemNudge.minValue) && Intrinsics.e(this.maxValue, restaurantItemNudge.maxValue) && Intrinsics.e(this.priority, restaurantItemNudge.priority) && Intrinsics.e(this.couponCode, restaurantItemNudge.couponCode) && Intrinsics.e(this.lockedMessage, restaurantItemNudge.lockedMessage) && Intrinsics.e(this.unlockedMessage, restaurantItemNudge.unlockedMessage) && this.minItemCount == restaurantItemNudge.minItemCount && this.maxItemCount == restaurantItemNudge.maxItemCount && Intrinsics.e(this.type, restaurantItemNudge.type) && Intrinsics.e(this.cta, restaurantItemNudge.cta) && Intrinsics.e(this.discountInfo, restaurantItemNudge.discountInfo) && this.movComputationType == restaurantItemNudge.movComputationType;
    }

    public final int hashCode() {
        Double d2 = this.minValue;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.maxValue;
        int iHashCode2 = (iHashCode + (d3 == null ? 0 : d3.hashCode())) * 31;
        Integer num = this.priority;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.couponCode;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lockedMessage;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.unlockedMessage;
        int iB = androidx.camera.camera2.internal.l.b(this.maxItemCount, androidx.camera.camera2.internal.l.b(this.minItemCount, (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31);
        String str4 = this.type;
        int iHashCode6 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode7 = (iHashCode6 + (cta == null ? 0 : cta.hashCode())) * 31;
        DiscountInfo discountInfo = this.discountInfo;
        return this.movComputationType.hashCode() + ((iHashCode7 + (discountInfo != null ? discountInfo.hashCode() : 0)) * 31);
    }

    public final String toString() {
        Double d2 = this.minValue;
        Double d3 = this.maxValue;
        Integer num = this.priority;
        String str = this.couponCode;
        String str2 = this.lockedMessage;
        String str3 = this.unlockedMessage;
        int i2 = this.minItemCount;
        int i3 = this.maxItemCount;
        String str4 = this.type;
        CTA cta = this.cta;
        DiscountInfo discountInfo = this.discountInfo;
        MovComputationType movComputationType = this.movComputationType;
        StringBuilder sb = new StringBuilder("RestaurantItemNudge(minValue=");
        sb.append(d2);
        sb.append(", maxValue=");
        sb.append(d3);
        sb.append(", priority=");
        a1.y(num, ", couponCode=", str, ", lockedMessage=", sb);
        androidx.compose.ui.unit.a.z(sb, str2, ", unlockedMessage=", str3, ", minItemCount=");
        androidx.camera.camera2.internal.l.B(i2, i3, ", maxItemCount=", ", type=", sb);
        sb.append(str4);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", discountInfo=");
        sb.append(discountInfo);
        sb.append(", movComputationType=");
        sb.append(movComputationType);
        sb.append(")");
        return sb.toString();
    }

    public RestaurantItemNudge() {
        this(null, null, null, null, null, null, 0, Integer.MAX_VALUE, null, null, null, MovComputationType.MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE);
    }
}
