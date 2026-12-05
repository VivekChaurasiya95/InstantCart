package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsDifferentiatedUiMediaDetails;", "Ljava/io/Serializable;", "", "maxDuration", "Ljava/lang/Long;", "getMaxDuration", "()Ljava/lang/Long;", "setMaxDuration", "(Ljava/lang/Long;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsMediaType;", "adsMediaEnum", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsMediaType;", "getAdsMediaEnum", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsMediaType;", "setAdsMediaEnum", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsMediaType;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsLottieData;", "adsLottie", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsLottieData;", "getAdsLottie", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsLottieData;", "setAdsLottie", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsLottieData;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsVideoData;", "adsVideo", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsVideoData;", "getAdsVideo", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsVideoData;", "setAdsVideo", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsVideoData;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsImageAnimationDetailsData;", "imageAnimation", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsImageAnimationDetailsData;", "getImageAnimation", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsImageAnimationDetailsData;", "setImageAnimation", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/AdsImageAnimationDetailsData;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AdsDifferentiatedUiMediaDetails implements Serializable {

    @SerializedName("lottie")
    private AdsLottieData adsLottie;

    @SerializedName("media_type")
    private AdsMediaType adsMediaEnum;

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO)
    private AdsVideoData adsVideo;

    @SerializedName("image_animation")
    private AdsImageAnimationDetailsData imageAnimation;

    @SerializedName("max_duration")
    private Long maxDuration;

    public AdsDifferentiatedUiMediaDetails(Long l2, AdsMediaType adsMediaType, AdsLottieData adsLottieData, AdsVideoData adsVideoData, AdsImageAnimationDetailsData adsImageAnimationDetailsData) {
        this.maxDuration = l2;
        this.adsMediaEnum = adsMediaType;
        this.adsLottie = adsLottieData;
        this.adsVideo = adsVideoData;
        this.imageAnimation = adsImageAnimationDetailsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdsDifferentiatedUiMediaDetails)) {
            return false;
        }
        AdsDifferentiatedUiMediaDetails adsDifferentiatedUiMediaDetails = (AdsDifferentiatedUiMediaDetails) obj;
        return Intrinsics.e(this.maxDuration, adsDifferentiatedUiMediaDetails.maxDuration) && this.adsMediaEnum == adsDifferentiatedUiMediaDetails.adsMediaEnum && Intrinsics.e(this.adsLottie, adsDifferentiatedUiMediaDetails.adsLottie) && Intrinsics.e(this.adsVideo, adsDifferentiatedUiMediaDetails.adsVideo) && Intrinsics.e(this.imageAnimation, adsDifferentiatedUiMediaDetails.imageAnimation);
    }

    public final int hashCode() {
        Long l2 = this.maxDuration;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        AdsMediaType adsMediaType = this.adsMediaEnum;
        int iHashCode2 = (iHashCode + (adsMediaType == null ? 0 : adsMediaType.hashCode())) * 31;
        AdsLottieData adsLottieData = this.adsLottie;
        int iHashCode3 = (iHashCode2 + (adsLottieData == null ? 0 : adsLottieData.hashCode())) * 31;
        AdsVideoData adsVideoData = this.adsVideo;
        int iHashCode4 = (iHashCode3 + (adsVideoData == null ? 0 : adsVideoData.hashCode())) * 31;
        AdsImageAnimationDetailsData adsImageAnimationDetailsData = this.imageAnimation;
        return iHashCode4 + (adsImageAnimationDetailsData != null ? adsImageAnimationDetailsData.hashCode() : 0);
    }

    public final String toString() {
        return "AdsDifferentiatedUiMediaDetails(maxDuration=" + this.maxDuration + ", adsMediaEnum=" + this.adsMediaEnum + ", adsLottie=" + this.adsLottie + ", adsVideo=" + this.adsVideo + ", imageAnimation=" + this.imageAnimation + ")";
    }

    public AdsDifferentiatedUiMediaDetails() {
        this(null, null, null, null, null);
    }
}
