package in.swiggy.address.searchLocation.sources.data;

import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28560a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28561c;

    public c(boolean z, boolean z2, boolean z3) {
        this.f28560a = z;
        this.b = z2;
        this.f28561c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f28560a == cVar.f28560a && this.b == cVar.b && this.f28561c == cVar.f28561c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28561c) + w.c(Boolean.hashCode(this.f28560a) * 31, 31, this.b);
    }

    public final String toString() {
        return w.q(x0.q("HeaderButtonItem(isUseCurrentLocationVisible=", ", isAddAddressVisible=", ", isRequestAddressVisible=", this.f28560a, this.b), this.f28561c, ")");
    }
}
