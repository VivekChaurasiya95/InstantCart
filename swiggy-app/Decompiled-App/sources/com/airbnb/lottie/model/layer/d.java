package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.collection.u;
import androidx.compose.foundation.gestures.k0;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.animation.keyframe.r;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends b {
    public com.airbnb.lottie.animation.keyframe.e D;
    public final ArrayList E;
    public final RectF F;
    public final RectF G;
    public final RectF H;
    public final com.airbnb.lottie.utils.j I;
    public final k0 J;
    public float K;
    public boolean L;
    public final com.airbnb.lottie.animation.keyframe.g M;

    public d(x xVar, f fVar, List list, com.airbnb.lottie.j jVar) {
        b bVar;
        b hVar;
        super(xVar, fVar);
        this.E = new ArrayList();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new com.airbnb.lottie.utils.j();
        this.J = new k0(3);
        this.L = true;
        com.airbnb.lottie.model.animatable.b bVar2 = fVar.s;
        if (bVar2 != null) {
            com.airbnb.lottie.animation.keyframe.h hVarC = bVar2.c();
            this.D = hVarC;
            h(hVarC);
            this.D.a(this);
        } else {
            this.D = null;
        }
        u uVar = new u(jVar.f14298j.size());
        int size = list.size() - 1;
        b bVar3 = null;
        while (true) {
            if (size < 0) {
                for (int i2 = 0; i2 < uVar.h(); i2++) {
                    b bVar4 = (b) uVar.b(uVar.e(i2));
                    if (bVar4 != null && (bVar = (b) uVar.b(bVar4.p.f14441f)) != null) {
                        bVar4.t = bVar;
                    }
                }
                androidx.camera.core.imagecapture.k kVar = this.p.x;
                if (kVar != null) {
                    this.M = new com.airbnb.lottie.animation.keyframe.g(this, this, kVar);
                    return;
                }
                return;
            }
            f fVar2 = (f) list.get(size);
            switch (a.f14423a[fVar2.f14440e.ordinal()]) {
                case 1:
                    hVar = new h(xVar, fVar2, this, jVar);
                    break;
                case 2:
                    hVar = new d(xVar, fVar2, (List) jVar.f14291c.get(fVar2.f14442g), jVar);
                    break;
                case 3:
                    hVar = new i(xVar, fVar2);
                    break;
                case 4:
                    hVar = new e(xVar, fVar2);
                    break;
                case 5:
                    hVar = new g(xVar, fVar2);
                    break;
                case 6:
                    hVar = new l(xVar, fVar2);
                    break;
                default:
                    com.airbnb.lottie.utils.d.b("Unknown layer type " + fVar2.f14440e);
                    hVar = null;
                    break;
            }
            if (hVar != null) {
                uVar.f(hVar.p.f14439d, hVar);
                if (bVar3 != null) {
                    bVar3.s = hVar;
                    bVar3 = null;
                } else {
                    this.E.add(0, hVar);
                    int i3 = c.f14436a[fVar2.u.ordinal()];
                    if (i3 == 1 || i3 == 2) {
                        bVar3 = hVar;
                    }
                }
            }
            size--;
        }
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        super.f(jVar, obj);
        if (obj == b0.C) {
            if (jVar == null) {
                com.airbnb.lottie.animation.keyframe.e eVar = this.D;
                if (eVar != null) {
                    eVar.k(null);
                    return;
                }
                return;
            }
            r rVar = new r(jVar, null);
            this.D = rVar;
            rVar.a(this);
            h(this.D);
            return;
        }
        com.airbnb.lottie.animation.keyframe.g gVar = this.M;
        if (obj == 5 && gVar != null) {
            gVar.f14087c.k(jVar);
            return;
        }
        if (obj == b0.E && gVar != null) {
            gVar.c(jVar);
            return;
        }
        if (obj == b0.F && gVar != null) {
            gVar.f14089e.k(jVar);
            return;
        }
        if (obj == b0.G && gVar != null) {
            gVar.f14090f.k(jVar);
        } else {
            if (obj != b0.H || gVar == null) {
                return;
            }
            gVar.f14091g.k(jVar);
        }
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.animation.content.f
    public final void g(RectF rectF, Matrix matrix, boolean z) {
        super.g(rectF, matrix, z);
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.F;
            rectF2.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            ((b) arrayList.get(size)).g(rectF2, this.n, true);
            rectF.union(rectF2);
        }
    }

    @Override // com.airbnb.lottie.model.layer.b
    public final void k(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        Canvas canvasE;
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        boolean z = false;
        com.airbnb.lottie.animation.keyframe.g gVar = this.M;
        boolean z2 = (bVar == null && gVar == null) ? false : true;
        x xVar = this.o;
        boolean z3 = xVar.v;
        ArrayList<b> arrayList = this.E;
        if ((z3 && arrayList.size() > 1 && i2 != 255) || (z2 && xVar.w)) {
            z = true;
        }
        int i3 = z ? 255 : i2;
        if (gVar != null) {
            bVar = gVar.b(matrix, i3);
        }
        boolean z4 = this.L;
        f fVar = this.p;
        RectF rectF = this.G;
        if (z4 || !"__container".equals(fVar.f14438c)) {
            rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fVar.o, fVar.p);
            matrix.mapRect(rectF);
        } else {
            rectF.setEmpty();
            for (b bVar2 : arrayList) {
                RectF rectF2 = this.H;
                bVar2.g(rectF2, matrix, true);
                rectF.union(rectF2);
            }
        }
        com.airbnb.lottie.utils.j jVar = this.I;
        if (z) {
            k0 k0Var = this.J;
            k0Var.f3388c = null;
            k0Var.b = i2;
            if (bVar != null) {
                if (Color.alpha(bVar.f14537d) > 0) {
                    k0Var.f3388c = bVar;
                } else {
                    k0Var.f3388c = null;
                }
                bVar = null;
            }
            canvasE = jVar.e(canvas, rectF, k0Var);
        } else {
            canvasE = canvas;
        }
        canvas.save();
        if (canvas.clipRect(rectF)) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((b) arrayList.get(size)).d(canvasE, matrix, i3, bVar);
            }
        }
        if (z) {
            jVar.c();
        }
        canvas.restore();
        AsyncUpdates asyncUpdates2 = com.airbnb.lottie.d.f14273a;
    }

    @Override // com.airbnb.lottie.model.layer.b
    public final void p(com.airbnb.lottie.model.e eVar, int i2, ArrayList arrayList, com.airbnb.lottie.model.e eVar2) {
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = this.E;
            if (i3 >= arrayList2.size()) {
                return;
            }
            ((b) arrayList2.get(i3)).e(eVar, i2, arrayList, eVar2);
            i3++;
        }
    }

    @Override // com.airbnb.lottie.model.layer.b
    public final void q(boolean z) {
        super.q(z);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((b) it.next()).q(z);
        }
    }

    @Override // com.airbnb.lottie.model.layer.b
    public final void r(float f2) {
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        this.K = f2;
        super.r(f2);
        com.airbnb.lottie.animation.keyframe.e eVar = this.D;
        f fVar = this.p;
        if (eVar != null) {
            com.airbnb.lottie.j jVar = this.o.f14594a;
            f2 = ((((Float) eVar.f()).floatValue() * fVar.b.n) - fVar.b.f14300l) / ((jVar.f14301m - jVar.f14300l) + 0.01f);
        }
        if (this.D == null) {
            float f3 = fVar.n;
            com.airbnb.lottie.j jVar2 = fVar.b;
            f2 -= f3 / (jVar2.f14301m - jVar2.f14300l);
        }
        if (fVar.f14448m != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !"__container".equals(fVar.f14438c)) {
            f2 /= fVar.f14448m;
        }
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((b) arrayList.get(size)).r(f2);
        }
        AsyncUpdates asyncUpdates2 = com.airbnb.lottie.d.f14273a;
    }
}
