package in.swiggy.koordinates.compass.directions.api.models.swiggy;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84906a;
    public final r b;

    public /* synthetic */ i(int i2, String str, r rVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, g.f84905a.getDescriptor());
            throw null;
        }
        this.f84906a = str;
        this.b = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f84906a, iVar.f84906a) && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        return this.b.f84915a.hashCode() + (this.f84906a.hashCode() * 31);
    }

    public final String toString() {
        return "SwiggyDirections(routeId=" + this.f84906a + ", polyLine=" + this.b + ')';
    }
}
