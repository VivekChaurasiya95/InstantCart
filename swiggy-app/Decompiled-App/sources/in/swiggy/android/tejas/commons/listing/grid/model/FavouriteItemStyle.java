package in.swiggy.android.tejas.commons.listing.grid.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "", ComposeSessionReplayConstants.CSS.WIDTH, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, "layoutAlignment", "Lin/swiggy/android/tejas/commons/listing/grid/model/LayoutAlignment;", "adaptive", "", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/LayoutAlignment;Z)V", "getWidth", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getHeight", "getLayoutAlignment", "()Lin/swiggy/android/tejas/commons/listing/grid/model/LayoutAlignment;", "getAdaptive", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FavouriteItemStyle {
    private final boolean adaptive;

    @NotNull
    private final Dimension height;

    @NotNull
    private final LayoutAlignment layoutAlignment;

    @NotNull
    private final Dimension width;

    public FavouriteItemStyle(@NotNull Dimension dimension, @NotNull Dimension dimension2, @NotNull LayoutAlignment layoutAlignment, boolean z) {
        dimension.getClass();
        dimension2.getClass();
        layoutAlignment.getClass();
        this.width = dimension;
        this.height = dimension2;
        this.layoutAlignment = layoutAlignment;
        this.adaptive = z;
    }

    public static /* synthetic */ FavouriteItemStyle copy$default(FavouriteItemStyle favouriteItemStyle, Dimension dimension, Dimension dimension2, LayoutAlignment layoutAlignment, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dimension = favouriteItemStyle.width;
        }
        if ((i2 & 2) != 0) {
            dimension2 = favouriteItemStyle.height;
        }
        if ((i2 & 4) != 0) {
            layoutAlignment = favouriteItemStyle.layoutAlignment;
        }
        if ((i2 & 8) != 0) {
            z = favouriteItemStyle.adaptive;
        }
        return favouriteItemStyle.copy(dimension, dimension2, layoutAlignment, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Dimension getWidth() {
        return this.width;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Dimension getHeight() {
        return this.height;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LayoutAlignment getLayoutAlignment() {
        return this.layoutAlignment;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAdaptive() {
        return this.adaptive;
    }

    @NotNull
    public final FavouriteItemStyle copy(@NotNull Dimension width, @NotNull Dimension height, @NotNull LayoutAlignment layoutAlignment, boolean adaptive) {
        width.getClass();
        height.getClass();
        layoutAlignment.getClass();
        return new FavouriteItemStyle(width, height, layoutAlignment, adaptive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FavouriteItemStyle)) {
            return false;
        }
        FavouriteItemStyle favouriteItemStyle = (FavouriteItemStyle) other;
        return Intrinsics.e(this.width, favouriteItemStyle.width) && Intrinsics.e(this.height, favouriteItemStyle.height) && this.layoutAlignment == favouriteItemStyle.layoutAlignment && this.adaptive == favouriteItemStyle.adaptive;
    }

    public final boolean getAdaptive() {
        return this.adaptive;
    }

    @NotNull
    public final Dimension getHeight() {
        return this.height;
    }

    @NotNull
    public final LayoutAlignment getLayoutAlignment() {
        return this.layoutAlignment;
    }

    @NotNull
    public final Dimension getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Boolean.hashCode(this.adaptive) + ((this.layoutAlignment.hashCode() + ((this.height.hashCode() + (this.width.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "FavouriteItemStyle(width=" + this.width + ", height=" + this.height + ", layoutAlignment=" + this.layoutAlignment + ", adaptive=" + this.adaptive + ")";
    }
}
