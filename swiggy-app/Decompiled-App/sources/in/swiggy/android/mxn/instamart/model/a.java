package in.swiggy.android.mxn.instamart.model;

import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f59885a;
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f59886c;

    public a(boolean z, boolean z2) {
        this.f59885a = z;
        this.f59886c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f59885a == aVar.f59885a && this.b == aVar.b && this.f59886c == aVar.f59886c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f59886c) + w.c(w.c(Boolean.hashCode(this.f59885a) * 31, 31, false), 31, this.b);
    }

    public final String toString() {
        return w.q(x0.q("PathwayOnboarding(isPathwayOnboarding=", ", isAnimationInProgress=false, isAnimationDone=", ", playVibration=", this.f59885a, this.b), this.f59886c, ")");
    }
}
