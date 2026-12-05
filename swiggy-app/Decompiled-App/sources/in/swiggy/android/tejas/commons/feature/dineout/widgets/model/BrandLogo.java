package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BrandLogo;", "", "imageId", "", "tint", ComposeSessionReplayConstants.CSS.WIDTH, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;)V", "getImageId", "()Ljava/lang/String;", "getTint", "getWidth", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BrandLogo {
    private final Dimension height;

    @NotNull
    private final String imageId;

    @NotNull
    private final String tint;
    private final Dimension width;

    public /* synthetic */ BrandLogo(String str, String str2, Dimension dimension, Dimension dimension2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : dimension, (i2 & 8) != 0 ? null : dimension2);
    }

    public static /* synthetic */ BrandLogo copy$default(BrandLogo brandLogo, String str, String str2, Dimension dimension, Dimension dimension2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = brandLogo.imageId;
        }
        if ((i2 & 2) != 0) {
            str2 = brandLogo.tint;
        }
        if ((i2 & 4) != 0) {
            dimension = brandLogo.width;
        }
        if ((i2 & 8) != 0) {
            dimension2 = brandLogo.height;
        }
        return brandLogo.copy(str, str2, dimension, dimension2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTint() {
        return this.tint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Dimension getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Dimension getHeight() {
        return this.height;
    }

    @NotNull
    public final BrandLogo copy(@NotNull String imageId, @NotNull String tint, Dimension width, Dimension height) {
        imageId.getClass();
        tint.getClass();
        return new BrandLogo(imageId, tint, width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrandLogo)) {
            return false;
        }
        BrandLogo brandLogo = (BrandLogo) other;
        return Intrinsics.e(this.imageId, brandLogo.imageId) && Intrinsics.e(this.tint, brandLogo.tint) && Intrinsics.e(this.width, brandLogo.width) && Intrinsics.e(this.height, brandLogo.height);
    }

    public final Dimension getHeight() {
        return this.height;
    }

    @NotNull
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    public final String getTint() {
        return this.tint;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iB = w.b(this.imageId.hashCode() * 31, 31, this.tint);
        Dimension dimension = this.width;
        int iHashCode = (iB + (dimension == null ? 0 : dimension.hashCode())) * 31;
        Dimension dimension2 = this.height;
        return iHashCode + (dimension2 != null ? dimension2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.imageId;
        String str2 = this.tint;
        Dimension dimension = this.width;
        Dimension dimension2 = this.height;
        StringBuilder sbW = w.w("BrandLogo(imageId=", str, ", tint=", str2, ", width=");
        sbW.append(dimension);
        sbW.append(", height=");
        sbW.append(dimension2);
        sbW.append(")");
        return sbW.toString();
    }

    public BrandLogo(@NotNull String str, @NotNull String str2, Dimension dimension, Dimension dimension2) {
        str.getClass();
        str2.getClass();
        this.imageId = str;
        this.tint = str2;
        this.width = dimension;
        this.height = dimension2;
    }

    public BrandLogo() {
        this(null, null, null, null, 15, null);
    }
}
