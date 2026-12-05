package in.swiggy.android.instamart.config;

import androidx.appcompat.widget.a1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class r {

    @NotNull
    public static final q Companion = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f53445a;
    public final double b;

    public /* synthetic */ r(int i2, double d2, double d3) {
        this.f53445a = (i2 & 1) == 0 ? 0.5d : d2;
        if ((i2 & 2) == 0) {
            this.b = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.b = d3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Double.compare(this.f53445a, rVar.f53445a) == 0 && Double.compare(this.b, rVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.f53445a) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.p(a1.p("ImReelSneakPeekPoint(x=", ", y=", this.f53445a), this.b, ")");
    }

    public r(double d2) {
        this.f53445a = 0.5d;
        this.b = d2;
    }
}
