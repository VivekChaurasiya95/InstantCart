package in.swiggy.koordinates.compass.directions.api.models.swiggy;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f84902a;

    public /* synthetic */ c(int i2, f fVar) {
        if (1 == (i2 & 1)) {
            this.f84902a = fVar;
        } else {
            a2.b(i2, 1, a.f84901a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f84902a, ((c) obj).f84902a);
    }

    public final int hashCode() {
        return this.f84902a.hashCode();
    }

    public final String toString() {
        return "DirectionsLocationInfo(location=" + this.f84902a + ')';
    }

    public c(f fVar) {
        this.f84902a = fVar;
    }
}
