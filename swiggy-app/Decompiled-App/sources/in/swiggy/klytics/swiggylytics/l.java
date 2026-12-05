package in.swiggy.klytics.swiggylytics;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84676a;
    public final f b;

    public /* synthetic */ l(int i2, int i3, f fVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, j.f84675a.getDescriptor());
            throw null;
        }
        this.f84676a = i3;
        this.b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f84676a == lVar.f84676a && Intrinsics.e(this.b, lVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f84676a) * 31);
    }

    public final String toString() {
        return "SwigglyticsConfig(statusCode=" + this.f84676a + ", configData=" + this.b + ')';
    }
}
