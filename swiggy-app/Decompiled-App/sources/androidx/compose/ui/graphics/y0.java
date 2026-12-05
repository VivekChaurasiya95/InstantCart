package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y0 f7445d = new y0(0, 7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7446a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7447c;

    public /* synthetic */ y0(long j2, int i2) {
        this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0.c(4278190080L), (i2 & 2) != 0 ? 0L : j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return a0.d(this.f7446a, y0Var.f7446a) && androidx.compose.ui.geometry.b.b(this.b, y0Var.b) && this.f7447c == y0Var.f7447c;
    }

    public final int hashCode() {
        int i2 = a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Float.hashCode(this.f7447c) + androidx.camera.camera2.internal.l.c(Long.hashCode(this.f7446a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        androidx.appcompat.widget.a1.u(this.f7446a, ", offset=", sb);
        sb.append((Object) androidx.compose.ui.geometry.b.i(this.b));
        sb.append(", blurRadius=");
        return androidx.appcompat.widget.a1.k(sb, this.f7447c, ')');
    }

    public y0(float f2, long j2, long j3) {
        this.f7446a = j2;
        this.b = j3;
        this.f7447c = f2;
    }
}
