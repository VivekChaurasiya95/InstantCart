package in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f73349a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f73351d;

    public r(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f73349a = z;
        this.b = z2;
        this.f73350c = z3;
        this.f73351d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f73349a == rVar.f73349a && this.b == rVar.b && this.f73350c == rVar.f73350c && this.f73351d == rVar.f73351d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f73351d) + w.c(w.c(Boolean.hashCode(this.f73349a) * 31, 31, this.b), 31, this.f73350c);
    }

    public final String toString() {
        return com.appsflyer.internal.k.k(x0.q("HorizontalMenuItemV2RenderedVisibility(isMenuTagsVisible=", ", isOfferDataVisible=", ", isImageBadgeVisible=", this.f73349a, this.b), this.f73350c, ", isMetaInfoVisible=", this.f73351d, ")");
    }
}
