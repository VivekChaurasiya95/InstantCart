package in.swiggy.dls.componentkit.menuitem.uistate;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f81164a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f81165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81166d;

    public b(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f81164a = z;
        this.b = z2;
        this.f81165c = z3;
        this.f81166d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f81164a == bVar.f81164a && this.b == bVar.b && this.f81165c == bVar.f81165c && this.f81166d == bVar.f81166d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f81166d) + w.c(w.c(Boolean.hashCode(this.f81164a) * 31, 31, this.b), 31, this.f81165c);
    }

    public final String toString() {
        return k.k(x0.q("RecommendedMenuItemUIState(isOfferVisible=", ", isImageBadgeVisible=", ", isPromotedVisible=", this.f81164a, this.b), this.f81165c, ", isMetaInfoVisible=", this.f81166d, ")");
    }
}
