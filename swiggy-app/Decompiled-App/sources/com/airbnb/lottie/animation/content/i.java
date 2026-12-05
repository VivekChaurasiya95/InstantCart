package com.airbnb.lottie.animation.content;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements f, com.airbnb.lottie.animation.keyframe.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14012a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.model.layer.b f14013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.collection.u f14014d = new androidx.collection.u((Object) null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.u f14015e = new androidx.collection.u((Object) null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f14016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.airbnb.lottie.animation.a f14017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f14018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f14019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final GradientType f14020j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.i f14021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.f f14022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.i f14023m;
    public final com.airbnb.lottie.animation.keyframe.i n;
    public com.airbnb.lottie.animation.keyframe.r o;
    public com.airbnb.lottie.animation.keyframe.r p;
    public final x q;
    public final int r;
    public com.airbnb.lottie.animation.keyframe.e s;
    public float t;

    public i(x xVar, com.airbnb.lottie.j jVar, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.d dVar) {
        Path path = new Path();
        this.f14016f = path;
        this.f14017g = new com.airbnb.lottie.animation.a(1, 0);
        this.f14018h = new RectF();
        this.f14019i = new ArrayList();
        this.t = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f14013c = bVar;
        this.f14012a = dVar.f14357g;
        this.b = dVar.f14358h;
        this.q = xVar;
        this.f14020j = dVar.f14352a;
        path.setFillType(dVar.b);
        this.r = (int) (jVar.b() / 32.0f);
        com.airbnb.lottie.animation.keyframe.e eVarC = dVar.f14353c.c();
        this.f14021k = (com.airbnb.lottie.animation.keyframe.i) eVarC;
        eVarC.a(this);
        bVar.h(eVarC);
        com.airbnb.lottie.animation.keyframe.e eVarC2 = dVar.f14354d.c();
        this.f14022l = (com.airbnb.lottie.animation.keyframe.f) eVarC2;
        eVarC2.a(this);
        bVar.h(eVarC2);
        com.airbnb.lottie.animation.keyframe.e eVarC3 = dVar.f14355e.c();
        this.f14023m = (com.airbnb.lottie.animation.keyframe.i) eVarC3;
        eVarC3.a(this);
        bVar.h(eVarC3);
        com.airbnb.lottie.animation.keyframe.e eVarC4 = dVar.f14356f.c();
        this.n = (com.airbnb.lottie.animation.keyframe.i) eVarC4;
        eVarC4.a(this);
        bVar.h(eVarC4);
        if (bVar.l() != null) {
            com.airbnb.lottie.animation.keyframe.h hVarC = ((com.airbnb.lottie.model.animatable.b) bVar.l().b).c();
            this.s = hVarC;
            hVarC.a(this);
            bVar.h(this.s);
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        this.q.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final void b(List list, List list2) {
        for (int i2 = 0; i2 < list2.size(); i2++) {
            d dVar = (d) list2.get(i2);
            if (dVar instanceof o) {
                this.f14019i.add((o) dVar);
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.f
    public final void d(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        float[] fArr;
        int[] iArr;
        Shader linearGradient;
        int[] iArr2;
        if (this.b) {
            return;
        }
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        Path path = this.f14016f;
        path.reset();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f14019i;
            if (i3 >= arrayList.size()) {
                break;
            }
            path.addPath(((o) arrayList.get(i3)).c(), matrix);
            i3++;
        }
        path.computeBounds(this.f14018h, false);
        GradientType gradientType = this.f14020j;
        GradientType gradientType2 = GradientType.LINEAR;
        com.airbnb.lottie.animation.keyframe.i iVar = this.f14021k;
        com.airbnb.lottie.animation.keyframe.i iVar2 = this.n;
        com.airbnb.lottie.animation.keyframe.i iVar3 = this.f14023m;
        if (gradientType == gradientType2) {
            long jI = i();
            androidx.collection.u uVar = this.f14014d;
            linearGradient = (LinearGradient) uVar.b(jI);
            if (linearGradient == null) {
                PointF pointF = (PointF) iVar3.f();
                PointF pointF2 = (PointF) iVar2.f();
                com.airbnb.lottie.model.content.c cVar = (com.airbnb.lottie.model.content.c) iVar.f();
                int[] iArrH = h(cVar.b);
                float[] fArr2 = cVar.f14351a;
                if (iArrH.length < 2) {
                    int[] iArr3 = {iArrH[0], iArrH[0]};
                    fArr2 = new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f};
                    iArr2 = iArr3;
                } else {
                    iArr2 = iArrH;
                }
                linearGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, iArr2, fArr2, Shader.TileMode.CLAMP);
                uVar.f(jI, linearGradient);
            }
        } else {
            long jI2 = i();
            androidx.collection.u uVar2 = this.f14015e;
            RadialGradient radialGradient = (RadialGradient) uVar2.b(jI2);
            if (radialGradient != null) {
                linearGradient = radialGradient;
            } else {
                PointF pointF3 = (PointF) iVar3.f();
                PointF pointF4 = (PointF) iVar2.f();
                com.airbnb.lottie.model.content.c cVar2 = (com.airbnb.lottie.model.content.c) iVar.f();
                int[] iArrH2 = h(cVar2.b);
                float[] fArr3 = cVar2.f14351a;
                if (iArrH2.length < 2) {
                    iArr = new int[]{iArrH2[0], iArrH2[0]};
                    fArr = new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f};
                } else {
                    fArr = fArr3;
                    iArr = iArrH2;
                }
                float f2 = pointF3.x;
                float f3 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f2, pointF4.y - f3);
                if (fHypot <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fHypot = 0.001f;
                }
                RadialGradient radialGradient2 = new RadialGradient(f2, f3, fHypot, iArr, fArr, Shader.TileMode.CLAMP);
                uVar2.f(jI2, radialGradient2);
                linearGradient = radialGradient2;
            }
        }
        linearGradient.setLocalMatrix(matrix);
        com.airbnb.lottie.animation.a aVar = this.f14017g;
        aVar.setShader(linearGradient);
        com.airbnb.lottie.animation.keyframe.r rVar = this.o;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        com.airbnb.lottie.animation.keyframe.e eVar = this.s;
        if (eVar != null) {
            float fFloatValue = ((Float) eVar.f()).floatValue();
            if (fFloatValue == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue != this.t) {
                aVar.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = fFloatValue;
        }
        float fIntValue = ((Integer) this.f14022l.f()).intValue() / 100.0f;
        aVar.setAlpha(com.airbnb.lottie.utils.h.c((int) (i2 * fIntValue)));
        if (bVar != null) {
            bVar.a((int) (fIntValue * 255.0f), aVar);
        }
        canvas.drawPath(path, aVar);
        AsyncUpdates asyncUpdates2 = com.airbnb.lottie.d.f14273a;
    }

    @Override // com.airbnb.lottie.model.f
    public final void e(com.airbnb.lottie.model.e eVar, int i2, ArrayList arrayList, com.airbnb.lottie.model.e eVar2) {
        com.airbnb.lottie.utils.h.g(eVar, i2, arrayList, eVar2, this);
    }

    @Override // com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        PointF pointF = b0.f14127a;
        if (obj == 4) {
            this.f14022l.k(jVar);
            return;
        }
        ColorFilter colorFilter = b0.I;
        com.airbnb.lottie.model.layer.b bVar = this.f14013c;
        if (obj == colorFilter) {
            com.airbnb.lottie.animation.keyframe.r rVar = this.o;
            if (rVar != null) {
                bVar.o(rVar);
            }
            if (jVar == null) {
                this.o = null;
                return;
            }
            com.airbnb.lottie.animation.keyframe.r rVar2 = new com.airbnb.lottie.animation.keyframe.r(jVar, null);
            this.o = rVar2;
            rVar2.a(this);
            bVar.h(this.o);
            return;
        }
        if (obj != b0.J) {
            if (obj == b0.f14130e) {
                com.airbnb.lottie.animation.keyframe.e eVar = this.s;
                if (eVar != null) {
                    eVar.k(jVar);
                    return;
                }
                com.airbnb.lottie.animation.keyframe.r rVar3 = new com.airbnb.lottie.animation.keyframe.r(jVar, null);
                this.s = rVar3;
                rVar3.a(this);
                bVar.h(this.s);
                return;
            }
            return;
        }
        com.airbnb.lottie.animation.keyframe.r rVar4 = this.p;
        if (rVar4 != null) {
            bVar.o(rVar4);
        }
        if (jVar == null) {
            this.p = null;
            return;
        }
        this.f14014d.a();
        this.f14015e.a();
        com.airbnb.lottie.animation.keyframe.r rVar5 = new com.airbnb.lottie.animation.keyframe.r(jVar, null);
        this.p = rVar5;
        rVar5.a(this);
        bVar.h(this.p);
    }

    @Override // com.airbnb.lottie.animation.content.f
    public final void g(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f14016f;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f14019i;
            if (i2 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((o) arrayList.get(i2)).c(), matrix);
                i2++;
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final String getName() {
        return this.f14012a;
    }

    public final int[] h(int[] iArr) {
        com.airbnb.lottie.animation.keyframe.r rVar = this.p;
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
        float f2 = this.f14023m.f14080d;
        float f3 = this.r;
        int iRound = Math.round(f2 * f3);
        int iRound2 = Math.round(this.n.f14080d * f3);
        int iRound3 = Math.round(this.f14021k.f14080d * f3);
        int i2 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i2 = i2 * 31 * iRound2;
        }
        return iRound3 != 0 ? i2 * 31 * iRound3 : i2;
    }
}
