package in.swiggy.koordinates.core.geocoding;

import in.swiggy.koordinates.core.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f85062a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f85063c;

    public a(e eVar, String str, c cVar) {
        this.f85062a = eVar;
        this.b = str;
        this.f85063c = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f85062a.equals(aVar.f85062a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f85063c, aVar.f85063c);
    }

    public final int hashCode() {
        int iHashCode = this.f85062a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        c cVar = this.f85063c;
        return iHashCode2 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "GeocodeGeometry(location=" + this.f85062a + ", locationType=" + this.b + ", viewport=" + this.f85063c + ')';
    }
}
