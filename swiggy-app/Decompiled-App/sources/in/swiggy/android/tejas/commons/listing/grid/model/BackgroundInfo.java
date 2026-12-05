package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/BackgroundInfo;", "", "fetchAssetFromChild", "", "enableBlur", "opacity", "", "mediaConfig", "Lin/swiggy/android/tejas/commons/listing/grid/model/MediaConfig;", "<init>", "(ZZFLin/swiggy/android/tejas/commons/listing/grid/model/MediaConfig;)V", "getFetchAssetFromChild", "()Z", "getEnableBlur", "getOpacity", "()F", "getMediaConfig", "()Lin/swiggy/android/tejas/commons/listing/grid/model/MediaConfig;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BackgroundInfo {
    private final boolean enableBlur;
    private final boolean fetchAssetFromChild;
    private final MediaConfig mediaConfig;
    private final float opacity;

    public /* synthetic */ BackgroundInfo(boolean z, boolean z2, float f2, MediaConfig mediaConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? 1.0f : f2, (i2 & 8) != 0 ? null : mediaConfig);
    }

    public static /* synthetic */ BackgroundInfo copy$default(BackgroundInfo backgroundInfo, boolean z, boolean z2, float f2, MediaConfig mediaConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = backgroundInfo.fetchAssetFromChild;
        }
        if ((i2 & 2) != 0) {
            z2 = backgroundInfo.enableBlur;
        }
        if ((i2 & 4) != 0) {
            f2 = backgroundInfo.opacity;
        }
        if ((i2 & 8) != 0) {
            mediaConfig = backgroundInfo.mediaConfig;
        }
        return backgroundInfo.copy(z, z2, f2, mediaConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFetchAssetFromChild() {
        return this.fetchAssetFromChild;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnableBlur() {
        return this.enableBlur;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getOpacity() {
        return this.opacity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MediaConfig getMediaConfig() {
        return this.mediaConfig;
    }

    @NotNull
    public final BackgroundInfo copy(boolean fetchAssetFromChild, boolean enableBlur, float opacity, MediaConfig mediaConfig) {
        return new BackgroundInfo(fetchAssetFromChild, enableBlur, opacity, mediaConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackgroundInfo)) {
            return false;
        }
        BackgroundInfo backgroundInfo = (BackgroundInfo) other;
        return this.fetchAssetFromChild == backgroundInfo.fetchAssetFromChild && this.enableBlur == backgroundInfo.enableBlur && Float.compare(this.opacity, backgroundInfo.opacity) == 0 && Intrinsics.e(this.mediaConfig, backgroundInfo.mediaConfig);
    }

    public final boolean getEnableBlur() {
        return this.enableBlur;
    }

    public final boolean getFetchAssetFromChild() {
        return this.fetchAssetFromChild;
    }

    public final MediaConfig getMediaConfig() {
        return this.mediaConfig;
    }

    public final float getOpacity() {
        return this.opacity;
    }

    public int hashCode() {
        int iC = a1.c(this.opacity, w.c(Boolean.hashCode(this.fetchAssetFromChild) * 31, 31, this.enableBlur), 31);
        MediaConfig mediaConfig = this.mediaConfig;
        return iC + (mediaConfig == null ? 0 : mediaConfig.hashCode());
    }

    @NotNull
    public String toString() {
        boolean z = this.fetchAssetFromChild;
        boolean z2 = this.enableBlur;
        float f2 = this.opacity;
        MediaConfig mediaConfig = this.mediaConfig;
        StringBuilder sbQ = x0.q("BackgroundInfo(fetchAssetFromChild=", ", enableBlur=", ", opacity=", z, z2);
        sbQ.append(f2);
        sbQ.append(", mediaConfig=");
        sbQ.append(mediaConfig);
        sbQ.append(")");
        return sbQ.toString();
    }

    public BackgroundInfo(boolean z, boolean z2, float f2, MediaConfig mediaConfig) {
        this.fetchAssetFromChild = z;
        this.enableBlur = z2;
        this.opacity = f2;
        this.mediaConfig = mediaConfig;
    }

    public BackgroundInfo() {
        this(false, false, b.DEFAULT_ASPECT_RATIO, null, 15, null);
    }
}
