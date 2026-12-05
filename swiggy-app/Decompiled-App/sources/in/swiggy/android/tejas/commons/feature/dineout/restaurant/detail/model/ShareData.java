package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import androidx.activity.a;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ShareData;", "", "shareUrl", "", "frequencyCapping", "", "imageUrl", "lottieTypeMap", "", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/RxLottieType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;)V", "getShareUrl", "()Ljava/lang/String;", "getFrequencyCapping", "()I", "getImageUrl", "getLottieTypeMap", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ShareData {
    private final int frequencyCapping;

    @NotNull
    private final String imageUrl;

    @NotNull
    private final Map<RxLottieType, String> lottieTypeMap;

    @NotNull
    private final String shareUrl;

    public ShareData(@NotNull String str, int i2, @NotNull String str2, @NotNull Map<RxLottieType, String> map) {
        str.getClass();
        str2.getClass();
        map.getClass();
        this.shareUrl = str;
        this.frequencyCapping = i2;
        this.imageUrl = str2;
        this.lottieTypeMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShareData copy$default(ShareData shareData, String str, int i2, String str2, Map map, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = shareData.shareUrl;
        }
        if ((i3 & 2) != 0) {
            i2 = shareData.frequencyCapping;
        }
        if ((i3 & 4) != 0) {
            str2 = shareData.imageUrl;
        }
        if ((i3 & 8) != 0) {
            map = shareData.lottieTypeMap;
        }
        return shareData.copy(str, i2, str2, map);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getShareUrl() {
        return this.shareUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFrequencyCapping() {
        return this.frequencyCapping;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final Map<RxLottieType, String> component4() {
        return this.lottieTypeMap;
    }

    @NotNull
    public final ShareData copy(@NotNull String shareUrl, int frequencyCapping, @NotNull String imageUrl, @NotNull Map<RxLottieType, String> lottieTypeMap) {
        shareUrl.getClass();
        imageUrl.getClass();
        lottieTypeMap.getClass();
        return new ShareData(shareUrl, frequencyCapping, imageUrl, lottieTypeMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareData)) {
            return false;
        }
        ShareData shareData = (ShareData) other;
        return Intrinsics.e(this.shareUrl, shareData.shareUrl) && this.frequencyCapping == shareData.frequencyCapping && Intrinsics.e(this.imageUrl, shareData.imageUrl) && Intrinsics.e(this.lottieTypeMap, shareData.lottieTypeMap);
    }

    public final int getFrequencyCapping() {
        return this.frequencyCapping;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final Map<RxLottieType, String> getLottieTypeMap() {
        return this.lottieTypeMap;
    }

    @NotNull
    public final String getShareUrl() {
        return this.shareUrl;
    }

    public int hashCode() {
        return this.lottieTypeMap.hashCode() + w.b(l.b(this.frequencyCapping, this.shareUrl.hashCode() * 31, 31), 31, this.imageUrl);
    }

    @NotNull
    public String toString() {
        String str = this.shareUrl;
        int i2 = this.frequencyCapping;
        String str2 = this.imageUrl;
        Map<RxLottieType, String> map = this.lottieTypeMap;
        StringBuilder sbR = a.r(i2, "ShareData(shareUrl=", str, ", frequencyCapping=", ", imageUrl=");
        sbR.append(str2);
        sbR.append(", lottieTypeMap=");
        sbR.append(map);
        sbR.append(")");
        return sbR.toString();
    }
}
