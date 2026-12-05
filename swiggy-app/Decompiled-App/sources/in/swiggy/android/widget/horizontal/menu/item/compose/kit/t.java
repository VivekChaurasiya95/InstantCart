package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import com.swiggy.assure.v1.x0;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f73226a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f73228d;

    public t(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f73226a = z;
        this.b = z2;
        this.f73227c = z3;
        this.f73228d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f73226a == tVar.f73226a && this.b == tVar.b && this.f73227c == tVar.f73227c && this.f73228d == tVar.f73228d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f73228d) + defpackage.w.c(defpackage.w.c(Boolean.hashCode(this.f73226a) * 31, 31, this.b), 31, this.f73227c);
    }

    public final String toString() {
        return com.appsflyer.internal.k.k(x0.q("HorizontalMenuItemRenderedVisibility(isMenuTagsVisible=", ", isOfferDataVisible=", ", isImageBadgeVisible=", this.f73226a, this.b), this.f73227c, ", isMetaInfoVisible=", this.f73228d, ")");
    }
}
