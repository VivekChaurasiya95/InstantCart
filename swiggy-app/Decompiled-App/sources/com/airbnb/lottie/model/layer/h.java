package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.model.content.n;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends b {
    public final com.airbnb.lottie.animation.content.e D;
    public final d E;
    public final com.airbnb.lottie.animation.keyframe.g F;

    public h(x xVar, f fVar, d dVar, com.airbnb.lottie.j jVar) {
        super(xVar, fVar);
        this.E = dVar;
        com.airbnb.lottie.animation.content.e eVar = new com.airbnb.lottie.animation.content.e(xVar, this, new n("__container", fVar.f14437a, false), jVar);
        this.D = eVar;
        List list = Collections.EMPTY_LIST;
        eVar.b(list, list);
        androidx.camera.core.imagecapture.k kVar = this.p.x;
        if (kVar != null) {
            this.F = new com.airbnb.lottie.animation.keyframe.g(this, this, kVar);
        }
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        super.f(jVar, obj);
        PointF pointF = b0.f14127a;
        com.airbnb.lottie.animation.keyframe.g gVar = this.F;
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
        this.D.g(rectF, this.n, z);
    }

    @Override // com.airbnb.lottie.model.layer.b
    public final void k(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        com.airbnb.lottie.animation.keyframe.g gVar = this.F;
        if (gVar != null) {
            bVar = gVar.b(matrix, i2);
        }
        this.D.d(canvas, matrix, i2, bVar);
    }

    @Override // com.airbnb.lottie.model.layer.b
    public final com.google.android.gms.auth.api.signin.internal.h l() {
        com.google.android.gms.auth.api.signin.internal.h hVar = this.p.w;
        return hVar != null ? hVar : this.E.p.w;
    }

    @Override // com.airbnb.lottie.model.layer.b
    public final void p(com.airbnb.lottie.model.e eVar, int i2, ArrayList arrayList, com.airbnb.lottie.model.e eVar2) {
        this.D.e(eVar, i2, arrayList, eVar2);
    }
}
