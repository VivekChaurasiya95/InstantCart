package in.swiggy.dls.componentkit.nuggets.imagechicletcard.uistate;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f81233a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f81234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81235d;

    public a(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f81233a = z;
        this.b = z2;
        this.f81234c = z3;
        this.f81235d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81233a == aVar.f81233a && this.b == aVar.b && this.f81234c == aVar.f81234c && this.f81235d == aVar.f81235d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f81235d) + w.c(w.c(Boolean.hashCode(this.f81233a) * 31, 31, this.b), 31, this.f81234c);
    }

    public final String toString() {
        return k.k(x0.q("ImageChicletUIState(isOfferVisible=", ", isOneBannerVisible=", ", isPromotedVisible=", this.f81233a, this.b), this.f81234c, ", isSpecialVisible=", this.f81235d, ")");
    }
}
