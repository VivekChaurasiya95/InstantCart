package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.z0;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final androidx.compose.ui.q a(androidx.compose.ui.q qVar, z0 z0Var) {
        return i0.j(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z0Var, 518143);
    }

    public static final androidx.compose.ui.q b(androidx.compose.ui.q qVar) {
        return i0.j(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 520191);
    }

    public static androidx.compose.ui.q c(androidx.compose.ui.q qVar, androidx.compose.ui.graphics.painter.c cVar, androidx.compose.ui.c cVar2, androidx.compose.ui.layout.p pVar, float f2, b0 b0Var, int i2) {
        boolean z = (i2 & 2) != 0;
        if ((i2 & 4) != 0) {
            cVar2 = androidx.compose.ui.b.f6882e;
        }
        androidx.compose.ui.c cVar3 = cVar2;
        if ((i2 & 8) != 0) {
            pVar = androidx.compose.ui.layout.o.f7682e;
        }
        androidx.compose.ui.layout.p pVar2 = pVar;
        if ((i2 & 16) != 0) {
            f2 = 1.0f;
        }
        float f3 = f2;
        if ((i2 & 32) != 0) {
            b0Var = null;
        }
        return qVar.then(new m(cVar, z, cVar3, pVar2, f3, b0Var));
    }

    public static final androidx.compose.ui.q d(androidx.compose.ui.q qVar, float f2, z0 z0Var, boolean z, long j2, long j3) {
        return (androidx.compose.ui.unit.g.b(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0 || z) ? qVar.then(new q(f2, z0Var, z, j2, j3)) : qVar;
    }

    public static androidx.compose.ui.q e(androidx.compose.ui.q qVar, float f2, z0 z0Var, boolean z, long j2, long j3, int i2) {
        if ((i2 & 2) != 0) {
            z0Var = i0.b;
        }
        z0 z0Var2 = z0Var;
        if ((i2 & 4) != 0) {
            z = androidx.compose.ui.unit.g.b(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            j2 = j0.f7122a;
        }
        return d(qVar, f2, z0Var2, z2, j2, (i2 & 16) != 0 ? j0.f7122a : j3);
    }
}
