package in.swiggy.android.constants;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f39051a;
    public final boolean b;

    public /* synthetic */ c(int i2, boolean z, boolean z2) {
        if ((i2 & 1) == 0) {
            this.f39051a = false;
        } else {
            this.f39051a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f39051a == cVar.f39051a && this.b == cVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f39051a) * 31);
    }

    public final String toString() {
        return "InstamartPreloadEnabledConfig(imShell=" + this.f39051a + ", swiggy=" + this.b + ")";
    }

    public c() {
        this.f39051a = false;
        this.b = false;
    }
}
