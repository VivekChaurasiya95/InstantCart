package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.foundation.gestures.k0;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements f, o, com.airbnb.lottie.animation.keyframe.a, com.airbnb.lottie.model.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f13983a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.utils.j f13984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f13985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f13986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f13987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f13988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f13990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final x f13991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f13992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.q f13993l;

    public e(x xVar, com.airbnb.lottie.model.layer.b bVar, String str, boolean z, ArrayList arrayList, com.airbnb.lottie.model.animatable.e eVar) {
        this.f13983a = new k0(3);
        this.b = new RectF();
        this.f13984c = new com.airbnb.lottie.utils.j();
        this.f13985d = new Matrix();
        this.f13986e = new Path();
        this.f13987f = new RectF();
        this.f13988g = str;
        this.f13991j = xVar;
        this.f13989h = z;
        this.f13990i = arrayList;
        if (eVar != null) {
            com.airbnb.lottie.animation.keyframe.q qVar = new com.airbnb.lottie.animation.keyframe.q(eVar);
            this.f13993l = qVar;
            qVar.a(bVar);
            qVar.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar = (d) arrayList.get(size);
            if (dVar instanceof k) {
                arrayList2.add((k) dVar);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((k) arrayList2.get(size2)).h(arrayList.listIterator(arrayList.size()));
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        this.f13991j.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final void b(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.f13990i;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            d dVar = (d) arrayList.get(size2);
            dVar.b(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(dVar);
        }
    }

    @Override // com.airbnb.lottie.animation.content.o
    public final Path c() {
        Matrix matrix = this.f13985d;
        matrix.reset();
        com.airbnb.lottie.animation.keyframe.q qVar = this.f13993l;
        if (qVar != null) {
            matrix.set(qVar.e());
        }
        Path path = this.f13986e;
        path.reset();
        if (!this.f13989h) {
            ArrayList arrayList = this.f13990i;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                d dVar = (d) arrayList.get(size);
                if (dVar instanceof o) {
                    path.addPath(((o) dVar).c(), matrix);
                }
            }
        }
        return path;
    }

    @Override // com.airbnb.lottie.animation.content.f
    public final void d(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        if (this.f13989h) {
            return;
        }
        Matrix matrix2 = this.f13985d;
        matrix2.set(matrix);
        com.airbnb.lottie.animation.keyframe.q qVar = this.f13993l;
        if (qVar != null) {
            matrix2.preConcat(qVar.e());
            com.airbnb.lottie.animation.keyframe.e eVar = qVar.p;
            i2 = (int) (((((eVar == null ? 100 : ((Integer) eVar.f()).intValue()) / 100.0f) * i2) / 255.0f) * 255.0f);
        }
        x xVar = this.f13991j;
        boolean z = (xVar.v && i() && i2 != 255) || (bVar != null && xVar.w && i());
        int i3 = z ? 255 : i2;
        com.airbnb.lottie.utils.j jVar = this.f13984c;
        if (z) {
            RectF rectF = this.b;
            rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            g(rectF, matrix, true);
            k0 k0Var = this.f13983a;
            k0Var.b = i2;
            if (bVar != null) {
                if (Color.alpha(bVar.f14537d) > 0) {
                    k0Var.f3388c = bVar;
                } else {
                    k0Var.f3388c = null;
                }
                bVar = null;
            } else {
                k0Var.f3388c = null;
            }
            canvas = jVar.e(canvas, rectF, k0Var);
        } else if (bVar != null) {
            com.airbnb.lottie.utils.b bVar2 = new com.airbnb.lottie.utils.b(bVar);
            bVar2.b(i3);
            bVar = bVar2;
        }
        ArrayList arrayList = this.f13990i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof f) {
                ((f) obj).d(canvas, matrix2, i3, bVar);
            }
        }
        if (z) {
            jVar.c();
        }
    }

    @Override // com.airbnb.lottie.model.f
    public final void e(com.airbnb.lottie.model.e eVar, int i2, ArrayList arrayList, com.airbnb.lottie.model.e eVar2) {
        String str = this.f13988g;
        if (!eVar.c(i2, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            com.airbnb.lottie.model.e eVar3 = new com.airbnb.lottie.model.e(eVar2);
            eVar3.f14419a.add(str);
            if (eVar.a(i2, str)) {
                com.airbnb.lottie.model.e eVar4 = new com.airbnb.lottie.model.e(eVar3);
                eVar4.b = this;
                arrayList.add(eVar4);
            }
            eVar2 = eVar3;
        }
        if (!eVar.d(i2, str)) {
            return;
        }
        int iB = eVar.b(i2, str) + i2;
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = this.f13990i;
            if (i3 >= arrayList2.size()) {
                return;
            }
            d dVar = (d) arrayList2.get(i3);
            if (dVar instanceof com.airbnb.lottie.model.f) {
                ((com.airbnb.lottie.model.f) dVar).e(eVar, iB, arrayList, eVar2);
            }
            i3++;
        }
    }

    @Override // com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        com.airbnb.lottie.animation.keyframe.q qVar = this.f13993l;
        if (qVar != null) {
            qVar.c(jVar, obj);
        }
    }

    @Override // com.airbnb.lottie.animation.content.f
    public final void g(RectF rectF, Matrix matrix, boolean z) {
        Matrix matrix2 = this.f13985d;
        matrix2.set(matrix);
        com.airbnb.lottie.animation.keyframe.q qVar = this.f13993l;
        if (qVar != null) {
            matrix2.preConcat(qVar.e());
        }
        RectF rectF2 = this.f13987f;
        rectF2.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ArrayList arrayList = this.f13990i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar = (d) arrayList.get(size);
            if (dVar instanceof f) {
                ((f) dVar).g(rectF2, matrix2, z);
                rectF.union(rectF2);
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final String getName() {
        throw null;
    }

    public final List h() {
        if (this.f13992k == null) {
            this.f13992k = new ArrayList();
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.f13990i;
                if (i2 >= arrayList.size()) {
                    break;
                }
                d dVar = (d) arrayList.get(i2);
                if (dVar instanceof o) {
                    this.f13992k.add((o) dVar);
                }
                i2++;
            }
        }
        return this.f13992k;
    }

    public final boolean i() {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f13990i;
            if (i2 >= arrayList.size()) {
                return false;
            }
            if ((arrayList.get(i2) instanceof f) && (i3 = i3 + 1) >= 2) {
                return true;
            }
            i2++;
        }
    }

    public e(x xVar, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.n nVar, com.airbnb.lottie.j jVar) {
        com.airbnb.lottie.model.animatable.e eVar;
        String str = nVar.f14399a;
        boolean z = nVar.f14400c;
        List list = nVar.b;
        ArrayList arrayList = new ArrayList(list.size());
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            d dVarA = ((com.airbnb.lottie.model.content.b) list.get(i3)).a(xVar, jVar, bVar);
            if (dVarA != null) {
                arrayList.add(dVarA);
            }
        }
        while (true) {
            if (i2 >= list.size()) {
                eVar = null;
                break;
            }
            com.airbnb.lottie.model.content.b bVar2 = (com.airbnb.lottie.model.content.b) list.get(i2);
            if (bVar2 instanceof com.airbnb.lottie.model.animatable.e) {
                eVar = (com.airbnb.lottie.model.animatable.e) bVar2;
                break;
            }
            i2++;
        }
        this(xVar, bVar, str, z, arrayList, eVar);
    }
}
