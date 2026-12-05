package in.swiggy.android.analytics.mixpanel;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30071a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30073d;

    public a(boolean z, double d2, int i2, boolean z2) {
        this.f30071a = z;
        this.b = d2;
        this.f30072c = i2;
        this.f30073d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f30071a == aVar.f30071a && Double.compare(this.b, aVar.b) == 0 && this.f30072c == aVar.f30072c && this.f30073d == aVar.f30073d;
    }

    public final int hashCode() {
        return ((Boolean.hashCode(this.f30073d) + l.b(this.f30072c, a1.b(this.b, Boolean.hashCode(this.f30071a) * 31, 31), 31)) * 31) - 1598510952;
    }

    public final String toString() {
        return "SessionReplayConfig(isEnabled=" + this.f30071a + ", samplingPercent=" + this.b + ", flushInterval=" + this.f30072c + ", wifiOnly=" + this.f30073d + ", mixpanelToken=2f9f8a1bdce68a32ac1c1aeb5944a78b)";
    }
}
