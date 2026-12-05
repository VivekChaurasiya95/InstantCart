package in.swiggy.android.feature.header;

import in.swiggy.android.tejas.feature.header.model.g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.d f48902a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.a f48903c;

    public a(in.swiggy.android.tejas.feature.header.model.d dVar, g gVar, in.swiggy.android.tejas.feature.header.model.a aVar) {
        this.f48902a = dVar;
        this.b = gVar;
        this.f48903c = aVar;
    }

    public final in.swiggy.android.tejas.feature.header.model.a a() {
        return this.f48903c;
    }

    public final in.swiggy.android.tejas.feature.header.model.d b() {
        return this.f48902a;
    }

    public final g c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f48902a, aVar.f48902a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f48903c, aVar.f48903c);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.header.model.d dVar = this.f48902a;
        int iHashCode = (dVar == null ? 0 : dVar.hashCode()) * 31;
        g gVar = this.b;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.header.model.a aVar = this.f48903c;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "BuHeaderData(pmm=" + this.f48902a + ", surge=" + this.b + ", account=" + this.f48903c + ")";
    }
}
