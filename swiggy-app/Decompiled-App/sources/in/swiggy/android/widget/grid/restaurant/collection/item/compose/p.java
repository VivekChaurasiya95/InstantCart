package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72910a;
    public final RatingAssetBracket b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RatingAssetBracket f72911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConfigurableRatingType f72912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f72913e;

    public p(String str, RatingAssetBracket ratingAssetBracket, RatingAssetBracket ratingAssetBracket2, int i2) {
        ratingAssetBracket2 = (i2 & 4) != 0 ? RatingAssetBracket.EXPERIMENT_OFF : ratingAssetBracket2;
        ConfigurableRatingType configurableRatingType = ConfigurableRatingType.FILLED;
        float f2 = (i2 & 16) != 0 ? 16.0f : 14.0f;
        str.getClass();
        ratingAssetBracket.getClass();
        ratingAssetBracket2.getClass();
        configurableRatingType.getClass();
        this.f72910a = str;
        this.b = ratingAssetBracket;
        this.f72911c = ratingAssetBracket2;
        this.f72912d = configurableRatingType;
        this.f72913e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f72910a, pVar.f72910a) && this.b == pVar.b && this.f72911c == pVar.f72911c && this.f72912d == pVar.f72912d && androidx.compose.ui.unit.g.c(this.f72913e, pVar.f72913e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f72913e) + ((this.f72912d.hashCode() + ((this.f72911c.hashCode() + ((this.b.hashCode() + (this.f72910a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String strD = androidx.compose.ui.unit.g.d(this.f72913e);
        StringBuilder sb = new StringBuilder("RestaurantRatingComposeModel(rating=");
        sb.append(this.f72910a);
        sb.append(", ratingAssetBracket=");
        sb.append(this.b);
        sb.append(", ratingAssetBracketXP=");
        sb.append(this.f72911c);
        sb.append(", configurableRatingType=");
        sb.append(this.f72912d);
        sb.append(", assetSize=");
        return androidx.camera.camera2.internal.l.v(sb, strD, ")");
    }
}
