package in.swiggy.android.analytics.mixpanel;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30081a;
    public final double b;

    public /* synthetic */ h(double d2, int i2, boolean z) {
        this.f30081a = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.b = 100.0d;
        } else {
            this.b = d2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f30081a == hVar.f30081a && Double.compare(this.b, hVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Boolean.hashCode(this.f30081a) * 31);
    }

    public final String toString() {
        return "ReplayXpConfigDto(isEnabled=" + this.f30081a + ", samplingPercent=" + this.b + ")";
    }
}
