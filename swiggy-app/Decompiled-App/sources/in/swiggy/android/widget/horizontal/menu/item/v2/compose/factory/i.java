package in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory;

import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f73284a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f73286d;

    public i(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f73284a = z;
        this.b = z2;
        this.f73285c = z3;
        this.f73286d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f73284a == iVar.f73284a && this.b == iVar.b && this.f73285c == iVar.f73285c && this.f73286d == iVar.f73286d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f73286d) + w.c(w.c(Boolean.hashCode(this.f73284a) * 31, 31, this.b), 31, this.f73285c);
    }

    public final String toString() {
        return com.appsflyer.internal.k.k(x0.q("HorizontalMenuItemV2OfferVisibilityExpectation(hasMenuTagsData=", ", hasOfferData=", ", hasImageBadgeData=", this.f73284a, this.b), this.f73285c, ", hasMetaInfoData=", this.f73286d, ")");
    }
}
