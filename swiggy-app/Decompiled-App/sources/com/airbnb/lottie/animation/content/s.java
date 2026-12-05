package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements f, o, k, com.airbnb.lottie.animation.keyframe.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f14052a = new Matrix();
    public final Path b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f14053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.model.layer.b f14054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f14056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.h f14057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.h f14058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.q f14059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f14060j;

    public s(x xVar, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.j jVar) {
        this.f14053c = xVar;
        this.f14054d = bVar;
        this.f14055e = (String) jVar.b;
        this.f14056f = jVar.f14388d;
        com.airbnb.lottie.animation.keyframe.h hVarC = jVar.f14387c.c();
        this.f14057g = hVarC;
        bVar.h(hVarC);
        hVarC.a(this);
        com.airbnb.lottie.animation.keyframe.h hVarC2 = ((com.airbnb.lottie.model.animatable.b) jVar.f14389e).c();
        this.f14058h = hVarC2;
        bVar.h(hVarC2);
        hVarC2.a(this);
        com.airbnb.lottie.model.animatable.e eVar = (com.airbnb.lottie.model.animatable.e) jVar.f14390f;
        eVar.getClass();
        com.airbnb.lottie.animation.keyframe.q qVar = new com.airbnb.lottie.animation.keyframe.q(eVar);
        this.f14059i = qVar;
        qVar.a(bVar);
        qVar.b(this);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        this.f14053c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final void b(List list, List list2) {
        this.f14060j.b(list, list2);
    }

    @Override // com.airbnb.lottie.animation.content.o
    public final Path c() {
        Path pathC = this.f14060j.c();
        Path path = this.b;
        path.reset();
        float fFloatValue = ((Float) this.f14057g.f()).floatValue();
        float fFloatValue2 = ((Float) this.f14058h.f()).floatValue();
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            Matrix matrixF = this.f14059i.f(i2 + fFloatValue2);
            Matrix matrix = this.f14052a;
            matrix.set(matrixF);
            path.addPath(pathC, matrix);
        }
        return path;
    }

    @Override // com.airbnb.lottie.animation.content.f
    public final void d(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        float fFloatValue = ((Float) this.f14057g.f()).floatValue();
        float fFloatValue2 = ((Float) this.f14058h.f()).floatValue();
        com.airbnb.lottie.animation.keyframe.q qVar = this.f14059i;
        float fFloatValue3 = ((Float) qVar.v.f()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) qVar.w.f()).floatValue() / 100.0f;
        for (int i3 = ((int) fFloatValue) - 1; i3 >= 0; i3--) {
            Matrix matrix2 = this.f14052a;
            matrix2.set(matrix);
            float f2 = i3;
            matrix2.preConcat(qVar.f(f2 + fFloatValue2));
            this.f14060j.d(canvas, matrix2, (int) (com.airbnb.lottie.utils.h.f(fFloatValue3, fFloatValue4, f2 / fFloatValue) * i2), bVar);
        }
    }

    @Override // com.airbnb.lottie.model.f
    public final void e(com.airbnb.lottie.model.e eVar, int i2, ArrayList arrayList, com.airbnb.lottie.model.e eVar2) {
        com.airbnb.lottie.utils.h.g(eVar, i2, arrayList, eVar2, this);
        for (int i3 = 0; i3 < this.f14060j.f13990i.size(); i3++) {
            d dVar = (d) this.f14060j.f13990i.get(i3);
            if (dVar instanceof l) {
                com.airbnb.lottie.utils.h.g(eVar, i2, arrayList, eVar2, (l) dVar);
            }
        }
    }

    @Override // com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        if (this.f14059i.c(jVar, obj)) {
            return;
        }
        if (obj == b0.s) {
            this.f14057g.k(jVar);
        } else if (obj == b0.t) {
            this.f14058h.k(jVar);
        }
    }

    @Override // com.airbnb.lottie.animation.content.f
    public final void g(RectF rectF, Matrix matrix, boolean z) {
        this.f14060j.g(rectF, matrix, z);
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final String getName() {
        return this.f14055e;
    }

    @Override // com.airbnb.lottie.animation.content.k
    public final void h(ListIterator listIterator) {
        if (this.f14060j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((d) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f14060j = new e(this.f14053c, this.f14054d, "Repeater", this.f14056f, arrayList, null);
    }
}
