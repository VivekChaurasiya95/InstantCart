package in.swiggy.android.web.tejas.resources;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f68623a;
    public final long b;

    public /* synthetic */ f(long j2, int i2, boolean z) {
        this.f68623a = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.b = 10000L;
        } else {
            this.b = j2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f68623a == fVar.f68623a && this.b == fVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.f68623a) * 31);
    }

    public final String toString() {
        return "FoodCartShimmerConfigData(isEnabled=" + this.f68623a + ", shimmerTimeout=" + this.b + ")";
    }

    public f() {
        this.f68623a = false;
        this.b = 10000L;
    }
}
