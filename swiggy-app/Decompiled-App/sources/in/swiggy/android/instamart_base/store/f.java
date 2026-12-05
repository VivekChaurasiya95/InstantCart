package in.swiggy.android.instamart_base.store;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f54236a;

    public /* synthetic */ f(int i2, boolean z) {
        if ((i2 & 1) == 0) {
            this.f54236a = false;
        } else {
            this.f54236a = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f54236a == ((f) obj).f54236a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f54236a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("FeatureFlagsConfig(assortment3Enabled=", ")", this.f54236a);
    }

    public f(boolean z) {
        this.f54236a = z;
    }
}
