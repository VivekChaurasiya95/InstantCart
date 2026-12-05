package com.airbnb.lottie.animation.content;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements com.airbnb.lottie.animation.keyframe.a, l, f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f13973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.model.layer.b f13974f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f13976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.airbnb.lottie.animation.a f13977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.h f13978j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.f f13979k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f13980l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.h f13981m;
    public com.airbnb.lottie.animation.keyframe.r n;
    public com.airbnb.lottie.animation.keyframe.e o;
    public float p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f13970a = new PathMeasure();
    public final Path b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f13971c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f13972d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f13975g = new ArrayList();

    public b(x xVar, com.airbnb.lottie.model.layer.b bVar, Paint.Cap cap, Paint.Join join, float f2, com.airbnb.lottie.model.animatable.a aVar, com.airbnb.lottie.model.animatable.b bVar2, ArrayList arrayList, com.airbnb.lottie.model.animatable.b bVar3) {
        com.airbnb.lottie.animation.a aVar2 = new com.airbnb.lottie.animation.a(1, 0);
        this.f13977i = aVar2;
        this.p = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f13973e = xVar;
        this.f13974f = bVar;
        aVar2.setStyle(Paint.Style.STROKE);
        aVar2.setStrokeCap(cap);
        aVar2.setStrokeJoin(join);
        aVar2.setStrokeMiter(f2);
        this.f13979k = (com.airbnb.lottie.animation.keyframe.f) aVar.c();
        this.f13978j = bVar2.c();
        if (bVar3 == null) {
            this.f13981m = null;
        } else {
            this.f13981m = bVar3.c();
        }
        this.f13980l = new ArrayList(arrayList.size());
        this.f13976h = new float[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            this.f13980l.add(((com.airbnb.lottie.model.animatable.b) arrayList.get(i2)).c());
        }
        bVar.h(this.f13979k);
        bVar.h(this.f13978j);
        for (int i3 = 0; i3 < this.f13980l.size(); i3++) {
            bVar.h((com.airbnb.lottie.animation.keyframe.e) this.f13980l.get(i3));
        }
        com.airbnb.lottie.animation.keyframe.h hVar = this.f13981m;
        if (hVar != null) {
            bVar.h(hVar);
        }
        this.f13979k.a(this);
        this.f13978j.a(this);
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ((com.airbnb.lottie.animation.keyframe.e) this.f13980l.get(i4)).a(this);
        }
        com.airbnb.lottie.animation.keyframe.h hVar2 = this.f13981m;
        if (hVar2 != null) {
            hVar2.a(this);
        }
        if (bVar.l() != null) {
            com.airbnb.lottie.animation.keyframe.h hVarC = ((com.airbnb.lottie.model.animatable.b) bVar.l().b).c();
            this.o = hVarC;
            hVarC.a(this);
            bVar.h(this.o);
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        this.f13973e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065 A[SYNTHETIC] */
    @Override // com.airbnb.lottie.animation.content.d
    public final void b(List list, List list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        a aVar = null;
        w wVar = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            d dVar = (d) arrayList2.get(size);
            if (dVar instanceof w) {
                w wVar2 = (w) dVar;
                if (wVar2.f14070c == ShapeTrimPath$Type.INDIVIDUALLY) {
                    wVar = wVar2;
                }
            }
        }
        if (wVar != null) {
            wVar.e(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f13975g;
            if (size2 < 0) {
                break;
            }
            d dVar2 = (d) list2.get(size2);
            if (dVar2 instanceof w) {
                w wVar3 = (w) dVar2;
                if (wVar3.f14070c == ShapeTrimPath$Type.INDIVIDUALLY) {
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                    a aVar2 = new a(wVar3);
                    wVar3.e(this);
                    aVar = aVar2;
                } else if (!(dVar2 instanceof o)) {
                    if (aVar == null) {
                        aVar = new a(wVar);
                    }
                    aVar.f13969a.add((o) dVar2);
                }
            } else if (!(dVar2 instanceof o)) {
                if (aVar == null) {
                    aVar = new a(wVar);
                }
                aVar.f13969a.add((o) dVar2);
            }
        }
        if (aVar != null) {
            arrayList.add(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01fa  */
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
    public void d(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        int i3;
        float f2;
        MaskFilter maskFilter;
        float[] fArr;
        b bVar2 = this;
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        float[] fArr2 = (float[]) com.airbnb.lottie.utils.k.f14572e.get();
        boolean z = false;
        fArr2[0] = 0.0f;
        int i4 = 1;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            return;
        }
        float f3 = 100.0f;
        float fIntValue = ((Integer) bVar2.f13979k.f()).intValue() / 100.0f;
        int iC = com.airbnb.lottie.utils.h.c((int) (i2 * fIntValue));
        com.airbnb.lottie.animation.a aVar = bVar2.f13977i;
        aVar.setAlpha(iC);
        aVar.setStrokeWidth(bVar2.f13978j.m());
        if (aVar.getStrokeWidth() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        ArrayList arrayList = bVar2.f13980l;
        if (!arrayList.isEmpty()) {
            int i5 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = bVar2.f13976h;
                if (i5 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((com.airbnb.lottie.animation.keyframe.e) arrayList.get(i5)).f()).floatValue();
                fArr[i5] = fFloatValue;
                if (i5 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i5] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i5] = 0.1f;
                }
                i5++;
            }
            com.airbnb.lottie.animation.keyframe.h hVar = bVar2.f13981m;
            aVar.setPathEffect(new DashPathEffect(fArr, hVar == null ? 0.0f : ((Float) hVar.f()).floatValue()));
            AsyncUpdates asyncUpdates2 = com.airbnb.lottie.d.f14273a;
        }
        com.airbnb.lottie.animation.keyframe.r rVar = bVar2.n;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        com.airbnb.lottie.animation.keyframe.e eVar = bVar2.o;
        if (eVar != null) {
            float fFloatValue2 = ((Float) eVar.f()).floatValue();
            if (fFloatValue2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue2 != bVar2.p) {
                com.airbnb.lottie.model.layer.b bVar3 = bVar2.f13974f;
                if (bVar3.A == fFloatValue2) {
                    maskFilter = bVar3.B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    bVar3.B = blurMaskFilter;
                    bVar3.A = fFloatValue2;
                    maskFilter = blurMaskFilter;
                }
                aVar.setMaskFilter(maskFilter);
            }
            bVar2.p = fFloatValue2;
        }
        if (bVar != null) {
            bVar.a((int) (fIntValue * 255.0f), aVar);
        }
        canvas.save();
        canvas.concat(matrix);
        int i6 = 0;
        while (true) {
            ArrayList arrayList2 = bVar2.f13975g;
            if (i6 >= arrayList2.size()) {
                canvas.restore();
                AsyncUpdates asyncUpdates3 = com.airbnb.lottie.d.f14273a;
                return;
            }
            a aVar2 = (a) arrayList2.get(i6);
            w wVar = aVar2.b;
            ArrayList arrayList3 = aVar2.f13969a;
            Path path = bVar2.b;
            if (wVar != null) {
                AsyncUpdates asyncUpdates4 = com.airbnb.lottie.d.f14273a;
                if (wVar == null) {
                    i3 = i4;
                } else {
                    path.reset();
                    for (int size2 = arrayList3.size() - i4; size2 >= 0; size2--) {
                        path.addPath(((o) arrayList3.get(size2)).c());
                    }
                    float fFloatValue3 = ((Float) wVar.f14071d.f()).floatValue() / f3;
                    float fFloatValue4 = ((Float) wVar.f14072e.f()).floatValue() / f3;
                    float fFloatValue5 = ((Float) wVar.f14073f.f()).floatValue() / 360.0f;
                    if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                        PathMeasure pathMeasure = bVar2.f13970a;
                        pathMeasure.setPath(path, z);
                        float length = pathMeasure.getLength();
                        while (pathMeasure.nextContour()) {
                            length += pathMeasure.getLength();
                        }
                        float f4 = fFloatValue5 * length;
                        float f5 = (fFloatValue3 * length) + f4;
                        float fMin = Math.min((fFloatValue4 * length) + f4, (f5 + length) - 1.0f);
                        int size3 = arrayList3.size() - i4;
                        float f6 = 0.0f;
                        while (size3 >= 0) {
                            int i7 = i4;
                            Path pathC = ((o) arrayList3.get(size3)).c();
                            Path path2 = bVar2.f13971c;
                            path2.set(pathC);
                            pathMeasure.setPath(path2, z);
                            float length2 = pathMeasure.getLength();
                            if (fMin > length) {
                                float f7 = fMin - length;
                                if (f7 >= f6 + length2 || f6 >= f7) {
                                    f2 = f6 + length2;
                                    if (f2 < f5 && f6 <= fMin) {
                                        if (f2 > fMin || f5 >= f6) {
                                            com.airbnb.lottie.utils.k.a(path2, f5 < f6 ? 0.0f : (f5 - f6) / length2, fMin > f2 ? 1.0f : (fMin - f6) / length2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                            canvas.drawPath(path2, aVar);
                                        } else {
                                            canvas.drawPath(path2, aVar);
                                        }
                                    }
                                } else {
                                    com.airbnb.lottie.utils.k.a(path2, f5 > length ? (f5 - length) / length2 : 0.0f, Math.min(f7 / length2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    canvas.drawPath(path2, aVar);
                                }
                            } else {
                                f2 = f6 + length2;
                                if (f2 < f5) {
                                }
                            }
                            f6 += length2;
                            size3--;
                            bVar2 = this;
                            i4 = i7;
                            z = false;
                        }
                        i3 = i4;
                        AsyncUpdates asyncUpdates5 = com.airbnb.lottie.d.f14273a;
                    } else {
                        canvas.drawPath(path, aVar);
                        AsyncUpdates asyncUpdates6 = com.airbnb.lottie.d.f14273a;
                        i3 = i4;
                    }
                }
            } else {
                i3 = i4;
                AsyncUpdates asyncUpdates7 = com.airbnb.lottie.d.f14273a;
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((o) arrayList3.get(size4)).c());
                }
                AsyncUpdates asyncUpdates8 = com.airbnb.lottie.d.f14273a;
                canvas.drawPath(path, aVar);
            }
            i6++;
            bVar2 = this;
            i4 = i3;
            z = false;
            f3 = 100.0f;
        }
    }

    @Override // com.airbnb.lottie.model.f
    public final void e(com.airbnb.lottie.model.e eVar, int i2, ArrayList arrayList, com.airbnb.lottie.model.e eVar2) {
        com.airbnb.lottie.utils.h.g(eVar, i2, arrayList, eVar2, this);
    }

    @Override // com.airbnb.lottie.model.f
    public void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        PointF pointF = b0.f14127a;
        if (obj == 4) {
            this.f13979k.k(jVar);
            return;
        }
        if (obj == b0.q) {
            this.f13978j.k(jVar);
            return;
        }
        ColorFilter colorFilter = b0.I;
        com.airbnb.lottie.model.layer.b bVar = this.f13974f;
        if (obj == colorFilter) {
            com.airbnb.lottie.animation.keyframe.r rVar = this.n;
            if (rVar != null) {
                bVar.o(rVar);
            }
            if (jVar == null) {
                this.n = null;
                return;
            }
            com.airbnb.lottie.animation.keyframe.r rVar2 = new com.airbnb.lottie.animation.keyframe.r(jVar, null);
            this.n = rVar2;
            rVar2.a(this);
            bVar.h(this.n);
            return;
        }
        if (obj == b0.f14130e) {
            com.airbnb.lottie.animation.keyframe.e eVar = this.o;
            if (eVar != null) {
                eVar.k(jVar);
                return;
            }
            com.airbnb.lottie.animation.keyframe.r rVar3 = new com.airbnb.lottie.animation.keyframe.r(jVar, null);
            this.o = rVar3;
            rVar3.a(this);
            bVar.h(this.o);
        }
    }

    @Override // com.airbnb.lottie.animation.content.f
    public final void g(RectF rectF, Matrix matrix, boolean z) {
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        Path path = this.b;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f13975g;
            if (i2 >= arrayList.size()) {
                RectF rectF2 = this.f13972d;
                path.computeBounds(rectF2, false);
                float fM = this.f13978j.m() / 2.0f;
                rectF2.set(rectF2.left - fM, rectF2.top - fM, rectF2.right + fM, rectF2.bottom + fM);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                AsyncUpdates asyncUpdates2 = com.airbnb.lottie.d.f14273a;
                return;
            }
            a aVar = (a) arrayList.get(i2);
            for (int i3 = 0; i3 < aVar.f13969a.size(); i3++) {
                path.addPath(((o) aVar.f13969a.get(i3)).c(), matrix);
            }
            i2++;
        }
    }
}
