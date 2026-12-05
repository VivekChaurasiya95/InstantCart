package in.swiggy.android.commons.liteListing;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class q {

    @NotNull
    public static final p Companion = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31898a;

    public /* synthetic */ q(int i2, boolean z) {
        if ((i2 & 1) == 0) {
            this.f31898a = false;
        } else {
            this.f31898a = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && this.f31898a == ((q) obj).f31898a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31898a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("NavigationBehaviorConfig(forceFullScreenPdp=", ")", this.f31898a);
    }

    public q() {
        this.f31898a = false;
    }
}
