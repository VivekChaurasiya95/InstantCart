package in.swiggy.address.v5.ui.map.data;

import androidx.appcompat.widget.a1;
import in.swiggy.koordinates.core.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29155a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f29156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.atlas.map.a f29157d;

    public a(boolean z, e eVar, double d2, in.swiggy.android.atlas.map.a aVar) {
        this.f29155a = z;
        this.b = eVar;
        this.f29156c = d2;
        this.f29157d = aVar;
    }

    public static a a(a aVar, in.swiggy.android.atlas.map.a aVar2) {
        return new a(aVar.f29155a, aVar.b, aVar.f29156c, aVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f29155a == aVar.f29155a && this.b.equals(aVar.b) && Double.compare(this.f29156c, aVar.f29156c) == 0 && Intrinsics.e(this.f29157d, aVar.f29157d);
    }

    public final int hashCode() {
        int iB = a1.b(this.f29156c, (this.b.hashCode() + (Boolean.hashCode(this.f29155a) * 31)) * 31, 31);
        in.swiggy.android.atlas.map.a aVar = this.f29157d;
        return iB + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        return "GpsLocationStateV2(gpsAvailable=" + this.f29155a + ", gpsLocation=" + this.b + ", accuracy=" + this.f29156c + ", mapDottedLine=" + this.f29157d + ")";
    }
}
