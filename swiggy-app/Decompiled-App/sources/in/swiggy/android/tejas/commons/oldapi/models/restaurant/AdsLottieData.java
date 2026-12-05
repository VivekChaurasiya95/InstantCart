package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsLottieData;", "Ljava/io/Serializable;", "", "resource", "Ljava/lang/String;", "getResource", "()Ljava/lang/String;", "setResource", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsLottieRepeatMode;", "repeatMode", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsLottieRepeatMode;", "getRepeatMode", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsLottieRepeatMode;", "setRepeatMode", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsLottieRepeatMode;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AdsLottieData implements Serializable {

    @SerializedName("repeat_mode")
    @NotNull
    private AdsLottieRepeatMode repeatMode;

    @SerializedName("resource")
    private String resource;

    public AdsLottieData(String str, AdsLottieRepeatMode adsLottieRepeatMode) {
        adsLottieRepeatMode.getClass();
        this.resource = str;
        this.repeatMode = adsLottieRepeatMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdsLottieData)) {
            return false;
        }
        AdsLottieData adsLottieData = (AdsLottieData) obj;
        return Intrinsics.e(this.resource, adsLottieData.resource) && this.repeatMode == adsLottieData.repeatMode;
    }

    public final int hashCode() {
        String str = this.resource;
        return this.repeatMode.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "AdsLottieData(resource=" + this.resource + ", repeatMode=" + this.repeatMode + ")";
    }
}
