package in.swiggy.android.track.v4.data.savingswidget.model;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66579a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f66580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f66581d;

    public a(int i2, int i3, long j2, long j3) {
        this.f66579a = i2;
        this.b = j2;
        this.f66580c = j3;
        this.f66581d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f66579a == aVar.f66579a && this.b == aVar.b && this.f66580c == aVar.f66580c && this.f66581d == aVar.f66581d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f66581d) + l.c(l.c(Integer.hashCode(this.f66579a) * 31, 31, this.b), 31, this.f66580c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackSavingsAnimationConfig(type=");
        sb.append(this.f66579a);
        sb.append(", startDelayMs=");
        sb.append(this.b);
        l.C(this.f66580c, ", durationMs=", ", frequencyCapping=", sb);
        return l.r(sb, this.f66581d, ")");
    }
}
