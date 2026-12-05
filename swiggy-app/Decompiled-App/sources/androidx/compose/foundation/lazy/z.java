package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.w0;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;

/* JADX INFO: loaded from: classes3.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4287a;
    public final g1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g1 f4288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w0 f4291f;

    public z(int i2, int i3, int i4) {
        this.f4287a = i4;
        switch (i4) {
            case 1:
                this.b = androidx.compose.runtime.j.p(i2);
                this.f4288c = androidx.compose.runtime.j.p(i3);
                this.f4291f = new w0(i2, 90, 200);
                break;
            default:
                this.b = androidx.compose.runtime.j.p(i2);
                this.f4288c = androidx.compose.runtime.j.p(i3);
                this.f4291f = new w0(i2, 30, 100);
                break;
        }
    }

    public final int a() {
        switch (this.f4287a) {
            case 0:
                break;
        }
        return ((s2) this.b).i();
    }

    public final int b() {
        switch (this.f4287a) {
            case 0:
                break;
        }
        return ((s2) this.f4288c).i();
    }

    public final void c(int i2, int i3) {
        int i4 = this.f4287a;
        g1 g1Var = this.f4288c;
        w0 w0Var = this.f4291f;
        g1 g1Var2 = this.b;
        switch (i4) {
            case 0:
                if (i2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    androidx.compose.foundation.internal.a.a("Index should be non-negative (" + i2 + ')');
                }
                ((s2) g1Var2).j(i2);
                w0Var.b(i2);
                ((s2) g1Var).j(i3);
                break;
            default:
                if (i2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    androidx.compose.foundation.internal.a.a("Index should be non-negative");
                }
                ((s2) g1Var2).j(i2);
                w0Var.b(i2);
                ((s2) g1Var).j(i3);
                break;
        }
    }
}
