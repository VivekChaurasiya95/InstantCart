package com.airbnb.lottie.animation.content;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements o, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f14025a = new Path();
    public final Path b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f14026c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f14027d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.model.content.h f14028e;

    public n(com.airbnb.lottie.model.content.h hVar) {
        this.f14028e = hVar;
    }

    public final void a(Path.Op op) {
        Path path = this.b;
        path.reset();
        Path path2 = this.f14025a;
        path2.reset();
        ArrayList arrayList = this.f14027d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            o oVar = (o) arrayList.get(size);
            if (oVar instanceof e) {
                e eVar = (e) oVar;
                ArrayList arrayList2 = (ArrayList) eVar.h();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path pathC = ((o) arrayList2.get(size2)).c();
                    Matrix matrixE = eVar.f13985d;
                    com.airbnb.lottie.animation.keyframe.q qVar = eVar.f13993l;
                    if (qVar != null) {
                        matrixE = qVar.e();
                    } else {
                        matrixE.reset();
                    }
                    pathC.transform(matrixE);
                    path.addPath(pathC);
                }
            } else {
                path.addPath(oVar.c());
            }
        }
        int i2 = 0;
        o oVar2 = (o) arrayList.get(0);
        if (oVar2 instanceof e) {
            e eVar2 = (e) oVar2;
            List listH = eVar2.h();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listH;
                if (i2 >= arrayList3.size()) {
                    break;
                }
                Path pathC2 = ((o) arrayList3.get(i2)).c();
                Matrix matrixE2 = eVar2.f13985d;
                com.airbnb.lottie.animation.keyframe.q qVar2 = eVar2.f13993l;
                if (qVar2 != null) {
                    matrixE2 = qVar2.e();
                } else {
                    matrixE2.reset();
                }
                pathC2.transform(matrixE2);
                path2.addPath(pathC2);
                i2++;
            }
        } else {
            path2.set(oVar2.c());
        }
        this.f14026c.op(path2, path, op);
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final void b(List list, List list2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f14027d;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((o) arrayList.get(i2)).b(list, list2);
            i2++;
        }
    }

    @Override // com.airbnb.lottie.animation.content.o
    public final Path c() {
        Path path = this.f14026c;
        path.reset();
        com.airbnb.lottie.model.content.h hVar = this.f14028e;
        if (!hVar.b) {
            int i2 = m.f14024a[hVar.f14375a.ordinal()];
            if (i2 == 1) {
                int i3 = 0;
                while (true) {
                    ArrayList arrayList = this.f14027d;
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((o) arrayList.get(i3)).c());
                    i3++;
                }
            } else {
                if (i2 == 2) {
                    a(Path.Op.UNION);
                    return path;
                }
                if (i2 == 3) {
                    a(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (i2 == 4) {
                    a(Path.Op.INTERSECT);
                    return path;
                }
                if (i2 == 5) {
                    a(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }

    @Override // com.airbnb.lottie.animation.content.k
    public final void h(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            d dVar = (d) listIterator.previous();
            if (dVar instanceof o) {
                this.f14027d.add((o) dVar);
                listIterator.remove();
            }
        }
    }
}
