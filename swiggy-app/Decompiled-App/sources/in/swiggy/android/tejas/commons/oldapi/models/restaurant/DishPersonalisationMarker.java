package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DishPersonalisationMarker;", "Ljava/io/Serializable;", "", "ratingText", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setRatingText", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DishOrderedCount;", "orderedCount", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DishOrderedCount;", "a", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DishOrderedCount;", "setOrderedCount", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DishOrderedCount;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DishPersonalisationMarker implements Serializable {

    @SerializedName("marker_type")
    @NotNull
    private DishOrderedCount orderedCount;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    @NotNull
    private String ratingText;

    public DishPersonalisationMarker(String str, DishOrderedCount dishOrderedCount) {
        str.getClass();
        dishOrderedCount.getClass();
        this.ratingText = str;
        this.orderedCount = dishOrderedCount;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DishOrderedCount getOrderedCount() {
        return this.orderedCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRatingText() {
        return this.ratingText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DishPersonalisationMarker)) {
            return false;
        }
        DishPersonalisationMarker dishPersonalisationMarker = (DishPersonalisationMarker) obj;
        return Intrinsics.e(this.ratingText, dishPersonalisationMarker.ratingText) && this.orderedCount == dishPersonalisationMarker.orderedCount;
    }

    public final int hashCode() {
        return this.orderedCount.hashCode() + (this.ratingText.hashCode() * 31);
    }

    public final String toString() {
        return "DishPersonalisationMarker(ratingText=" + this.ratingText + ", orderedCount=" + this.orderedCount + ")";
    }
}
