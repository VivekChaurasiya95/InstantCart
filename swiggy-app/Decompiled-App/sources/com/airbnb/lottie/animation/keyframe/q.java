package com.airbnb.lottie.animation.keyframe;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.b0;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public final Matrix b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f14115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f14116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f14117e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f14124l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f14125m;
    public e n;
    public e o;
    public e p;
    public h q;
    public h r;
    public h s;
    public h t;
    public h u;
    public e v;
    public e w;
    public final boolean x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f14114a = new Matrix();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f14118f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14119g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14120h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f14121i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f14122j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14123k = true;

    public q(com.airbnb.lottie.model.animatable.e eVar) {
        com.airbnb.lottie.model.animatable.c cVar = eVar.f14320a;
        this.f14124l = cVar == null ? null : cVar.c();
        com.airbnb.lottie.model.animatable.f fVar = eVar.b;
        this.f14125m = fVar == null ? null : fVar.c();
        com.airbnb.lottie.model.animatable.a aVar = eVar.f14321c;
        this.n = aVar == null ? null : aVar.c();
        com.airbnb.lottie.model.animatable.b bVar = eVar.f14322d;
        this.o = bVar == null ? null : bVar.c();
        com.airbnb.lottie.model.animatable.b bVar2 = eVar.f14324f;
        this.q = bVar2 == null ? null : bVar2.c();
        this.x = eVar.f14331m;
        com.airbnb.lottie.model.animatable.b bVar3 = eVar.f14326h;
        this.s = bVar3 == null ? null : bVar3.c();
        com.airbnb.lottie.model.animatable.b bVar4 = eVar.f14327i;
        this.t = bVar4 == null ? null : bVar4.c();
        com.airbnb.lottie.model.animatable.b bVar5 = eVar.f14328j;
        this.u = bVar5 == null ? null : bVar5.c();
        if (this.q != null) {
            this.b = new Matrix();
            this.f14115c = new Matrix();
            this.f14116d = new Matrix();
            this.f14117e = new float[9];
        } else {
            this.b = null;
            this.f14115c = null;
            this.f14116d = null;
            this.f14117e = null;
        }
        com.airbnb.lottie.model.animatable.b bVar6 = eVar.f14325g;
        this.r = bVar6 == null ? null : bVar6.c();
        com.airbnb.lottie.model.animatable.a aVar2 = eVar.f14323e;
        if (aVar2 != null) {
            this.p = aVar2.c();
        }
        com.airbnb.lottie.model.animatable.b bVar7 = eVar.f14329k;
        if (bVar7 != null) {
            this.v = bVar7.c();
        } else {
            this.v = null;
        }
        com.airbnb.lottie.model.animatable.b bVar8 = eVar.f14330l;
        if (bVar8 != null) {
            this.w = bVar8.c();
        } else {
            this.w = null;
        }
    }

    public final void a(com.airbnb.lottie.model.layer.b bVar) {
        bVar.h(this.p);
        bVar.h(this.v);
        bVar.h(this.w);
        bVar.h(this.f14124l);
        bVar.h(this.f14125m);
        bVar.h(this.n);
        bVar.h(this.o);
        bVar.h(this.q);
        bVar.h(this.r);
        bVar.h(this.s);
        bVar.h(this.t);
        bVar.h(this.u);
    }

    public final void b(a aVar) {
        e eVar = this.p;
        if (eVar != null) {
            eVar.a(aVar);
        }
        e eVar2 = this.v;
        if (eVar2 != null) {
            eVar2.a(aVar);
        }
        e eVar3 = this.w;
        if (eVar3 != null) {
            eVar3.a(aVar);
        }
        e eVar4 = this.f14124l;
        if (eVar4 != null) {
            eVar4.a(aVar);
        }
        e eVar5 = this.f14125m;
        if (eVar5 != null) {
            eVar5.a(aVar);
        }
        e eVar6 = this.n;
        if (eVar6 != null) {
            eVar6.a(aVar);
        }
        e eVar7 = this.o;
        if (eVar7 != null) {
            eVar7.a(aVar);
        }
        h hVar = this.q;
        if (hVar != null) {
            hVar.a(aVar);
        }
        h hVar2 = this.r;
        if (hVar2 != null) {
            hVar2.a(aVar);
        }
        h hVar3 = this.s;
        if (hVar3 != null) {
            hVar3.a(aVar);
            this.s.a(new p(this, 0));
        }
        h hVar4 = this.t;
        if (hVar4 != null) {
            hVar4.a(aVar);
            this.t.a(new p(this, 1));
        }
        h hVar5 = this.u;
        if (hVar5 != null) {
            hVar5.a(aVar);
            this.u.a(new p(this, 2));
        }
    }

    public final boolean c(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (obj == b0.f14127a) {
            e eVar = this.f14124l;
            if (eVar == null) {
                this.f14124l = new r(jVar, new PointF());
                return true;
            }
            eVar.k(jVar);
            return true;
        }
        if (obj == b0.b) {
            e eVar2 = this.f14125m;
            if (eVar2 == null) {
                this.f14125m = new r(jVar, new PointF());
                return true;
            }
            eVar2.k(jVar);
            return true;
        }
        if (obj == b0.f14128c) {
            e eVar3 = this.f14125m;
            if (eVar3 instanceof n) {
                n nVar = (n) eVar3;
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = nVar.f14109m;
                nVar.f14109m = jVar;
                return true;
            }
        }
        if (obj == b0.f14129d) {
            e eVar4 = this.f14125m;
            if (eVar4 instanceof n) {
                n nVar2 = (n) eVar4;
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar3 = nVar2.n;
                nVar2.n = jVar;
                return true;
            }
        }
        if (obj == b0.f14135j) {
            e eVar5 = this.n;
            if (eVar5 == null) {
                this.n = new r(jVar, new com.airbnb.lottie.value.c());
                return true;
            }
            eVar5.k(jVar);
            return true;
        }
        if (obj == b0.f14136k) {
            e eVar6 = this.o;
            if (eVar6 == null) {
                this.o = new r(jVar, fValueOf2);
                return true;
            }
            eVar6.k(jVar);
            return true;
        }
        if (obj == 3) {
            e eVar7 = this.p;
            if (eVar7 == null) {
                this.p = new r(jVar, 100);
                return true;
            }
            eVar7.k(jVar);
            return true;
        }
        if (obj == b0.A) {
            e eVar8 = this.v;
            if (eVar8 == null) {
                this.v = new r(jVar, fValueOf);
                return true;
            }
            eVar8.k(jVar);
            return true;
        }
        if (obj == b0.B) {
            e eVar9 = this.w;
            if (eVar9 == null) {
                this.w = new r(jVar, fValueOf);
                return true;
            }
            eVar9.k(jVar);
            return true;
        }
        if (obj == b0.o) {
            if (this.q == null) {
                this.q = new h(Collections.singletonList(new com.airbnb.lottie.value.a(fValueOf2)));
            }
            this.q.k(jVar);
            return true;
        }
        if (obj == b0.p) {
            if (this.r == null) {
                this.r = new h(Collections.singletonList(new com.airbnb.lottie.value.a(fValueOf2)));
            }
            this.r.k(jVar);
            return true;
        }
        if (obj == b0.f14137l) {
            if (this.s == null) {
                this.s = new h(Collections.singletonList(new com.airbnb.lottie.value.a(fValueOf2)));
            }
            this.s.k(jVar);
            return true;
        }
        if (obj == b0.f14138m) {
            if (this.t == null) {
                this.t = new h(Collections.singletonList(new com.airbnb.lottie.value.a(fValueOf2)));
            }
            this.t.k(jVar);
            return true;
        }
        if (obj != b0.n) {
            return false;
        }
        if (this.u == null) {
            this.u = new h(Collections.singletonList(new com.airbnb.lottie.value.a(fValueOf2)));
        }
        this.u.k(jVar);
        return true;
    }

    public final void d() {
        for (int i2 = 0; i2 < 9; i2++) {
            this.f14117e[i2] = 0.0f;
        }
    }

    public final Matrix e() {
        h hVar;
        h hVar2;
        PointF pointF;
        com.airbnb.lottie.value.c cVar;
        PointF pointF2;
        Matrix matrix = this.f14114a;
        matrix.reset();
        h hVar3 = this.s;
        if ((hVar3 == null || hVar3.m() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && (((hVar = this.t) == null || hVar.m() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && ((hVar2 = this.u) == null || hVar2.m() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            e eVar = this.f14125m;
            if (eVar != null && (pointF2 = (PointF) eVar.f()) != null) {
                float f2 = pointF2.x;
                if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || pointF2.y != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    matrix.preTranslate(f2, pointF2.y);
                }
            }
            if (!this.x) {
                e eVar2 = this.o;
                if (eVar2 != null) {
                    float fFloatValue = eVar2 instanceof r ? ((Float) eVar2.f()).floatValue() : ((h) eVar2).m();
                    if (fFloatValue != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        matrix.preRotate(fFloatValue);
                    }
                }
            } else if (eVar != null) {
                float f3 = eVar.f14080d;
                PointF pointF3 = (PointF) eVar.f();
                float f4 = pointF3.x;
                float f5 = pointF3.y;
                eVar.j(1.0E-4f + f3);
                PointF pointF4 = (PointF) eVar.f();
                eVar.j(f3);
                matrix.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f5, pointF4.x - f4)));
            }
            h hVar4 = this.q;
            if (hVar4 != null) {
                h hVar5 = this.r;
                float fCos = hVar5 == null ? 0.0f : (float) Math.cos(Math.toRadians((-hVar5.m()) + 90.0f));
                h hVar6 = this.r;
                float fSin = hVar6 == null ? 1.0f : (float) Math.sin(Math.toRadians((-hVar6.m()) + 90.0f));
                float fTan = (float) Math.tan(Math.toRadians(hVar4.m()));
                d();
                float[] fArr = this.f14117e;
                fArr[0] = fCos;
                fArr[1] = fSin;
                float f6 = -fSin;
                fArr[3] = f6;
                fArr[4] = fCos;
                fArr[8] = 1.0f;
                Matrix matrix2 = this.b;
                matrix2.setValues(fArr);
                d();
                fArr[0] = 1.0f;
                fArr[3] = fTan;
                fArr[4] = 1.0f;
                fArr[8] = 1.0f;
                Matrix matrix3 = this.f14115c;
                matrix3.setValues(fArr);
                d();
                fArr[0] = fCos;
                fArr[1] = f6;
                fArr[3] = fSin;
                fArr[4] = fCos;
                fArr[8] = 1.0f;
                Matrix matrix4 = this.f14116d;
                matrix4.setValues(fArr);
                matrix3.preConcat(matrix2);
                matrix4.preConcat(matrix3);
                matrix.preConcat(matrix4);
            }
            e eVar3 = this.n;
            if (eVar3 != null && (cVar = (com.airbnb.lottie.value.c) eVar3.f()) != null) {
                float f7 = cVar.f14593a;
                if (f7 != 1.0f || cVar.b != 1.0f) {
                    matrix.preScale(f7, cVar.b);
                }
            }
            e eVar4 = this.f14124l;
            if (eVar4 != null && (pointF = (PointF) eVar4.f()) != null) {
                float f8 = pointF.x;
                if (f8 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || pointF.y != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    matrix.preTranslate(-f8, -pointF.y);
                }
            }
        } else {
            h hVar7 = this.s;
            float fM = hVar7 != null ? hVar7.m() : 0.0f;
            h hVar8 = this.t;
            float fM2 = hVar8 != null ? hVar8.m() : 0.0f;
            h hVar9 = this.u;
            float fM3 = hVar9 != null ? hVar9.m() : 0.0f;
            if (this.f14123k || fM != this.f14118f || fM2 != this.f14119g || fM3 != this.f14120h) {
                this.f14118f = fM;
                this.f14119g = fM2;
                this.f14120h = fM3;
                if (fM != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    this.f14121i = (float) Math.cos(Math.toRadians(fM));
                } else {
                    this.f14121i = 1.0f;
                }
                if (fM2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    this.f14122j = (float) Math.cos(Math.toRadians(fM2));
                } else {
                    this.f14122j = 1.0f;
                }
                this.f14123k = false;
            }
            e eVar5 = this.f14124l;
            PointF pointF5 = eVar5 == null ? null : (PointF) eVar5.f();
            e eVar6 = this.f14125m;
            PointF pointF6 = eVar6 == null ? null : (PointF) eVar6.f();
            e eVar7 = this.n;
            com.airbnb.lottie.value.c cVar2 = eVar7 != null ? (com.airbnb.lottie.value.c) eVar7.f() : null;
            float f9 = cVar2 != null ? cVar2.f14593a : 1.0f;
            float f10 = cVar2 != null ? cVar2.b : 1.0f;
            float f11 = this.f14121i;
            float f12 = this.f14122j;
            matrix.reset();
            if (pointF6 != null) {
                float f13 = pointF6.x;
                if (f13 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || pointF6.y != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    matrix.preTranslate(f13, pointF6.y);
                }
            }
            if (fM3 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                matrix.preRotate(fM3);
            }
            if (fM2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                matrix.preScale(f12, 1.0f);
            }
            if (fM != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                matrix.preScale(1.0f, f11);
            }
            if (f9 != 1.0f || f10 != 1.0f) {
                matrix.preScale(f9, f10);
            }
            if (pointF5 != null) {
                float f14 = pointF5.x;
                if (f14 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || pointF5.y != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    matrix.preTranslate(-f14, -pointF5.y);
                    return matrix;
                }
            }
        }
        return matrix;
    }

    public final Matrix f(float f2) {
        e eVar = this.f14125m;
        PointF pointF = eVar == null ? null : (PointF) eVar.f();
        e eVar2 = this.n;
        com.airbnb.lottie.value.c cVar = eVar2 == null ? null : (com.airbnb.lottie.value.c) eVar2.f();
        e eVar3 = this.f14124l;
        PointF pointF2 = eVar3 != null ? (PointF) eVar3.f() : null;
        Matrix matrix = this.f14114a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f2, pointF.y * f2);
        }
        h hVar = this.s;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fM = hVar != null ? hVar.m() * f2 : 0.0f;
        h hVar2 = this.t;
        float fM2 = hVar2 != null ? hVar2.m() * f2 : 0.0f;
        h hVar3 = this.u;
        float fM3 = hVar3 != null ? hVar3.m() * f2 : 0.0f;
        if (fM == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fM2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fM3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            e eVar4 = this.o;
            if (eVar4 != null) {
                float fFloatValue = ((Float) eVar4.f()).floatValue() * f2;
                float f4 = pointF2 == null ? 0.0f : pointF2.x;
                if (pointF2 != null) {
                    f3 = pointF2.y;
                }
                matrix.preRotate(fFloatValue, f4, f3);
            }
        } else {
            float fCos = fM != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? (float) Math.cos(Math.toRadians(fM)) : 1.0f;
            float fCos2 = fM2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? (float) Math.cos(Math.toRadians(fM2)) : 1.0f;
            if (fM3 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                float f5 = pointF2 == null ? 0.0f : pointF2.x;
                if (pointF2 != null) {
                    f3 = pointF2.y;
                }
                matrix.preRotate(fM3, f5, f3);
            }
            if (fM2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                matrix.preScale(fCos2, 1.0f);
            }
            if (fM != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                matrix.preScale(1.0f, fCos);
            }
        }
        if (cVar != null) {
            double d2 = f2;
            matrix.preScale((float) Math.pow(cVar.f14593a, d2), (float) Math.pow(cVar.b, d2));
        }
        return matrix;
    }
}
