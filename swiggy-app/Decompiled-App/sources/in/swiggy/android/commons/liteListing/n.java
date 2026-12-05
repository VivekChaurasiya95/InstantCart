package in.swiggy.android.commons.liteListing;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class n {

    @NotNull
    public static final m Companion = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31896a;

    public /* synthetic */ n(int i2, boolean z) {
        if ((i2 & 1) == 0) {
            this.f31896a = false;
        } else {
            this.f31896a = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && this.f31896a == ((n) obj).f31896a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31896a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("MotionBehaviorConfig(disableParallax=", ")", this.f31896a);
    }

    public n() {
        this.f31896a = false;
    }
}
