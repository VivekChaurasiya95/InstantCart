package in.swiggy.android.commons.liteListing;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31885a;

    public /* synthetic */ c(int i2, boolean z) {
        if ((i2 & 1) == 0) {
            this.f31885a = false;
        } else {
            this.f31885a = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f31885a == ((c) obj).f31885a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31885a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ImageLoadingBehaviorConfig(disableCrossFade=", ")", this.f31885a);
    }

    public c() {
        this.f31885a = false;
    }
}
