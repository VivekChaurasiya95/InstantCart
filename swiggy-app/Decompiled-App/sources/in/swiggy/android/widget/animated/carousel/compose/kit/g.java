package in.swiggy.android.widget.animated.carousel.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f68899a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f68900c;

    public g(int i2, long j2, long j3) {
        this.f68899a = i2;
        this.b = j2;
        this.f68900c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f68899a == gVar.f68899a && this.b == gVar.b && this.f68900c == gVar.f68900c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f68900c) + androidx.camera.camera2.internal.l.c(Integer.hashCode(this.f68899a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageActivated(index=");
        sb.append(this.f68899a);
        sb.append(", watchedTimeMillis=");
        sb.append(this.b);
        return androidx.compose.ui.unit.a.k(this.f68900c, ", videoDurationMillis=", ")", sb);
    }
}
