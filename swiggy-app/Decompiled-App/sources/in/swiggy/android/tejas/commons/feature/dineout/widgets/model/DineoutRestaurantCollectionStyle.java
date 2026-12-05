package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;", "", ComposeSessionReplayConstants.CSS.WIDTH, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, "backgroundColor", "", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;)V", "getWidth", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getHeight", "getBackgroundColor", "()Ljava/lang/String;", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutRestaurantCollectionStyle {

    @NotNull
    private final String backgroundColor;
    private final CornerRadius cornerRadius;
    private final Dimension height;
    private final Padding padding;
    private final Dimension width;

    public /* synthetic */ DineoutRestaurantCollectionStyle(Dimension dimension, Dimension dimension2, String str, CornerRadius cornerRadius, Padding padding, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : cornerRadius, (i2 & 16) != 0 ? null : padding);
    }

    public static /* synthetic */ DineoutRestaurantCollectionStyle copy$default(DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, Dimension dimension, Dimension dimension2, String str, CornerRadius cornerRadius, Padding padding, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dimension = dineoutRestaurantCollectionStyle.width;
        }
        if ((i2 & 2) != 0) {
            dimension2 = dineoutRestaurantCollectionStyle.height;
        }
        if ((i2 & 4) != 0) {
            str = dineoutRestaurantCollectionStyle.backgroundColor;
        }
        if ((i2 & 8) != 0) {
            cornerRadius = dineoutRestaurantCollectionStyle.cornerRadius;
        }
        if ((i2 & 16) != 0) {
            padding = dineoutRestaurantCollectionStyle.padding;
        }
        Padding padding2 = padding;
        String str2 = str;
        return dineoutRestaurantCollectionStyle.copy(dimension, dimension2, str2, cornerRadius, padding2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Dimension getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Dimension getHeight() {
        return this.height;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Padding getPadding() {
        return this.padding;
    }

    @NotNull
    public final DineoutRestaurantCollectionStyle copy(Dimension width, Dimension height, @NotNull String backgroundColor, CornerRadius cornerRadius, Padding padding) {
        backgroundColor.getClass();
        return new DineoutRestaurantCollectionStyle(width, height, backgroundColor, cornerRadius, padding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutRestaurantCollectionStyle)) {
            return false;
        }
        DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle = (DineoutRestaurantCollectionStyle) other;
        return Intrinsics.e(this.width, dineoutRestaurantCollectionStyle.width) && Intrinsics.e(this.height, dineoutRestaurantCollectionStyle.height) && Intrinsics.e(this.backgroundColor, dineoutRestaurantCollectionStyle.backgroundColor) && Intrinsics.e(this.cornerRadius, dineoutRestaurantCollectionStyle.cornerRadius) && Intrinsics.e(this.padding, dineoutRestaurantCollectionStyle.padding);
    }

    @NotNull
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    public final Dimension getHeight() {
        return this.height;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public int hashCode() {
        Dimension dimension = this.width;
        int iHashCode = (dimension == null ? 0 : dimension.hashCode()) * 31;
        Dimension dimension2 = this.height;
        int iB = w.b((iHashCode + (dimension2 == null ? 0 : dimension2.hashCode())) * 31, 31, this.backgroundColor);
        CornerRadius cornerRadius = this.cornerRadius;
        int iHashCode2 = (iB + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        Padding padding = this.padding;
        return iHashCode2 + (padding != null ? padding.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DineoutRestaurantCollectionStyle(width=" + this.width + ", height=" + this.height + ", backgroundColor=" + this.backgroundColor + ", cornerRadius=" + this.cornerRadius + ", padding=" + this.padding + ")";
    }

    public DineoutRestaurantCollectionStyle(Dimension dimension, Dimension dimension2, @NotNull String str, CornerRadius cornerRadius, Padding padding) {
        str.getClass();
        this.width = dimension;
        this.height = dimension2;
        this.backgroundColor = str;
        this.cornerRadius = cornerRadius;
        this.padding = padding;
    }

    public DineoutRestaurantCollectionStyle() {
        this(null, null, null, null, null, 31, null);
    }
}
