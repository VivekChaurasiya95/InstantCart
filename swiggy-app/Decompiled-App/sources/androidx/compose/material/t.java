package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.foundation.layout.c2 f5979a = new androidx.compose.foundation.layout.c2(16.0f, 8.0f, 16.0f, 8.0f);
    public static final float b = 64.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f5980c = 36.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.foundation.layout.c2 f5981d = new androidx.compose.foundation.layout.c2(8.0f, 8.0f, 8.0f, 8.0f);

    public static j0 a(long j2, long j3, long j4, long j5, androidx.compose.runtime.m mVar, int i2, int i3) {
        if ((i3 & 1) != 0) {
            j2 = ((c0) ((androidx.compose.runtime.i0) mVar).k(d0.f5512a)).d();
        }
        if ((i3 & 2) != 0) {
            j3 = d0.b(j2, mVar);
        }
        if ((i3 & 4) != 0) {
            androidx.compose.runtime.z2 z2Var = d0.f5512a;
            androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
            j4 = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.12f, ((c0) i0Var.k(z2Var)).c(), 14), ((c0) i0Var.k(z2Var)).g());
        }
        if ((i3 & 8) != 0) {
            androidx.compose.runtime.z2 z2Var2 = d0.f5512a;
            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
            long jC = ((c0) i0Var2.k(z2Var2)).c();
            long j6 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
            if (((c0) i0Var2.k(z2Var2)).h()) {
                androidx.compose.ui.graphics.i0.l(j6);
            } else {
                androidx.compose.ui.graphics.i0.l(j6);
            }
            j5 = androidx.compose.ui.graphics.a0.c(0.38f, jC, 14);
        }
        return new j0(j2, j3, j4, j5);
    }

    public static l0 b(int i2, androidx.compose.runtime.m mVar, int i3) {
        float f2 = (i3 & 1) != 0 ? 2.0f : 0.0f;
        float f3 = (i3 & 2) != 0 ? 8.0f : 0.0f;
        float f4 = (i3 & 8) != 0 ? 4.0f : 0.0f;
        float f5 = (i3 & 16) != 0 ? 4.0f : 0.0f;
        boolean z = ((((i2 & 14) ^ 6) > 4 && ((androidx.compose.runtime.i0) mVar).d(f2)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && ((androidx.compose.runtime.i0) mVar).d(f3)) || (i2 & 48) == 32) | ((((i2 & 896) ^ 384) > 256 && ((androidx.compose.runtime.i0) mVar).d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) || (i2 & 384) == 256) | ((((i2 & 7168) ^ 3072) > 2048 && ((androidx.compose.runtime.i0) mVar).d(f4)) || (i2 & 3072) == 2048) | ((((57344 & i2) ^ 24576) > 16384 && ((androidx.compose.runtime.i0) mVar).d(f5)) || (i2 & 24576) == 16384);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        if (z || objU == androidx.compose.runtime.l.f6605a) {
            l0 l0Var = new l0(f2, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, f5);
            i0Var.t0(l0Var);
            objU = l0Var;
        }
        return (l0) objU;
    }

    public static j0 c(long j2, androidx.compose.runtime.m mVar, int i2) {
        long j3 = androidx.compose.ui.graphics.a0.f7014j;
        if ((i2 & 2) != 0) {
            j2 = ((c0) ((androidx.compose.runtime.i0) mVar).k(d0.f5512a)).d();
        }
        long j4 = j2;
        androidx.compose.runtime.z2 z2Var = d0.f5512a;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        long jC = ((c0) i0Var.k(z2Var)).c();
        long j5 = ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a;
        if (((c0) i0Var.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j5);
        } else {
            androidx.compose.ui.graphics.i0.l(j5);
        }
        return new j0(j3, j4, j3, androidx.compose.ui.graphics.a0.c(0.38f, jC, 14));
    }
}
