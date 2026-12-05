package in.swiggy.address.formV2.data;

import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27846a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27847c;

    public g(boolean z, boolean z2, boolean z3) {
        this.f27846a = z;
        this.b = z2;
        this.f27847c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f27846a == gVar.f27846a && this.b == gVar.b && this.f27847c == gVar.f27847c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27847c) + w.c(Boolean.hashCode(this.f27846a) * 31, 31, this.b);
    }

    public final String toString() {
        return w.q(x0.q("NavigateToSettings(forContact=", ", forAudio=", ", forCamera=", this.f27846a, this.b), this.f27847c, ")");
    }
}
