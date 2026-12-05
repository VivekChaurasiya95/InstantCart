package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\nHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/RestaurantOffersData;", "", "additionalInfo", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "animationConfig", "Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "offersList", "", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/RestaurantOffersList;", "lottieUrl", "", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;Ljava/util/List;Ljava/lang/String;)V", "getAdditionalInfo", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getAnimationConfig", "()Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "getOffersList", "()Ljava/util/List;", "getLottieUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantOffersData {
    private final TextInfoV2 additionalInfo;

    @NotNull
    private final ContainerAnimation animationConfig;
    private final String lottieUrl;

    @NotNull
    private final List<RestaurantOffersList> offersList;

    public RestaurantOffersData(TextInfoV2 textInfoV2, @NotNull ContainerAnimation containerAnimation, @NotNull List<RestaurantOffersList> list, String str) {
        containerAnimation.getClass();
        list.getClass();
        this.additionalInfo = textInfoV2;
        this.animationConfig = containerAnimation;
        this.offersList = list;
        this.lottieUrl = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RestaurantOffersData copy$default(RestaurantOffersData restaurantOffersData, TextInfoV2 textInfoV2, ContainerAnimation containerAnimation, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = restaurantOffersData.additionalInfo;
        }
        if ((i2 & 2) != 0) {
            containerAnimation = restaurantOffersData.animationConfig;
        }
        if ((i2 & 4) != 0) {
            list = restaurantOffersData.offersList;
        }
        if ((i2 & 8) != 0) {
            str = restaurantOffersData.lottieUrl;
        }
        return restaurantOffersData.copy(textInfoV2, containerAnimation, list, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getAdditionalInfo() {
        return this.additionalInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContainerAnimation getAnimationConfig() {
        return this.animationConfig;
    }

    @NotNull
    public final List<RestaurantOffersList> component3() {
        return this.offersList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    @NotNull
    public final RestaurantOffersData copy(TextInfoV2 additionalInfo, @NotNull ContainerAnimation animationConfig, @NotNull List<RestaurantOffersList> offersList, String lottieUrl) {
        animationConfig.getClass();
        offersList.getClass();
        return new RestaurantOffersData(additionalInfo, animationConfig, offersList, lottieUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantOffersData)) {
            return false;
        }
        RestaurantOffersData restaurantOffersData = (RestaurantOffersData) other;
        return Intrinsics.e(this.additionalInfo, restaurantOffersData.additionalInfo) && Intrinsics.e(this.animationConfig, restaurantOffersData.animationConfig) && Intrinsics.e(this.offersList, restaurantOffersData.offersList) && Intrinsics.e(this.lottieUrl, restaurantOffersData.lottieUrl);
    }

    public final TextInfoV2 getAdditionalInfo() {
        return this.additionalInfo;
    }

    @NotNull
    public final ContainerAnimation getAnimationConfig() {
        return this.animationConfig;
    }

    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    @NotNull
    public final List<RestaurantOffersList> getOffersList() {
        return this.offersList;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.additionalInfo;
        int iD = l.d((this.animationConfig.hashCode() + ((textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31)) * 31, 31, this.offersList);
        String str = this.lottieUrl;
        return iD + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RestaurantOffersData(additionalInfo=" + this.additionalInfo + ", animationConfig=" + this.animationConfig + ", offersList=" + this.offersList + ", lottieUrl=" + this.lottieUrl + ")";
    }
}
