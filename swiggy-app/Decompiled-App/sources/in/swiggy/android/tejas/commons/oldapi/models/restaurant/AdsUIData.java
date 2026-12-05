package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsUIData;", "Ljava/io/Serializable;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsUIDisplayType;", "adsUIDisplayTypeEnum", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsUIDisplayType;", "getAdsUIDisplayTypeEnum", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsUIDisplayType;", "setAdsUIDisplayTypeEnum", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsUIDisplayType;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsDifferentiatedUiMediaDetails;", "adsDifferentiatedMediaDetails", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsDifferentiatedUiMediaDetails;", "getAdsDifferentiatedMediaDetails", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsDifferentiatedUiMediaDetails;", "setAdsDifferentiatedMediaDetails", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsDifferentiatedUiMediaDetails;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AdsUIData implements Serializable {

    @SerializedName("differentiated_ui_media_details")
    private AdsDifferentiatedUiMediaDetails adsDifferentiatedMediaDetails;

    @SerializedName("display_type")
    private AdsUIDisplayType adsUIDisplayTypeEnum;

    public AdsUIData(AdsUIDisplayType adsUIDisplayType, AdsDifferentiatedUiMediaDetails adsDifferentiatedUiMediaDetails) {
        this.adsUIDisplayTypeEnum = adsUIDisplayType;
        this.adsDifferentiatedMediaDetails = adsDifferentiatedUiMediaDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdsUIData)) {
            return false;
        }
        AdsUIData adsUIData = (AdsUIData) obj;
        return this.adsUIDisplayTypeEnum == adsUIData.adsUIDisplayTypeEnum && Intrinsics.e(this.adsDifferentiatedMediaDetails, adsUIData.adsDifferentiatedMediaDetails);
    }

    public final int hashCode() {
        AdsUIDisplayType adsUIDisplayType = this.adsUIDisplayTypeEnum;
        int iHashCode = (adsUIDisplayType == null ? 0 : adsUIDisplayType.hashCode()) * 31;
        AdsDifferentiatedUiMediaDetails adsDifferentiatedUiMediaDetails = this.adsDifferentiatedMediaDetails;
        return iHashCode + (adsDifferentiatedUiMediaDetails != null ? adsDifferentiatedUiMediaDetails.hashCode() : 0);
    }

    public final String toString() {
        return "AdsUIData(adsUIDisplayTypeEnum=" + this.adsUIDisplayTypeEnum + ", adsDifferentiatedMediaDetails=" + this.adsDifferentiatedMediaDetails + ")";
    }
}
