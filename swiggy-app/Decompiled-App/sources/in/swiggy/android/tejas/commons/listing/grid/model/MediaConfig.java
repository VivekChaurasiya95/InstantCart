package in.swiggy.android.tejas.commons.listing.grid.model;

import com.swiggy.gandalf.widgets.v2.MediaType;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/MediaConfig;", "", "creativeId", "", "thumbnailId", "mediaType", "Lcom/swiggy/gandalf/widgets/v2/MediaType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/MediaType;)V", "getCreativeId", "()Ljava/lang/String;", "getThumbnailId", "getMediaType", "()Lcom/swiggy/gandalf/widgets/v2/MediaType;", "isLottie", "", "()Z", "isImage", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MediaConfig {
    private final String creativeId;

    @NotNull
    private final MediaType mediaType;
    private final String thumbnailId;

    public MediaConfig(String str, String str2, @NotNull MediaType mediaType) {
        mediaType.getClass();
        this.creativeId = str;
        this.thumbnailId = str2;
        this.mediaType = mediaType;
    }

    public static /* synthetic */ MediaConfig copy$default(MediaConfig mediaConfig, String str, String str2, MediaType mediaType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mediaConfig.creativeId;
        }
        if ((i2 & 2) != 0) {
            str2 = mediaConfig.thumbnailId;
        }
        if ((i2 & 4) != 0) {
            mediaType = mediaConfig.mediaType;
        }
        return mediaConfig.copy(str, str2, mediaType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCreativeId() {
        return this.creativeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getThumbnailId() {
        return this.thumbnailId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final MediaConfig copy(String creativeId, String thumbnailId, @NotNull MediaType mediaType) {
        mediaType.getClass();
        return new MediaConfig(creativeId, thumbnailId, mediaType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaConfig)) {
            return false;
        }
        MediaConfig mediaConfig = (MediaConfig) other;
        return Intrinsics.e(this.creativeId, mediaConfig.creativeId) && Intrinsics.e(this.thumbnailId, mediaConfig.thumbnailId) && Intrinsics.e(this.mediaType, mediaConfig.mediaType);
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    @NotNull
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    public final String getThumbnailId() {
        return this.thumbnailId;
    }

    public int hashCode() {
        String str = this.creativeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.thumbnailId;
        return this.mediaType.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final boolean isImage() {
        return Intrinsics.e(this.mediaType, MediaType.MEDIA_TYPE_IMAGE.INSTANCE);
    }

    public final boolean isLottie() {
        return Intrinsics.e(this.mediaType, MediaType.MEDIA_TYPE_LOTTIE.INSTANCE);
    }

    @NotNull
    public String toString() {
        String str = this.creativeId;
        String str2 = this.thumbnailId;
        MediaType mediaType = this.mediaType;
        StringBuilder sbW = w.w("MediaConfig(creativeId=", str, ", thumbnailId=", str2, ", mediaType=");
        sbW.append(mediaType);
        sbW.append(")");
        return sbW.toString();
    }
}
