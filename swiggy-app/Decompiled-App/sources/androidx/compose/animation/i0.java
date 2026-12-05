package androidx.compose.animation;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2796a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2797c;

    public i0(float f2, float f3, long j2) {
        this.f2796a = f2;
        this.b = f3;
        this.f2797c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Float.compare(this.f2796a, i0Var.f2796a) == 0 && Float.compare(this.b, i0Var.b) == 0 && this.f2797c == i0Var.f2797c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2797c) + androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f2796a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingInfo(initialVelocity=");
        sb.append(this.f2796a);
        sb.append(", distance=");
        sb.append(this.b);
        sb.append(", duration=");
        return androidx.activity.a.n(sb, this.f2797c, ')');
    }
}
