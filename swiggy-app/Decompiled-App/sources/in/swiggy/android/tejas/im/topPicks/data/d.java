package in.swiggy.android.tejas.im.topPicks.data;

import in.swiggy.android.instamart_base.product.InstamartProduct;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final a bgMediaConfig;

    @NotNull
    private final String imageId;

    @NotNull
    private final InstamartProduct product;
    private final b tag;
    private final c themeConfig;

    public d(String str, InstamartProduct instamartProduct, b bVar, a aVar, c cVar) {
        str.getClass();
        instamartProduct.getClass();
        this.imageId = str;
        this.product = instamartProduct;
        this.tag = bVar;
        this.bgMediaConfig = aVar;
        this.themeConfig = cVar;
    }

    public final a a() {
        return this.bgMediaConfig;
    }

    public final String b() {
        return this.imageId;
    }

    public final InstamartProduct c() {
        return this.product;
    }

    public final b d() {
        return this.tag;
    }

    public final c e() {
        return this.themeConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.imageId, dVar.imageId) && Intrinsics.e(this.product, dVar.product) && Intrinsics.e(this.tag, dVar.tag) && Intrinsics.e(this.bgMediaConfig, dVar.bgMediaConfig) && Intrinsics.e(this.themeConfig, dVar.themeConfig);
    }

    public final int hashCode() {
        int iHashCode = (this.product.hashCode() + (this.imageId.hashCode() * 31)) * 31;
        b bVar = this.tag;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        a aVar = this.bgMediaConfig;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        c cVar = this.themeConfig;
        return iHashCode3 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "TopPicksWidget(imageId=" + this.imageId + ", product=" + this.product + ", tag=" + this.tag + ", bgMediaConfig=" + this.bgMediaConfig + ", themeConfig=" + this.themeConfig + ")";
    }
}
