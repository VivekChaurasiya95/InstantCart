package in.swiggy.koordinates.compass.reverseGeocode.api.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f85015a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f85016c;

    public /* synthetic */ c(int i2, s sVar, String str, g gVar) {
        if ((i2 & 1) == 0) {
            this.f85015a = null;
        } else {
            this.f85015a = sVar;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.f85016c = null;
        } else {
            this.f85016c = gVar;
        }
    }

    public final s a() {
        return this.f85015a;
    }

    public final String b() {
        return this.b;
    }

    public final g c() {
        return this.f85016c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f85015a, cVar.f85015a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f85016c, cVar.f85016c);
    }

    public final int hashCode() {
        s sVar = this.f85015a;
        int iHashCode = (sVar == null ? 0 : sVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        g gVar = this.f85016c;
        return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
    }

    public final String toString() {
        return "Geometry(location=" + this.f85015a + ", locationType=" + this.b + ", viewport=" + this.f85016c + ')';
    }
}
