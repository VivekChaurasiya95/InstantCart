package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements o, com.airbnb.lottie.animation.keyframe.a, l {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f14065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.m f14066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14067f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f14063a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f14068g = new c((byte) 0, 0);

    public u(x xVar, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.o oVar) {
        this.b = oVar.f14401a;
        this.f14064c = oVar.f14403d;
        this.f14065d = xVar;
        com.airbnb.lottie.animation.keyframe.m mVar = new com.airbnb.lottie.animation.keyframe.m((List) oVar.f14402c.b);
        this.f14066e = mVar;
        bVar.h(mVar);
        mVar.a(this);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        this.f14067f = false;
        this.f14065d.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:12:0x002d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e A[SYNTHETIC] */
    @Override // com.airbnb.lottie.animation.content.d
    public final void b(List list, List list2) {
        ArrayList arrayList = null;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i2 >= arrayList2.size()) {
                this.f14066e.f14104m = arrayList;
                return;
            }
            d dVar = (d) arrayList2.get(i2);
            if (dVar instanceof w) {
                w wVar = (w) dVar;
                if (wVar.f14070c == ShapeTrimPath$Type.SIMULTANEOUSLY) {
                    this.f14068g.b.add(wVar);
                    wVar.e(this);
                } else if (!(dVar instanceof t)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    t tVar = (t) dVar;
                    tVar.b.a(this);
                    arrayList.add(tVar);
                }
            } else if (!(dVar instanceof t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                t tVar2 = (t) dVar;
                tVar2.b.a(this);
                arrayList.add(tVar2);
            }
            i2++;
        }
    }

    @Override // com.airbnb.lottie.animation.content.o
    public final Path c() {
        boolean z = this.f14067f;
        com.airbnb.lottie.animation.keyframe.m mVar = this.f14066e;
        Path path = this.f14063a;
        if (z && mVar.f14081e == null) {
            return path;
        }
        path.reset();
        if (this.f14064c) {
            this.f14067f = true;
            return path;
        }
        Path path2 = (Path) mVar.f();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f14068g.e(path);
        this.f14067f = true;
        return path;
    }

    @Override // com.airbnb.lottie.model.f
    public final void e(com.airbnb.lottie.model.e eVar, int i2, ArrayList arrayList, com.airbnb.lottie.model.e eVar2) {
        com.airbnb.lottie.utils.h.g(eVar, i2, arrayList, eVar2, this);
    }

    @Override // com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        if (obj == b0.N) {
            this.f14066e.k(jVar);
        }
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final String getName() {
        return this.b;
    }
}
