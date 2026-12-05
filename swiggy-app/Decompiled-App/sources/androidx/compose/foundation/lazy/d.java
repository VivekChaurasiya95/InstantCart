package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.k2;
import androidx.compose.animation.core.w1;
import androidx.compose.animation.core.x0;
import androidx.compose.runtime.g1;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g1 f3755a;
    public g1 b;

    public static androidx.compose.ui.q a(d dVar, x0 x0Var, w1 w1Var, int i2) {
        x0 x0VarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, null, 5);
        if ((i2 & 2) != 0) {
            androidx.compose.ui.geometry.c cVar = k2.f2589a;
            x0Var = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.k(4294967297L), 1);
        }
        androidx.compose.animation.core.b0 b0VarH = w1Var;
        if ((i2 & 4) != 0) {
            b0VarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, null, 5);
        }
        dVar.getClass();
        return new androidx.compose.foundation.lazy.layout.n(x0VarH, x0Var, b0VarH);
    }

    public static androidx.compose.ui.q b(d dVar, androidx.compose.ui.q qVar) {
        return qVar.then(new h0(dVar.f3755a, null, 4));
    }
}
