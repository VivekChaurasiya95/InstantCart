package in.swiggy.koordinates.core.geocoding;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85064a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f85065c;

    public b(String str, String str2, ArrayList arrayList) {
        this.f85064a = str;
        this.b = str2;
        this.f85065c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f85064a, bVar.f85064a) && Intrinsics.e(this.b, bVar.b) && this.f85065c.equals(bVar.f85065c);
    }

    public final int hashCode() {
        String str = this.f85064a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.f85065c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Polygon(longName=" + this.f85064a + ", shortName=" + this.b + ", bounds=" + this.f85065c + ')';
    }
}
