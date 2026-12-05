package in.swiggy.android.tejas.feature.listing.facets.model;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/facets/model/l;", "", "", "min", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "max", "b", "selectedMin", "e", "selectedMax", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class l {

    @SerializedName("max")
    private final Long max;

    @SerializedName("min")
    private final Long min;

    @SerializedName("selected_max")
    private final Long selectedMax;

    @SerializedName("selected_min")
    private final Long selectedMin;

    public /* synthetic */ l(int i2, Long l2, Long l3) {
        this(0L, 0L, (i2 & 4) != 0 ? 0L : l2, (i2 & 8) != 0 ? 0L : l3);
    }

    public static l a(l lVar, Long l2, Long l3) {
        return new l(lVar.min, lVar.max, l2, l3);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getSelectedMax() {
        return this.selectedMax;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getSelectedMin() {
        return this.selectedMin;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.min, lVar.min) && Intrinsics.e(this.max, lVar.max) && Intrinsics.e(this.selectedMin, lVar.selectedMin) && Intrinsics.e(this.selectedMax, lVar.selectedMax);
    }

    public final int hashCode() {
        Long l2 = this.min;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        Long l3 = this.max;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.selectedMin;
        int iHashCode3 = (iHashCode2 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.selectedMax;
        return iHashCode3 + (l5 != null ? l5.hashCode() : 0);
    }

    public final String toString() {
        return "RangeSelection(min=" + this.min + ", max=" + this.max + ", selectedMin=" + this.selectedMin + ", selectedMax=" + this.selectedMax + ")";
    }

    public l(Long l2, Long l3, Long l4, Long l5) {
        this.min = l2;
        this.max = l3;
        this.selectedMin = l4;
        this.selectedMax = l5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l() {
        Long l2 = null;
        this(15, l2, l2);
    }
}
