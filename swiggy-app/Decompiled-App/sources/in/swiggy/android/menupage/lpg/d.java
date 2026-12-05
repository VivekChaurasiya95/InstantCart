package in.swiggy.android.menupage.lpg;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56311a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f56313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f56314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f56315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f56316g;

    public /* synthetic */ d(int i2, String str, String str2, int i3, String str3, long j2, long j3, long j4) {
        this.f56311a = (i2 & 1) == 0 ? "https://toing-media-assets.swiggy.com/Toing%20Vs%20Other%20apps/aniamtion/for-s23%20(1).lottie" : str;
        if ((i2 & 2) == 0) {
            this.b = "https://toing-media-assets.swiggy.com/Toing%20Vs%20Other%20apps/aniamtion/LPGLOTTIEF22.lottie";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f56312c = 1;
        } else {
            this.f56312c = i3;
        }
        if ((i2 & 8) == 0) {
            this.f56313d = "v1";
        } else {
            this.f56313d = str3;
        }
        if ((i2 & 16) == 0) {
            this.f56314e = 5000L;
        } else {
            this.f56314e = j2;
        }
        if ((i2 & 32) == 0) {
            this.f56315f = 300L;
        } else {
            this.f56315f = j3;
        }
        if ((i2 & 64) == 0) {
            this.f56316g = 700L;
        } else {
            this.f56316g = j4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f56311a, dVar.f56311a) && Intrinsics.e(this.b, dVar.b) && this.f56312c == dVar.f56312c && Intrinsics.e(this.f56313d, dVar.f56313d) && this.f56314e == dVar.f56314e && this.f56315f == dVar.f56315f && this.f56316g == dVar.f56316g;
    }

    public final int hashCode() {
        return Long.hashCode(this.f56316g) + l.c(l.c(w.b(l.b(this.f56312c, w.b(this.f56311a.hashCode() * 31, 31, this.b), 31), 31, this.f56313d), 31, this.f56314e), 31, this.f56315f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LpgReinforcementConfig(lottieURL=", this.f56311a, ", lottieURLForSmallDimension=", this.b, ", durationDays=");
        androidx.compose.ui.unit.a.x(sbW, this.f56312c, ", resetIdentifier=", this.f56313d, ", animationDurationMs=");
        sbW.append(this.f56314e);
        l.C(this.f56315f, ", scrollSettleDelayMs=", ", croutonDelayMs=", sbW);
        return w.i(this.f56316g, ")", sbW);
    }
}
