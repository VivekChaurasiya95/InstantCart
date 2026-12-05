package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsVideoData;", "Ljava/io/Serializable;", "", "resource", "Ljava/lang/String;", "getResource", "()Ljava/lang/String;", "setResource", "(Ljava/lang/String;)V", "", "mute", "Z", "getMute", "()Z", "loop", "getLoop", "thumbnail", "getThumbnail", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AdsVideoData implements Serializable {

    @SerializedName("loop")
    private final boolean loop;

    @SerializedName("mute")
    private final boolean mute;

    @SerializedName("resource")
    private String resource;

    @SerializedName("thumbnail")
    private final String thumbnail;

    public AdsVideoData(String str, String str2, boolean z, boolean z2) {
        this.resource = str;
        this.mute = z;
        this.loop = z2;
        this.thumbnail = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdsVideoData)) {
            return false;
        }
        AdsVideoData adsVideoData = (AdsVideoData) obj;
        return Intrinsics.e(this.resource, adsVideoData.resource) && this.mute == adsVideoData.mute && this.loop == adsVideoData.loop && Intrinsics.e(this.thumbnail, adsVideoData.thumbnail);
    }

    public final int hashCode() {
        String str = this.resource;
        int iC = w.c(w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.mute), 31, this.loop);
        String str2 = this.thumbnail;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.resource;
        boolean z = this.mute;
        boolean z2 = this.loop;
        String str2 = this.thumbnail;
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("AdsVideoData(resource=", str, ", mute=", z, ", loop=");
        sbR.append(z2);
        sbR.append(", thumbnail=");
        sbR.append(str2);
        sbR.append(")");
        return sbR.toString();
    }
}
