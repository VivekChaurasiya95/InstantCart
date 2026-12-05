package in.swiggy.android.feature.featureFlags.model;

import androidx.camera.camera2.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f48713a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48714c;

    public /* synthetic */ c(int i2, int i3, int i4, boolean z) {
        if ((i2 & 1) == 0) {
            this.f48713a = false;
        } else {
            this.f48713a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i2 & 4) == 0) {
            this.f48714c = 0;
        } else {
            this.f48714c = i4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f48713a == cVar.f48713a && this.b == cVar.b && this.f48714c == cVar.f48714c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f48714c) + l.b(this.b, Boolean.hashCode(this.f48713a) * 31, 31);
    }

    public final String toString() {
        return l.r(com.google.android.gms.internal.ads.a.i("LottieVideoNoFallbackFeatureFlag(enabled=", ", lottieSamplingRate=", this.b, ", videoSamplingRate=", this.f48713a), this.f48714c, ")");
    }
}
