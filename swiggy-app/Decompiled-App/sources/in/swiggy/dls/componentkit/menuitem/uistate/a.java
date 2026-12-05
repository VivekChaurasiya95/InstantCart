package in.swiggy.dls.componentkit.menuitem.uistate;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f81161a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f81162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81163d;

    public a(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f81161a = z;
        this.b = z2;
        this.f81162c = z3;
        this.f81163d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81161a == aVar.f81161a && this.b == aVar.b && this.f81162c == aVar.f81162c && this.f81163d == aVar.f81163d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f81163d) + w.c(w.c(Boolean.hashCode(this.f81161a) * 31, 31, this.b), 31, this.f81162c);
    }

    public final String toString() {
        return k.k(x0.q("HorizontalMenuItemUIState(isMenuTagsVisible=", ", isOfferDataVisible=", ", isImageBadgeVisible=", this.f81161a, this.b), this.f81162c, ", isMetaInfoVisible=", this.f81163d, ")");
    }
}
