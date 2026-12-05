package in.swiggy.android.compass.reverseGeocode;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class m {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f33092a;
    public final z b;

    public /* synthetic */ m(int i2, z zVar, z zVar2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, k.f33091a.getDescriptor());
            throw null;
        }
        this.f33092a = zVar;
        this.b = zVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f33092a, mVar.f33092a) && Intrinsics.e(this.b, mVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f33092a.hashCode() * 31);
    }

    public final String toString() {
        return "RecommendsViewport(northeast=" + this.f33092a + ", southwest=" + this.b + ")";
    }
}
