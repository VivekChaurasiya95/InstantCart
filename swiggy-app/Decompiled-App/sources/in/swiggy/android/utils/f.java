package in.swiggy.android.utils;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f68023a;
    public final boolean b;

    public /* synthetic */ f(int i2, boolean z, boolean z2) {
        if ((i2 & 1) == 0) {
            this.f68023a = false;
        } else {
            this.f68023a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
    }

    public final boolean a() {
        return this.f68023a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f68023a == fVar.f68023a && this.b == fVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f68023a) * 31);
    }

    public final String toString() {
        return "ApiOptimizationConfig(enableLaunchApiOptimisation=" + this.f68023a + ", enableSettingsApiOptimisation=" + this.b + ")";
    }

    public f() {
        this.f68023a = false;
        this.b = false;
    }
}
