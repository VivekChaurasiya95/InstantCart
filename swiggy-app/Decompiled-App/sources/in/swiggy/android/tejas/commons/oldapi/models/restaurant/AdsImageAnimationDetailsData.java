package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsImageAnimationDetailsData;", "Ljava/io/Serializable;", "", "delay", "Ljava/lang/Long;", "getDelay", "()Ljava/lang/Long;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsAnimationRepeatMode;", "repeatMode", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsAnimationRepeatMode;", "getRepeatMode", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsAnimationRepeatMode;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AdsImageAnimationDetailsData implements Serializable {

    @SerializedName("delay")
    private final Long delay;

    @SerializedName("repeat_mode")
    @NotNull
    private final AdsAnimationRepeatMode repeatMode;

    public AdsImageAnimationDetailsData(Long l2, AdsAnimationRepeatMode adsAnimationRepeatMode) {
        adsAnimationRepeatMode.getClass();
        this.delay = l2;
        this.repeatMode = adsAnimationRepeatMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdsImageAnimationDetailsData)) {
            return false;
        }
        AdsImageAnimationDetailsData adsImageAnimationDetailsData = (AdsImageAnimationDetailsData) obj;
        return Intrinsics.e(this.delay, adsImageAnimationDetailsData.delay) && this.repeatMode == adsImageAnimationDetailsData.repeatMode;
    }

    public final int hashCode() {
        Long l2 = this.delay;
        return this.repeatMode.hashCode() + ((l2 == null ? 0 : l2.hashCode()) * 31);
    }

    public final String toString() {
        return "AdsImageAnimationDetailsData(delay=" + this.delay + ", repeatMode=" + this.repeatMode + ")";
    }
}
