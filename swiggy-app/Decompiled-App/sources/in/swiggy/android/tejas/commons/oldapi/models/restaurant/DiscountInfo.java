package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DiscountInfo;", "Ljava/io/Serializable;", "", "discountType", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "maxValue", "Ljava/lang/Double;", "b", "()Ljava/lang/Double;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscountInfo implements Serializable {

    @SerializedName("discountType")
    private final String discountType;

    @SerializedName("value")
    private final Double maxValue;

    public DiscountInfo(String str, Double d2) {
        this.discountType = str;
        this.maxValue = d2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDiscountType() {
        return this.discountType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getMaxValue() {
        return this.maxValue;
    }
}
