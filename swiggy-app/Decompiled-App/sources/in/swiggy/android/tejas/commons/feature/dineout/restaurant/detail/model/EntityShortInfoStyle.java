package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/EntityShortInfoStyle;", "", "containerColor", "", "containerCornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "dimensionItemStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;)V", "getContainerColor", "()Ljava/lang/String;", "getContainerCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getDimensionItemStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class EntityShortInfoStyle {
    private final String containerColor;
    private final CornerRadius containerCornerRadius;
    private final FavouriteItemStyle dimensionItemStyle;

    public /* synthetic */ EntityShortInfoStyle(String str, CornerRadius cornerRadius, FavouriteItemStyle favouriteItemStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : cornerRadius, (i2 & 4) != 0 ? null : favouriteItemStyle);
    }

    public static /* synthetic */ EntityShortInfoStyle copy$default(EntityShortInfoStyle entityShortInfoStyle, String str, CornerRadius cornerRadius, FavouriteItemStyle favouriteItemStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = entityShortInfoStyle.containerColor;
        }
        if ((i2 & 2) != 0) {
            cornerRadius = entityShortInfoStyle.containerCornerRadius;
        }
        if ((i2 & 4) != 0) {
            favouriteItemStyle = entityShortInfoStyle.dimensionItemStyle;
        }
        return entityShortInfoStyle.copy(str, cornerRadius, favouriteItemStyle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContainerColor() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CornerRadius getContainerCornerRadius() {
        return this.containerCornerRadius;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FavouriteItemStyle getDimensionItemStyle() {
        return this.dimensionItemStyle;
    }

    @NotNull
    public final EntityShortInfoStyle copy(String containerColor, CornerRadius containerCornerRadius, FavouriteItemStyle dimensionItemStyle) {
        return new EntityShortInfoStyle(containerColor, containerCornerRadius, dimensionItemStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityShortInfoStyle)) {
            return false;
        }
        EntityShortInfoStyle entityShortInfoStyle = (EntityShortInfoStyle) other;
        return Intrinsics.e(this.containerColor, entityShortInfoStyle.containerColor) && Intrinsics.e(this.containerCornerRadius, entityShortInfoStyle.containerCornerRadius) && Intrinsics.e(this.dimensionItemStyle, entityShortInfoStyle.dimensionItemStyle);
    }

    public final String getContainerColor() {
        return this.containerColor;
    }

    public final CornerRadius getContainerCornerRadius() {
        return this.containerCornerRadius;
    }

    public final FavouriteItemStyle getDimensionItemStyle() {
        return this.dimensionItemStyle;
    }

    public int hashCode() {
        String str = this.containerColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CornerRadius cornerRadius = this.containerCornerRadius;
        int iHashCode2 = (iHashCode + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        FavouriteItemStyle favouriteItemStyle = this.dimensionItemStyle;
        return iHashCode2 + (favouriteItemStyle != null ? favouriteItemStyle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EntityShortInfoStyle(containerColor=" + this.containerColor + ", containerCornerRadius=" + this.containerCornerRadius + ", dimensionItemStyle=" + this.dimensionItemStyle + ")";
    }

    public EntityShortInfoStyle(String str, CornerRadius cornerRadius, FavouriteItemStyle favouriteItemStyle) {
        this.containerColor = str;
        this.containerCornerRadius = cornerRadius;
        this.dimensionItemStyle = favouriteItemStyle;
    }

    public EntityShortInfoStyle() {
        this(null, null, null, 7, null);
    }
}
