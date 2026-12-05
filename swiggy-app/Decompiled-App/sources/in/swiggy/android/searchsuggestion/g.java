package in.swiggy.android.searchsuggestion;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64181a;
    public final String b;

    public /* synthetic */ g(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.f64181a = "";
        } else {
            this.f64181a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f64181a, gVar.f64181a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f64181a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("NudgeSuggestionLottieConfig(imLottie=", this.f64181a, ", dineoutLottie=", this.b, ")");
    }

    public g() {
        this.f64181a = "";
        this.b = "";
    }
}
