package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.internal.ads.a;
import defpackage.w;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/FavouriteData;", "", "isFavourite", "", "frequencyCapping", "", "imageUrl", "", "lottieTypeMap", "", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/RxLottieType;", "<init>", "(ZILjava/lang/String;Ljava/util/Map;)V", "()Z", "getFrequencyCapping", "()I", "getImageUrl", "()Ljava/lang/String;", "getLottieTypeMap", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FavouriteData {
    private final int frequencyCapping;

    @NotNull
    private final String imageUrl;
    private final boolean isFavourite;

    @NotNull
    private final Map<RxLottieType, String> lottieTypeMap;

    public FavouriteData(boolean z, int i2, @NotNull String str, @NotNull Map<RxLottieType, String> map) {
        str.getClass();
        map.getClass();
        this.isFavourite = z;
        this.frequencyCapping = i2;
        this.imageUrl = str;
        this.lottieTypeMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FavouriteData copy$default(FavouriteData favouriteData, boolean z, int i2, String str, Map map, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = favouriteData.isFavourite;
        }
        if ((i3 & 2) != 0) {
            i2 = favouriteData.frequencyCapping;
        }
        if ((i3 & 4) != 0) {
            str = favouriteData.imageUrl;
        }
        if ((i3 & 8) != 0) {
            map = favouriteData.lottieTypeMap;
        }
        return favouriteData.copy(z, i2, str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsFavourite() {
        return this.isFavourite;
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
    public final FavouriteData copy(boolean isFavourite, int frequencyCapping, @NotNull String imageUrl, @NotNull Map<RxLottieType, String> lottieTypeMap) {
        imageUrl.getClass();
        lottieTypeMap.getClass();
        return new FavouriteData(isFavourite, frequencyCapping, imageUrl, lottieTypeMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FavouriteData)) {
            return false;
        }
        FavouriteData favouriteData = (FavouriteData) other;
        return this.isFavourite == favouriteData.isFavourite && this.frequencyCapping == favouriteData.frequencyCapping && Intrinsics.e(this.imageUrl, favouriteData.imageUrl) && Intrinsics.e(this.lottieTypeMap, favouriteData.lottieTypeMap);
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

    public int hashCode() {
        return this.lottieTypeMap.hashCode() + w.b(l.b(this.frequencyCapping, Boolean.hashCode(this.isFavourite) * 31, 31), 31, this.imageUrl);
    }

    public final boolean isFavourite() {
        return this.isFavourite;
    }

    @NotNull
    public String toString() {
        boolean z = this.isFavourite;
        int i2 = this.frequencyCapping;
        String str = this.imageUrl;
        Map<RxLottieType, String> map = this.lottieTypeMap;
        StringBuilder sbI = a.i("FavouriteData(isFavourite=", ", frequencyCapping=", i2, ", imageUrl=", z);
        sbI.append(str);
        sbI.append(", lottieTypeMap=");
        sbI.append(map);
        sbI.append(")");
        return sbI.toString();
    }
}
