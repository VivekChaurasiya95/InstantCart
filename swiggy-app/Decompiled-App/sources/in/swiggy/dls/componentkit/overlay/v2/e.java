package in.swiggy.dls.componentkit.overlay.v2;

import android.content.res.Resources;
import in.swiggy.android.dls.h;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.componentkit.overlay.j;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f81506a = new l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    public static float j(Resources resources, boolean z, boolean z2) {
        int dimensionPixelSize = (!z2 || z) ? resources.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6) : resources.getDimensionPixelSize(h.spacing_xxx_small);
        return dimensionPixelSize;
    }

    public int a(Resources resources) {
        resources.getClass();
        return resources.getDimensionPixelSize(h.spacing_x_small);
    }

    public int b() {
        return 1;
    }

    public abstract int c();

    public int d(Resources resources, j jVar, boolean z) {
        resources.getClass();
        jVar.getClass();
        return resources.getDimensionPixelSize(z ? h.spacing_xx_small : h.spacing_x_small);
    }

    public abstract int e();

    public abstract int f(d dVar);

    public final l g(Resources resources, boolean z, boolean z2, j jVar, boolean z3) {
        resources.getClass();
        jVar.getClass();
        int iD = d(resources, jVar, z3);
        int i2 = i(resources, jVar);
        if (!z2) {
            return new l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, resources.getDimensionPixelSize(h.spacing_x_small));
        }
        if (z && (jVar instanceof in.swiggy.dls.componentkit.overlay.h)) {
            return new l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iD);
        }
        return l.a(this.f81506a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iD, 7);
    }

    public final l h(Resources resources, boolean z, boolean z2, j jVar, boolean z3, boolean z4) {
        jVar.getClass();
        int iD = d(resources, jVar, z4);
        int i2 = i(resources, jVar);
        float fJ = j(resources, z, z2);
        l lVar = this.f81506a;
        if (!z2) {
            return z3 ? lVar : l.a(lVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, resources.getDimensionPixelSize(h.spacing_x_small), 7);
        }
        if (!z) {
            return l.a(lVar, i2 != 0 ? i2 - ((int) fJ) : 0, iD, 5);
        }
        if ((jVar instanceof in.swiggy.dls.componentkit.overlay.h) && ((in.swiggy.dls.componentkit.overlay.h) jVar).f81477c) {
            return l.a(lVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, resources.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp), 7);
        }
        return l.a(lVar, i2 != 0 ? i2 - ((int) fJ) : 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
    }

    public int i(Resources resources, j jVar) {
        resources.getClass();
        jVar.getClass();
        return resources.getDimensionPixelSize(h.spacing_xxx_small);
    }

    public abstract boolean k(d dVar);

    public abstract int l();

    public abstract int m();
}
