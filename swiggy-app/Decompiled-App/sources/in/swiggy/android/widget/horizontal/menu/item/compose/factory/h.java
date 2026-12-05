package in.swiggy.android.widget.horizontal.menu.item.compose.factory;

import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f73152a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f73154d;

    public h(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f73152a = z;
        this.b = z2;
        this.f73153c = z3;
        this.f73154d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f73152a == hVar.f73152a && this.b == hVar.b && this.f73153c == hVar.f73153c && this.f73154d == hVar.f73154d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f73154d) + w.c(w.c(Boolean.hashCode(this.f73152a) * 31, 31, this.b), 31, this.f73153c);
    }

    public final String toString() {
        return com.appsflyer.internal.k.k(x0.q("HorizontalMenuItemOfferVisibilityExpectation(hasMenuTagsData=", ", hasOfferData=", ", hasImageBadgeData=", this.f73152a, this.b), this.f73153c, ", hasMetaInfoData=", this.f73154d, ")");
    }
}
