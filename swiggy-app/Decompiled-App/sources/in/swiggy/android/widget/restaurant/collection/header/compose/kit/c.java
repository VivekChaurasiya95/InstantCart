package in.swiggy.android.widget.restaurant.collection.header.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77174a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f77175c;

    public c(String str, b bVar, g gVar) {
        this.f77174a = str;
        this.b = bVar;
        this.f77175c = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f77174a, cVar.f77174a) && Intrinsics.e(this.b, cVar.b) && this.f77175c.equals(cVar.f77175c);
    }

    public final int hashCode() {
        String str = this.f77174a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        b bVar = this.b;
        return this.f77175c.hashCode() + ((iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "V1(subtitle=" + this.f77174a + ", image=" + this.b + ", style=" + this.f77175c + ")";
    }
}
