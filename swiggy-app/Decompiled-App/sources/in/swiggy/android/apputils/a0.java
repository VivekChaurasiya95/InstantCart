package in.swiggy.android.apputils;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@kotlinx.serialization.g
public final class a0 {

    @NotNull
    public static final z Companion = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30268a;

    public /* synthetic */ a0(int i2, boolean z) {
        if ((i2 & 1) == 0) {
            this.f30268a = false;
        } else {
            this.f30268a = z;
        }
    }

    public final boolean a() {
        return this.f30268a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && this.f30268a == ((a0) obj).f30268a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f30268a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("SessionReplayEnabledFlag(enabled=", ")", this.f30268a);
    }
}
