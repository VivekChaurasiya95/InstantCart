package in.swiggy.koordinates.compass.directions.api.models.swiggy;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class r {

    @NotNull
    public static final q Companion = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84915a;

    public /* synthetic */ r(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.f84915a = str;
        } else {
            a2.b(i2, 1, p.f84914a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && Intrinsics.e(this.f84915a, ((r) obj).f84915a);
    }

    public final int hashCode() {
        return this.f84915a.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("SwiggyEncodedPolyline(points="), this.f84915a, ')');
    }
}
