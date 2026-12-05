package in.swiggy.android.feature.featureFlags.model;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f48716a;
    public final int b;

    public /* synthetic */ f(int i2, boolean z, int i3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, d.f48715a.getDescriptor());
            throw null;
        }
        this.f48716a = z;
        this.b = i3;
    }

    public final boolean a() {
        return this.f48716a;
    }

    public final int b() {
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
        return this.f48716a == fVar.f48716a && this.b == fVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Boolean.hashCode(this.f48716a) * 31);
    }

    public final String toString() {
        return "MediaRequestMetadataModel(enabled=" + this.f48716a + ", samplingRate=" + this.b + ")";
    }
}
