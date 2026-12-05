package com.airbnb.lottie.animation.content;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements f, com.airbnb.lottie.animation.keyframe.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f14001a;
    public final com.airbnb.lottie.animation.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.model.layer.b f14002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f14005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.f f14006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.f f14007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.airbnb.lottie.animation.keyframe.r f14008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final x f14009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.lottie.animation.keyframe.e f14010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f14011l;

    public h(x xVar, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.m mVar) {
        Path path = new Path();
        this.f14001a = path;
        this.b = new com.airbnb.lottie.animation.a(1, 0);
        this.f14005f = new ArrayList();
        this.f14002c = bVar;
        String str = mVar.f14395c;
        com.airbnb.lottie.model.animatable.a aVar = mVar.f14397e;
        com.airbnb.lottie.model.animatable.a aVar2 = mVar.f14396d;
        this.f14003d = str;
        this.f14004e = mVar.f14398f;
        this.f14009j = xVar;
        if (bVar.l() != null) {
            com.airbnb.lottie.animation.keyframe.h hVarC = ((com.airbnb.lottie.model.animatable.b) bVar.l().b).c();
            this.f14010k = hVarC;
            hVarC.a(this);
            bVar.h(this.f14010k);
        }
        if (aVar2 == null) {
            this.f14006g = null;
            this.f14007h = null;
            return;
        }
        path.setFillType(mVar.b);
        com.airbnb.lottie.animation.keyframe.e eVarC = aVar2.c();
        this.f14006g = (com.airbnb.lottie.animation.keyframe.f) eVarC;
        eVarC.a(this);
        bVar.h(eVarC);
        com.airbnb.lottie.animation.keyframe.e eVarC2 = aVar.c();
        this.f14007h = (com.airbnb.lottie.animation.keyframe.f) eVarC2;
        eVarC2.a(this);
        bVar.h(eVarC2);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        this.f14009j.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final void b(List list, List list2) {
        for (int i2 = 0; i2 < list2.size(); i2++) {
            d dVar = (d) list2.get(i2);
            if (dVar instanceof o) {
                this.f14005f.add((o) dVar);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.airbnb.lottie.animation.content.f
    public final void d(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        MaskFilter maskFilter;
        if (this.f14004e) {
            return;
        }
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        com.airbnb.lottie.animation.keyframe.f fVar = this.f14006g;
        int iM = fVar.m(fVar.b(), fVar.d());
        float fIntValue = ((Integer) this.f14007h.f()).intValue() / 100.0f;
        int iC = (com.airbnb.lottie.utils.h.c((int) (i2 * fIntValue)) << 24) | (iM & 16777215);
        com.airbnb.lottie.animation.a aVar = this.b;
        aVar.setColor(iC);
        com.airbnb.lottie.animation.keyframe.r rVar = this.f14008i;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        com.airbnb.lottie.animation.keyframe.e eVar = this.f14010k;
        if (eVar != null) {
            float fFloatValue = ((Float) eVar.f()).floatValue();
            if (fFloatValue == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue != this.f14011l) {
                com.airbnb.lottie.model.layer.b bVar2 = this.f14002c;
                if (bVar2.A == fFloatValue) {
                    maskFilter = bVar2.B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    bVar2.B = blurMaskFilter;
                    bVar2.A = fFloatValue;
                    maskFilter = blurMaskFilter;
                }
                aVar.setMaskFilter(maskFilter);
            }
            this.f14011l = fFloatValue;
        }
        if (bVar != null) {
            bVar.a((int) (fIntValue * 255.0f), aVar);
        } else {
            aVar.clearShadowLayer();
        }
        Path path = this.f14001a;
        path.reset();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f14005f;
            if (i3 >= arrayList.size()) {
                canvas.drawPath(path, aVar);
                AsyncUpdates asyncUpdates2 = com.airbnb.lottie.d.f14273a;
                return;
            } else {
                path.addPath(((o) arrayList.get(i3)).c(), matrix);
                i3++;
            }
        }
    }

    @Override // com.airbnb.lottie.model.f
    public final void e(com.airbnb.lottie.model.e eVar, int i2, ArrayList arrayList, com.airbnb.lottie.model.e eVar2) {
        com.airbnb.lottie.utils.h.g(eVar, i2, arrayList, eVar2, this);
    }

    @Override // com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        PointF pointF = b0.f14127a;
        if (obj == 1) {
            this.f14006g.k(jVar);
            return;
        }
        if (obj == 4) {
            this.f14007h.k(jVar);
            return;
        }
        ColorFilter colorFilter = b0.I;
        com.airbnb.lottie.model.layer.b bVar = this.f14002c;
        if (obj == colorFilter) {
            com.airbnb.lottie.animation.keyframe.r rVar = this.f14008i;
            if (rVar != null) {
                bVar.o(rVar);
            }
            if (jVar == null) {
                this.f14008i = null;
                return;
            }
            com.airbnb.lottie.animation.keyframe.r rVar2 = new com.airbnb.lottie.animation.keyframe.r(jVar, null);
            this.f14008i = rVar2;
            rVar2.a(this);
            bVar.h(this.f14008i);
            return;
        }
        if (obj == b0.f14130e) {
            com.airbnb.lottie.animation.keyframe.e eVar = this.f14010k;
            if (eVar != null) {
                eVar.k(jVar);
                return;
            }
            com.airbnb.lottie.animation.keyframe.r rVar3 = new com.airbnb.lottie.animation.keyframe.r(jVar, null);
            this.f14010k = rVar3;
            rVar3.a(this);
            bVar.h(this.f14010k);
        }
    }

    @Override // com.airbnb.lottie.animation.content.f
    public final void g(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f14001a;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f14005f;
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
        return this.f14003d;
    }
}
