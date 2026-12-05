package in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/MediaCreative;", "", "assetId", "", "creativeType", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/MediaCreativeType;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/MediaCreativeType;)V", "getAssetId", "()Ljava/lang/String;", "getCreativeType", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/MediaCreativeType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MediaCreative {

    @NotNull
    private final String assetId;

    @NotNull
    private final MediaCreativeType creativeType;

    public MediaCreative(@NotNull String str, @NotNull MediaCreativeType mediaCreativeType) {
        str.getClass();
        mediaCreativeType.getClass();
        this.assetId = str;
        this.creativeType = mediaCreativeType;
    }

    public static /* synthetic */ MediaCreative copy$default(MediaCreative mediaCreative, String str, MediaCreativeType mediaCreativeType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mediaCreative.assetId;
        }
        if ((i2 & 2) != 0) {
            mediaCreativeType = mediaCreative.creativeType;
        }
        return mediaCreative.copy(str, mediaCreativeType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssetId() {
        return this.assetId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MediaCreativeType getCreativeType() {
        return this.creativeType;
    }

    @NotNull
    public final MediaCreative copy(@NotNull String assetId, @NotNull MediaCreativeType creativeType) {
        assetId.getClass();
        creativeType.getClass();
        return new MediaCreative(assetId, creativeType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaCreative)) {
            return false;
        }
        MediaCreative mediaCreative = (MediaCreative) other;
        return Intrinsics.e(this.assetId, mediaCreative.assetId) && this.creativeType == mediaCreative.creativeType;
    }

    @NotNull
    public final String getAssetId() {
        return this.assetId;
    }

    @NotNull
    public final MediaCreativeType getCreativeType() {
        return this.creativeType;
    }

    public int hashCode() {
        return this.creativeType.hashCode() + (this.assetId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "MediaCreative(assetId=" + this.assetId + ", creativeType=" + this.creativeType + ")";
    }
}
