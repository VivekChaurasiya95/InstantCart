package in.swiggy.android.tejas.feature.listing.navigation.model;

import defpackage.w;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;

    @NotNull
    private final String itemCount;
    private final MarketPlace marketPlace;
    private boolean selected;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    public a(String str, String str2, String str3, String str4, boolean z, String str5, MarketPlace marketPlace) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.id = str;
        this.title = str2;
        this.subtitle = str3;
        this.imageId = str4;
        this.selected = z;
        this.itemCount = str5;
        this.marketPlace = marketPlace;
    }

    public static a a(a aVar) {
        String str = aVar.id;
        String str2 = aVar.title;
        String str3 = aVar.subtitle;
        String str4 = aVar.imageId;
        boolean z = aVar.selected;
        String str5 = aVar.itemCount;
        MarketPlace marketPlace = aVar.marketPlace;
        aVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new a(str, str2, str3, str4, z, str5, marketPlace);
    }

    public final String b() {
        return this.imageId;
    }

    public final String c() {
        return this.itemCount;
    }

    public final MarketPlace d() {
        return this.marketPlace;
    }

    public final boolean e() {
        return this.selected;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.subtitle, aVar.subtitle) && Intrinsics.e(this.imageId, aVar.imageId) && this.selected == aVar.selected && Intrinsics.e(this.itemCount, aVar.itemCount) && Intrinsics.e(this.marketPlace, aVar.marketPlace);
    }

    public final String f() {
        return this.subtitle;
    }

    public final String g() {
        return this.title;
    }

    public final void h(boolean z) {
        this.selected = z;
    }

    public final int hashCode() {
        int iB = w.b(w.c(w.b(w.b(w.b(this.id.hashCode() * 31, 31, this.title), 31, this.subtitle), 31, this.imageId), 31, this.selected), 31, this.itemCount);
        MarketPlace marketPlace = this.marketPlace;
        return iB + (marketPlace == null ? 0 : marketPlace.hashCode());
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.imageId;
        boolean z = this.selected;
        String str5 = this.itemCount;
        MarketPlace marketPlace = this.marketPlace;
        StringBuilder sbW = w.w("Category(id=", str, ", title=", str2, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", imageId=", str4, ", selected=");
        androidx.compose.ui.unit.a.B(sbW, z, ", itemCount=", str5, ", marketPlace=");
        sbW.append(marketPlace);
        sbW.append(")");
        return sbW.toString();
    }
}
