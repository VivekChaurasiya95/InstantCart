package in.swiggy.android.commons.liteListing;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class k {

    @NotNull
    public static final j Companion = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31894a;

    public /* synthetic */ k(int i2, boolean z) {
        if ((i2 & 1) == 0) {
            this.f31894a = false;
        } else {
            this.f31894a = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.f31894a == ((k) obj).f31894a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31894a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("LottieBehaviorConfig(disableLottieLoader=", ")", this.f31894a);
    }

    public k() {
        this.f31894a = false;
    }
}
