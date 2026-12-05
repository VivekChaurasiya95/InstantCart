package in.swiggy.dls.componentkit.rating;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RatingAssetBracket f81564a;
    public final RatingAssetBracket b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConfigurableRatingType f81565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f81567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f81568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f81569g;

    public b(RatingAssetBracket ratingAssetBracket, RatingAssetBracket ratingAssetBracket2, ConfigurableRatingType configurableRatingType, String str, int i2, String str2, e eVar) {
        ratingAssetBracket.getClass();
        ratingAssetBracket2.getClass();
        configurableRatingType.getClass();
        this.f81564a = ratingAssetBracket;
        this.b = ratingAssetBracket2;
        this.f81565c = configurableRatingType;
        this.f81566d = str;
        this.f81567e = i2;
        this.f81568f = str2;
        this.f81569g = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f81564a == bVar.f81564a && this.b == bVar.b && this.f81565c == bVar.f81565c && Intrinsics.e(this.f81566d, bVar.f81566d) && this.f81567e == bVar.f81567e && Intrinsics.e(this.f81568f, bVar.f81568f) && Intrinsics.e(this.f81569g, bVar.f81569g);
    }

    public final int hashCode() {
        int iHashCode = (this.f81565c.hashCode() + ((this.b.hashCode() + (this.f81564a.hashCode() * 31)) * 31)) * 31;
        String str = this.f81566d;
        int iB = l.b(this.f81567e, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.f81568f;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        e eVar = this.f81569g;
        return iHashCode2 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestaurantRatingDataModel(ratingAssetBracket=");
        sb.append(this.f81564a);
        sb.append(", ratingAssetBracketXP=");
        sb.append(this.b);
        sb.append(", configurableRatingType=");
        sb.append(this.f81565c);
        sb.append(", subtext1=");
        sb.append(this.f81566d);
        sb.append(", assetSize=");
        androidx.compose.ui.unit.a.x(sb, this.f81567e, ", ratingDescription=", this.f81568f, ", icon=");
        sb.append(this.f81569g);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ b(RatingAssetBracket ratingAssetBracket, RatingAssetBracket ratingAssetBracket2, ConfigurableRatingType configurableRatingType, String str, int i2) {
        this(ratingAssetBracket, ratingAssetBracket2, configurableRatingType, str, i2, null, null);
    }
}
