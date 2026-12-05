package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends b {
    public com.airbnb.lottie.animation.keyframe.r A;
    public final String q;
    public final boolean r;
    public final androidx.collection.u s;
    public final androidx.collection.u t;
    public final RectF u;
    public final GradientType v;
    public final int w;
    public final com.airbnb.lottie.animation.keyframe.i x;
    public final com.airbnb.lottie.animation.keyframe.i y;
    public final com.airbnb.lottie.animation.keyframe.i z;

    public j(x xVar, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.e eVar) {
        super(xVar, bVar, eVar.f14365h.toPaintCap(), eVar.f14366i.toPaintJoin(), eVar.f14367j, eVar.f14361d, eVar.f14364g, eVar.f14368k, eVar.f14369l);
        this.s = new androidx.collection.u((Object) null);
        this.t = new androidx.collection.u((Object) null);
        this.u = new RectF();
        this.q = eVar.f14359a;
        this.v = eVar.b;
        this.r = eVar.f14370m;
        this.w = (int) (xVar.f14594a.b() / 32.0f);
        com.airbnb.lottie.animation.keyframe.e eVarC = eVar.f14360c.c();
        this.x = (com.airbnb.lottie.animation.keyframe.i) eVarC;
        eVarC.a(this);
        bVar.h(eVarC);
        com.airbnb.lottie.animation.keyframe.e eVarC2 = eVar.f14362e.c();
        this.y = (com.airbnb.lottie.animation.keyframe.i) eVarC2;
        eVarC2.a(this);
        bVar.h(eVarC2);
        com.airbnb.lottie.animation.keyframe.e eVarC3 = eVar.f14363f.c();
        this.z = (com.airbnb.lottie.animation.keyframe.i) eVarC3;
        eVarC3.a(this);
        bVar.h(eVarC3);
    }

    @Override // com.airbnb.lottie.animation.content.b, com.airbnb.lottie.animation.content.f
    public final void d(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        Shader shader;
        Shader radialGradient;
        if (this.r) {
            return;
        }
        g(this.u, matrix, false);
        GradientType gradientType = this.v;
        GradientType gradientType2 = GradientType.LINEAR;
        com.airbnb.lottie.animation.keyframe.i iVar = this.x;
        com.airbnb.lottie.animation.keyframe.i iVar2 = this.z;
        com.airbnb.lottie.animation.keyframe.i iVar3 = this.y;
        if (gradientType == gradientType2) {
            long jI = i();
            androidx.collection.u uVar = this.s;
            shader = (LinearGradient) uVar.b(jI);
            if (shader == null) {
                PointF pointF = (PointF) iVar3.f();
                PointF pointF2 = (PointF) iVar2.f();
                com.airbnb.lottie.model.content.c cVar = (com.airbnb.lottie.model.content.c) iVar.f();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, h(cVar.b), cVar.f14351a, Shader.TileMode.CLAMP);
                uVar.f(jI, radialGradient);
                shader = radialGradient;
            }
        } else {
            long jI2 = i();
            androidx.collection.u uVar2 = this.t;
            shader = (RadialGradient) uVar2.b(jI2);
            if (shader == null) {
                PointF pointF3 = (PointF) iVar3.f();
                PointF pointF4 = (PointF) iVar2.f();
                com.airbnb.lottie.model.content.c cVar2 = (com.airbnb.lottie.model.content.c) iVar.f();
                int[] iArrH = h(cVar2.b);
                float[] fArr = cVar2.f14351a;
                float f2 = pointF3.x;
                float f3 = pointF3.y;
                radialGradient = new RadialGradient(f2, f3, (float) Math.hypot(pointF4.x - f2, pointF4.y - f3), iArrH, fArr, Shader.TileMode.CLAMP);
                uVar2.f(jI2, radialGradient);
                shader = radialGradient;
            }
        }
        this.f13977i.setShader(shader);
        super.d(canvas, matrix, i2, bVar);
    }

    @Override // com.airbnb.lottie.animation.content.b, com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        super.f(jVar, obj);
        if (obj == b0.J) {
            com.airbnb.lottie.animation.keyframe.r rVar = this.A;
            com.airbnb.lottie.model.layer.b bVar = this.f13974f;
            if (rVar != null) {
                bVar.o(rVar);
            }
            if (jVar == null) {
                this.A = null;
                return;
            }
            com.airbnb.lottie.animation.keyframe.r rVar2 = new com.airbnb.lottie.animation.keyframe.r(jVar, null);
            this.A = rVar2;
            rVar2.a(this);
            bVar.h(this.A);
        }
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final String getName() {
        return this.q;
    }

    public final int[] h(int[] iArr) {
        com.airbnb.lottie.animation.keyframe.r rVar = this.A;
        if (rVar != null) {
            Integer[] numArr = (Integer[]) rVar.f();
            int i2 = 0;
            if (iArr.length == numArr.length) {
                while (i2 < iArr.length) {
                    iArr[i2] = numArr[i2].intValue();
                    i2++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i2 < numArr.length) {
                    iArr[i2] = numArr[i2].intValue();
                    i2++;
                }
            }
        }
        return iArr;
    }

    public final int i() {
        float f2 = this.y.f14080d;
        float f3 = this.w;
        int iRound = Math.round(f2 * f3);
        int iRound2 = Math.round(this.z.f14080d * f3);
        int iRound3 = Math.round(this.x.f14080d * f3);
        int i2 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i2 = i2 * 31 * iRound2;
        }
        return iRound3 != 0 ? i2 * 31 * iRound3 : i2;
    }
}
