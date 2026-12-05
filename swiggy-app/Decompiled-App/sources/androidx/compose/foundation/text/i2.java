package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;

/* JADX INFO: loaded from: classes.dex */
public final class i2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.work.impl.model.e f4768g = com.google.android.gms.dynamite.f.z0(new h2(0), new v0(2));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.q2 f4769a;
    public final androidx.compose.runtime.q2 b = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.g1 f4770c = androidx.compose.runtime.j.p(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.geometry.c f4771d = androidx.compose.ui.geometry.c.f6992e;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4772e = androidx.compose.ui.text.a1.b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f4773f;

    public i2(Orientation orientation, float f2) {
        this.f4769a = androidx.compose.runtime.j.o(f2);
        this.f4773f = androidx.compose.runtime.t.o(orientation, androidx.compose.runtime.w0.f6823f);
    }

    public final void a(Orientation orientation, androidx.compose.ui.geometry.c cVar, int i2, int i3) {
        float f2;
        float f3 = i3 - i2;
        this.b.j(f3);
        float f4 = cVar.f6993a;
        float f5 = cVar.b;
        androidx.compose.ui.geometry.c cVar2 = this.f4771d;
        float f6 = cVar2.f6993a;
        androidx.compose.runtime.q2 q2Var = this.f4769a;
        if (f4 != f6 || f5 != cVar2.b) {
            boolean z = orientation == Orientation.Vertical;
            if (z) {
                f4 = f5;
            }
            float f7 = z ? cVar.f6995d : cVar.f6994c;
            float fI = q2Var.i();
            float f8 = i2;
            float f9 = fI + f8;
            if (f7 <= f9 && (f4 >= fI || f7 - f4 <= f8)) {
                f2 = (f4 >= fI || f7 - f4 > f8) ? 0.0f : f4 - fI;
            } else {
                f2 = f7 - f9;
            }
            q2Var.j(q2Var.i() + f2);
            this.f4771d = cVar;
        }
        q2Var.j(kotlin.ranges.r.c(q2Var.i(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3));
        ((androidx.compose.runtime.s2) this.f4770c).j(i2);
    }
}
