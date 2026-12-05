package in.swiggy.android.dodineoutwidgets.models.bookingslots;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f46649a;
    public final b b;

    public g(b bVar, b bVar2) {
        this.f46649a = bVar;
        this.b = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f46649a, gVar.f46649a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        b bVar = this.f46649a;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        b bVar2 = this.b;
        return iHashCode + (bVar2 != null ? bVar2.hashCode() : 0);
    }

    public final String toString() {
        return "Empty(title=" + this.f46649a + ", subtitle=" + this.b + ")";
    }
}
