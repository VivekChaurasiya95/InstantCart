package in.swiggy.android.web.tejas.resources;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f68625a;
    public final long b;

    public /* synthetic */ j(long j2, int i2, boolean z) {
        this.f68625a = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.b = 10000L;
        } else {
            this.b = j2;
        }
    }

    public final boolean a() {
        return this.f68625a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f68625a == jVar.f68625a && this.b == jVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.f68625a) * 31);
    }

    public final String toString() {
        return "ImCartShimmerConfigData(isEnabled=" + this.f68625a + ", shimmerTimeout=" + this.b + ")";
    }

    public j() {
        this.f68625a = false;
        this.b = 10000L;
    }
}
