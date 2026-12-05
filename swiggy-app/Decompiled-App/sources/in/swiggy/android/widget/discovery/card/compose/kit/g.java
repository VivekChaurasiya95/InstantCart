package in.swiggy.android.widget.discovery.card.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70420a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f70421c;

    public g(int i2, int i3, long j2) {
        this.f70420a = i2;
        this.b = i3;
        this.f70421c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f70420a == gVar.f70420a && this.b == gVar.b && this.f70421c == gVar.f70421c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f70421c) + androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f70420a) * 31, 31);
    }

    public final String toString() {
        return w.i(this.f70421c, ")", w.u("VideoDuration(cardIndex=", ", videoIndex=", this.f70420a, this.b, ", durationMillis="));
    }
}
