package in.swiggy.android.ondevicellm.food;

import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f61137a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f61138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f61139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f61140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f61141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f61142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f61143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TasteProfileSource f61144i;

    public g(long j2, int i2, List list, List list2, Float f2, String str, String str2, String str3, TasteProfileSource tasteProfileSource) {
        list.getClass();
        list2.getClass();
        tasteProfileSource.getClass();
        this.f61137a = j2;
        this.b = i2;
        this.f61138c = list;
        this.f61139d = list2;
        this.f61140e = f2;
        this.f61141f = str;
        this.f61142g = str2;
        this.f61143h = str3;
        this.f61144i = tasteProfileSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f61137a == gVar.f61137a && this.b == gVar.b && Intrinsics.e(this.f61138c, gVar.f61138c) && Intrinsics.e(this.f61139d, gVar.f61139d) && Intrinsics.e(this.f61140e, gVar.f61140e) && Intrinsics.e(this.f61141f, gVar.f61141f) && Intrinsics.e(this.f61142g, gVar.f61142g) && Intrinsics.e(this.f61143h, gVar.f61143h) && this.f61144i == gVar.f61144i;
    }

    public final int hashCode() {
        int iD = l.d(l.d(l.b(this.b, Long.hashCode(this.f61137a) * 31, 31), 31, this.f61138c), 31, this.f61139d);
        Float f2 = this.f61140e;
        int iHashCode = (iD + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str = this.f61141f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f61142g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f61143h;
        return this.f61144i.hashCode() + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TasteProfile(generatedAtEpochMs=");
        sb.append(this.f61137a);
        sb.append(", orderCount=");
        sb.append(this.b);
        sb.append(", topDishes=");
        sb.append(this.f61138c);
        sb.append(", topCuisines=");
        sb.append(this.f61139d);
        sb.append(", vegRatio=");
        sb.append(this.f61140e);
        sb.append(", avgPriceBand=");
        sb.append(this.f61141f);
        androidx.compose.ui.unit.a.z(sb, ", spiceAffinity=", this.f61142g, ", summary=", this.f61143h);
        sb.append(", source=");
        sb.append(this.f61144i);
        sb.append(")");
        return sb.toString();
    }
}
