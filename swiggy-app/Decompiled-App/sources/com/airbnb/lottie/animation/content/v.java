package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends b {
    public final com.airbnb.lottie.model.layer.b q;
    public final String r;
    public final boolean s;
    public final com.airbnb.lottie.animation.keyframe.f t;
    public com.airbnb.lottie.animation.keyframe.r u;

    public v(x xVar, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.q qVar) {
        super(xVar, bVar, qVar.f14410g.toPaintCap(), qVar.f14411h.toPaintJoin(), qVar.f14412i, qVar.f14408e, qVar.f14409f, qVar.f14406c, qVar.b);
        this.q = bVar;
        this.r = qVar.f14405a;
        this.s = qVar.f14413j;
        com.airbnb.lottie.animation.keyframe.e eVarC = qVar.f14407d.c();
        this.t = (com.airbnb.lottie.animation.keyframe.f) eVarC;
        eVarC.a(this);
        bVar.h(eVarC);
    }

    @Override // com.airbnb.lottie.animation.content.b, com.airbnb.lottie.animation.content.f
    public final void d(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        if (this.s) {
            return;
        }
        com.airbnb.lottie.animation.keyframe.f fVar = this.t;
        int iM = fVar.m(fVar.b(), fVar.d());
        com.airbnb.lottie.animation.a aVar = this.f13977i;
        aVar.setColor(iM);
        com.airbnb.lottie.animation.keyframe.r rVar = this.u;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        super.d(canvas, matrix, i2, bVar);
    }

    @Override // com.airbnb.lottie.animation.content.b, com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        super.f(jVar, obj);
        PointF pointF = b0.f14127a;
        com.airbnb.lottie.animation.keyframe.f fVar = this.t;
        if (obj == 2) {
            fVar.k(jVar);
            return;
        }
        if (obj == b0.I) {
            com.airbnb.lottie.animation.keyframe.r rVar = this.u;
            com.airbnb.lottie.model.layer.b bVar = this.q;
            if (rVar != null) {
                bVar.o(rVar);
            }
            if (jVar == null) {
                this.u = null;
                return;
            }
            com.airbnb.lottie.animation.keyframe.r rVar2 = new com.airbnb.lottie.animation.keyframe.r(jVar, null);
            this.u = rVar2;
            rVar2.a(this);
            bVar.h(fVar);
        }
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final String getName() {
        return this.r;
    }
}
