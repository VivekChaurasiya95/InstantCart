package in.swiggy.dls.im.componentkit.items.compose;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f83784a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f83785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f83786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f83787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f83788f;

    public a(int i2, int i3, boolean z, boolean z2, boolean z3, String str) {
        this.f83784a = i2;
        this.b = i3;
        this.f83785c = z;
        this.f83786d = z2;
        this.f83787e = z3;
        this.f83788f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f83784a == aVar.f83784a && this.b == aVar.b && this.f83785c == aVar.f83785c && this.f83786d == aVar.f83786d && this.f83787e == aVar.f83787e && Intrinsics.e(this.f83788f, aVar.f83788f);
    }

    public final int hashCode() {
        int iC = w.c(w.c(w.c(l.b(this.b, Integer.hashCode(this.f83784a) * 31, 31), 31, this.f83785c), 31, this.f83786d), 31, this.f83787e);
        String str = this.f83788f;
        return Boolean.hashCode(true) + w.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, true);
    }

    public final String toString() {
        StringBuilder sbU = w.u("ImMaxSaverPriceState(price=", ", mov=", this.f83784a, this.b, ", isUnlocked=");
        com.airbnb.lottie.compose.a.A(sbU, this.f83785c, ", isAvailable=", this.f83786d, ", isInstarush=");
        sbU.append(this.f83787e);
        sbU.append(", instarushEndTime=");
        sbU.append(this.f83788f);
        sbU.append(", handleUiTruncations=true, renderedAtItemLevel=true)");
        return sbU.toString();
    }
}
