package in.swiggy.android.commons.liteListing;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class t {

    @NotNull
    public static final s Companion = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31900a;
    public final long b;

    public /* synthetic */ t(long j2, int i2, boolean z) {
        this.f31900a = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.b = 5000L;
        } else {
            this.b = j2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f31900a == tVar.f31900a && this.b == tVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.f31900a) * 31);
    }

    public final String toString() {
        return "StartupBehaviorConfig(deferAssetPrecache=" + this.f31900a + ", assetPrecacheDelayMs=" + this.b + ")";
    }

    public t() {
        this.f31900a = false;
        this.b = 5000L;
    }
}
