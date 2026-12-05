package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class m0 {

    @NotNull
    public static final l0 Companion = new l0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84441a;
    public final String b;

    public /* synthetic */ m0(int i2, int i3, String str) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, k0.f84434a.getDescriptor());
            throw null;
        }
        this.f84441a = i3;
        this.b = str;
    }

    public final int a() {
        return this.f84441a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return this.f84441a == m0Var.f84441a && Intrinsics.e(this.b, m0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f84441a) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.k(this.f84441a, "MenuHeader(ftueCapping=", ", ftueBanner=", this.b, ")");
    }
}
