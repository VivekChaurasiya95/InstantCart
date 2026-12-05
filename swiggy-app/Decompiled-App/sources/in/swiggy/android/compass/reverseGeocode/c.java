package in.swiggy.android.compass.reverseGeocode;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f33081a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f33082c;

    public /* synthetic */ c(int i2, z zVar, String str, m mVar) {
        if (5 != (i2 & 5)) {
            a2.b(i2, 5, a.f33079a.getDescriptor());
            throw null;
        }
        this.f33081a = zVar;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        this.f33082c = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f33081a, cVar.f33081a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f33082c, cVar.f33082c);
    }

    public final int hashCode() {
        int iHashCode = this.f33081a.hashCode() * 31;
        String str = this.b;
        return this.f33082c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "Geometry(location=" + this.f33081a + ", locationType=" + this.b + ", viewport=" + this.f33082c + ")";
    }
}
