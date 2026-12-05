package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RatingAssetBracket f77743a;
    public final RatingAssetBracket b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConfigurableRatingType f77744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f77745d;

    public l(RatingAssetBracket ratingAssetBracket, RatingAssetBracket ratingAssetBracket2, ConfigurableRatingType configurableRatingType, float f2) {
        ratingAssetBracket.getClass();
        ratingAssetBracket2.getClass();
        configurableRatingType.getClass();
        this.f77743a = ratingAssetBracket;
        this.b = ratingAssetBracket2;
        this.f77744c = configurableRatingType;
        this.f77745d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f77743a == lVar.f77743a && this.b == lVar.b && this.f77744c == lVar.f77744c && Float.compare(this.f77745d, lVar.f77745d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f77745d) + ((this.f77744c.hashCode() + ((this.b.hashCode() + (this.f77743a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RigBaseRestaurantRatingUiModel(ratingAssetBracket=" + this.f77743a + ", ratingAssetBracketXp=" + this.b + ", configurableRatingType=" + this.f77744c + ", assetSizeDp=" + this.f77745d + ")";
    }
}
