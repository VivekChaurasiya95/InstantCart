package androidx.compose.material;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f5793a = new o0();

    public static long a(float f2, int i2, long j2, androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.j0(-1687113661);
        c0 c0Var = (c0) i0Var.k(d0.f5512a);
        if (androidx.compose.ui.unit.g.b(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) <= 0 || c0Var.h()) {
            i0Var.j0(-1095489470);
            i0Var.s(false);
        } else {
            i0Var.j0(-1095627978);
            androidx.compose.runtime.z2 z2Var = e1.f5543a;
            j2 = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(((((float) Math.log(f2 + 1.0f)) * 4.5f) + 2.0f) / 100.0f, d0.b(j2, i0Var), 14), j2);
            i0Var.s(false);
        }
        i0Var.s(false);
        return j2;
    }
}
