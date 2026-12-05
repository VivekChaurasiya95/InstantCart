package in.swiggy.android.compass.reverseGeocode;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33090a;
    public final z b;

    public /* synthetic */ j(int i2, String str, z zVar) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, h.f33089a.getDescriptor());
            throw null;
        }
        this.f33090a = str;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = zVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f33090a, jVar.f33090a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f33090a.hashCode() * 31;
        z zVar = this.b;
        return iHashCode + (zVar == null ? 0 : zVar.hashCode());
    }

    public final String toString() {
        return "PoiComponentGeometry(type=" + this.f33090a + ", point=" + this.b + ")";
    }
}
