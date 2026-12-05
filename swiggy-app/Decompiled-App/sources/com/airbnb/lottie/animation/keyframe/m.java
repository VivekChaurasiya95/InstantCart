package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.appcompat.widget.a1;
import com.airbnb.lottie.animation.content.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.airbnb.lottie.model.content.l f14100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f14101j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Path f14102k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Path f14103l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f14104m;

    public m(List list) {
        super(list);
        this.f14100i = new com.airbnb.lottie.model.content.l();
        this.f14101j = new Path();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x016f  */
    @Override // com.airbnb.lottie.animation.keyframe.e
    public final Object g(com.airbnb.lottie.value.a aVar, float f2) {
        com.airbnb.lottie.model.content.l lVar;
        com.airbnb.lottie.model.content.l lVar2;
        int i2;
        int i3;
        com.airbnb.lottie.model.content.l lVar3;
        com.airbnb.lottie.model.content.l lVar4 = (com.airbnb.lottie.model.content.l) aVar.b;
        com.airbnb.lottie.model.content.l lVar5 = (com.airbnb.lottie.model.content.l) aVar.f14576c;
        com.airbnb.lottie.model.content.l lVar6 = lVar5 == null ? lVar4 : lVar5;
        com.airbnb.lottie.model.content.l lVar7 = this.f14100i;
        ArrayList arrayList = lVar7.f14392a;
        if (lVar7.b == null) {
            lVar7.b = new PointF();
        }
        boolean z = lVar4.f14393c;
        ArrayList arrayList2 = lVar4.f14392a;
        boolean z2 = true;
        lVar7.f14393c = z || lVar6.f14393c;
        int size = arrayList2.size();
        ArrayList arrayList3 = lVar6.f14392a;
        if (size != arrayList3.size()) {
            com.airbnb.lottie.utils.d.b("Curves must have the same number of control points. Shape 1: " + arrayList2.size() + "\tShape 2: " + arrayList3.size());
        }
        int iMin = Math.min(arrayList2.size(), arrayList3.size());
        if (arrayList.size() < iMin) {
            for (int size2 = arrayList.size(); size2 < iMin; size2++) {
                arrayList.add(new com.airbnb.lottie.model.a());
            }
        } else if (arrayList.size() > iMin) {
            for (int size3 = arrayList.size() - 1; size3 >= iMin; size3--) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        PointF pointF = lVar4.b;
        PointF pointF2 = lVar6.b;
        lVar7.a(com.airbnb.lottie.utils.h.f(pointF.x, pointF2.x, f2), com.airbnb.lottie.utils.h.f(pointF.y, pointF2.y, f2));
        int size4 = arrayList.size() - 1;
        while (size4 >= 0) {
            com.airbnb.lottie.model.a aVar2 = (com.airbnb.lottie.model.a) arrayList2.get(size4);
            com.airbnb.lottie.model.a aVar3 = (com.airbnb.lottie.model.a) arrayList3.get(size4);
            PointF pointF3 = aVar2.f14315a;
            PointF pointF4 = aVar2.b;
            PointF pointF5 = aVar2.f14316c;
            boolean z3 = z2;
            PointF pointF6 = aVar3.f14315a;
            PointF pointF7 = aVar3.b;
            PointF pointF8 = aVar3.f14316c;
            ((com.airbnb.lottie.model.a) arrayList.get(size4)).f14315a.set(com.airbnb.lottie.utils.h.f(pointF3.x, pointF6.x, f2), com.airbnb.lottie.utils.h.f(pointF3.y, pointF6.y, f2));
            ((com.airbnb.lottie.model.a) arrayList.get(size4)).b.set(com.airbnb.lottie.utils.h.f(pointF4.x, pointF7.x, f2), com.airbnb.lottie.utils.h.f(pointF4.y, pointF7.y, f2));
            ((com.airbnb.lottie.model.a) arrayList.get(size4)).f14316c.set(com.airbnb.lottie.utils.h.f(pointF5.x, pointF8.x, f2), com.airbnb.lottie.utils.h.f(pointF5.y, pointF8.y, f2));
            size4--;
            z2 = z3;
            arrayList2 = arrayList2;
            lVar7 = lVar7;
            arrayList3 = arrayList3;
        }
        com.airbnb.lottie.model.content.l lVar8 = lVar7;
        boolean z4 = z2;
        ArrayList arrayList4 = this.f14104m;
        if (arrayList4 != null) {
            int size5 = arrayList4.size() - 1;
            lVar = lVar8;
            while (true) {
                ArrayList arrayList5 = lVar.f14392a;
                if (size5 < 0) {
                    break;
                }
                t tVar = (t) this.f14104m.get(size5);
                tVar.getClass();
                if (arrayList5.size() <= 2) {
                    i2 = size5;
                } else {
                    float fFloatValue = ((Float) tVar.b.f()).floatValue();
                    if (fFloatValue == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        i2 = size5;
                    } else {
                        boolean z5 = lVar.f14393c;
                        int size6 = arrayList5.size() - 1;
                        int i4 = 0;
                        while (size6 >= 0) {
                            com.airbnb.lottie.model.a aVar4 = (com.airbnb.lottie.model.a) arrayList5.get(size6);
                            com.airbnb.lottie.model.a aVar5 = (com.airbnb.lottie.model.a) arrayList5.get(t.e(size6 - 1, arrayList5.size()));
                            PointF pointF9 = (size6 != 0 || z5) ? aVar5.f14316c : lVar.b;
                            int i5 = size5;
                            i4 = (((size6 != 0 || z5) ? aVar5.b : pointF9).equals(pointF9) && aVar4.f14315a.equals(pointF9) && !((lVar.f14393c || (size6 != 0 && size6 != arrayList5.size() + (-1))) ? false : z4)) ? i4 + 2 : i4 + 1;
                            size6--;
                            size5 = i5;
                        }
                        i2 = size5;
                        com.airbnb.lottie.model.content.l lVar9 = tVar.f14062c;
                        if (lVar9 == null || lVar9.f14392a.size() != i4) {
                            ArrayList arrayList6 = new ArrayList(i4);
                            for (int i6 = 0; i6 < i4; i6++) {
                                arrayList6.add(new com.airbnb.lottie.model.a());
                            }
                            i3 = 0;
                            tVar.f14062c = new com.airbnb.lottie.model.content.l(new PointF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), false, arrayList6);
                        } else {
                            i3 = 0;
                        }
                        com.airbnb.lottie.model.content.l lVar10 = tVar.f14062c;
                        lVar10.f14393c = z5;
                        PointF pointF10 = lVar.b;
                        lVar10.a(pointF10.x, pointF10.y);
                        ArrayList arrayList7 = lVar10.f14392a;
                        boolean z6 = lVar.f14393c;
                        int i7 = i3;
                        int i8 = i7;
                        while (i7 < arrayList5.size()) {
                            com.airbnb.lottie.model.a aVar6 = (com.airbnb.lottie.model.a) arrayList5.get(i7);
                            com.airbnb.lottie.model.a aVar7 = (com.airbnb.lottie.model.a) arrayList5.get(t.e(i7 - 1, arrayList5.size()));
                            com.airbnb.lottie.model.a aVar8 = (com.airbnb.lottie.model.a) arrayList5.get(t.e(i7 - 2, arrayList5.size()));
                            PointF pointF11 = (i7 != 0 || z6) ? aVar7.f14316c : lVar.b;
                            PointF pointF12 = (i7 != 0 || z6) ? aVar7.b : pointF11;
                            float f3 = fFloatValue;
                            PointF pointF13 = aVar6.f14315a;
                            PointF pointF14 = aVar8.f14316c;
                            boolean z7 = z6;
                            PointF pointF15 = aVar6.f14316c;
                            boolean z8 = (lVar.f14393c || !(i7 == 0 || i7 == arrayList5.size() + (-1))) ? false : z4;
                            if (pointF12.equals(pointF11) && pointF13.equals(pointF11) && !z8) {
                                float f4 = pointF11.x;
                                float f5 = f4 - pointF14.x;
                                float f6 = pointF11.y;
                                float f7 = f6 - pointF14.y;
                                float f8 = pointF15.x - f4;
                                float f9 = pointF15.y - f6;
                                com.airbnb.lottie.model.content.l lVar11 = lVar;
                                float fHypot = (float) Math.hypot(f5, f7);
                                float fHypot2 = (float) Math.hypot(f8, f9);
                                float fMin = Math.min(f3 / fHypot, 0.5f);
                                float fMin2 = Math.min(f3 / fHypot2, 0.5f);
                                float f10 = pointF11.x;
                                float fA = a1.a(pointF14.x, f10, fMin, f10);
                                float f11 = pointF11.y;
                                float fA2 = a1.a(pointF14.y, f11, fMin, f11);
                                float fA3 = a1.a(pointF15.x, f10, fMin2, f10);
                                float fA4 = a1.a(pointF15.y, f11, fMin2, f11);
                                float f12 = fA - ((fA - f10) * 0.5519f);
                                float f13 = fA2 - ((fA2 - f11) * 0.5519f);
                                float f14 = fA3 - ((fA3 - f10) * 0.5519f);
                                float f15 = fA4 - ((fA4 - f11) * 0.5519f);
                                com.airbnb.lottie.model.a aVar9 = (com.airbnb.lottie.model.a) arrayList7.get(t.e(i8 - 1, arrayList7.size()));
                                com.airbnb.lottie.model.a aVar10 = (com.airbnb.lottie.model.a) arrayList7.get(i8);
                                lVar3 = lVar11;
                                aVar9.b.set(fA, fA2);
                                aVar9.f14316c.set(fA, fA2);
                                if (i7 == 0) {
                                    lVar10.a(fA, fA2);
                                }
                                aVar10.f14315a.set(f12, f13);
                                com.airbnb.lottie.model.a aVar11 = (com.airbnb.lottie.model.a) arrayList7.get(i8 + 1);
                                aVar10.b.set(f14, f15);
                                aVar10.f14316c.set(fA3, fA4);
                                aVar11.f14315a.set(fA3, fA4);
                                i8 += 2;
                            } else {
                                lVar3 = lVar;
                                com.airbnb.lottie.model.a aVar12 = (com.airbnb.lottie.model.a) arrayList7.get(t.e(i8 - 1, arrayList7.size()));
                                com.airbnb.lottie.model.a aVar13 = (com.airbnb.lottie.model.a) arrayList7.get(i8);
                                PointF pointF16 = aVar7.b;
                                aVar12.b.set(pointF16.x, pointF16.y);
                                PointF pointF17 = aVar7.f14316c;
                                aVar12.f14316c.set(pointF17.x, pointF17.y);
                                PointF pointF18 = aVar6.f14315a;
                                aVar13.f14315a.set(pointF18.x, pointF18.y);
                                i8++;
                            }
                            i7++;
                            arrayList5 = arrayList5;
                            fFloatValue = f3;
                            z6 = z7;
                            lVar4 = lVar4;
                            lVar5 = lVar5;
                            lVar = lVar3;
                        }
                        lVar = lVar10;
                    }
                }
                size5 = i2 - 1;
                lVar4 = lVar4;
                lVar5 = lVar5;
            }
        } else {
            lVar = lVar8;
        }
        com.airbnb.lottie.model.content.l lVar12 = lVar4;
        com.airbnb.lottie.model.content.l lVar13 = lVar5;
        Path path = this.f14101j;
        com.airbnb.lottie.utils.h.e(lVar, path);
        if (this.f14081e == null) {
            return path;
        }
        if (this.f14102k == null) {
            this.f14102k = new Path();
            this.f14103l = new Path();
        }
        com.airbnb.lottie.utils.h.e(lVar12, this.f14102k);
        if (lVar13 != null) {
            lVar2 = lVar13;
            com.airbnb.lottie.utils.h.e(lVar2, this.f14103l);
        } else {
            lVar2 = lVar13;
        }
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.f14081e;
        float f16 = aVar.f14580g;
        float fFloatValue2 = aVar.f14581h.floatValue();
        com.airbnb.lottie.model.content.l lVar14 = lVar2;
        Path path2 = this.f14102k;
        return (Path) jVar.x(f16, fFloatValue2, path2, lVar14 == null ? path2 : this.f14103l, f2, e(), this.f14080d);
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public final boolean l() {
        ArrayList arrayList = this.f14104m;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }
}
