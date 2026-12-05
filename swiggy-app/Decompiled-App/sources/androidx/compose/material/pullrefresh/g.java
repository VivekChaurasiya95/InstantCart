package androidx.compose.material.pullrefresh;

import androidx.compose.foundation.t1;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.j;
import androidx.compose.runtime.q2;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f5845a;
    public final h1 b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q2 f5850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q2 f5851h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f5846c = t.h(new c(this, 1));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f5847d = t.p(Boolean.FALSE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q2 f5848e = j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q2 f5849f = j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t1 f5852i = new t1();

    public g(d0 d0Var, h1 h1Var, float f2, float f3) {
        this.f5845a = d0Var;
        this.b = h1Var;
        this.f5850g = j.o(f3);
        this.f5851h = j.o(f2);
    }

    public final float a() {
        return ((Number) this.f5846c.getValue()).floatValue();
    }

    public final boolean b() {
        return ((Boolean) ((w2) this.f5847d).getValue()).booleanValue();
    }
}
