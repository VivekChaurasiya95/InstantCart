package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import androidx.appcompat.widget.a1;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f14093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f14094j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(List list, int i2) {
        super(list);
        this.f14093i = i2;
        switch (i2) {
            case 1:
                super(list);
                this.f14094j = new PointF();
                break;
            case 2:
                super(list);
                this.f14094j = new com.airbnb.lottie.value.c();
                break;
            default:
                int iMax = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    com.airbnb.lottie.model.content.c cVar = (com.airbnb.lottie.model.content.c) ((com.airbnb.lottie.value.a) list.get(i3)).b;
                    if (cVar != null) {
                        iMax = Math.max(iMax, cVar.b.length);
                    }
                }
                this.f14094j = new com.airbnb.lottie.model.content.c(new float[iMax], new int[iMax]);
                break;
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public final Object g(com.airbnb.lottie.value.a aVar, float f2) {
        Object obj;
        float f3;
        int i2 = this.f14093i;
        Object obj2 = this.f14094j;
        switch (i2) {
            case 0:
                com.airbnb.lottie.model.content.c cVar = (com.airbnb.lottie.model.content.c) obj2;
                com.airbnb.lottie.model.content.c cVar2 = (com.airbnb.lottie.model.content.c) aVar.b;
                com.airbnb.lottie.model.content.c cVar3 = (com.airbnb.lottie.model.content.c) aVar.f14576c;
                int[] iArr = cVar.b;
                float[] fArr = cVar.f14351a;
                boolean zEquals = cVar2.equals(cVar3);
                int[] iArr2 = cVar2.b;
                if (zEquals || f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    cVar.a(cVar2);
                } else if (f2 >= 1.0f) {
                    cVar.a(cVar3);
                } else {
                    int length = iArr2.length;
                    int[] iArr3 = cVar3.b;
                    if (length != iArr3.length) {
                        StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                        sb.append(iArr2.length);
                        sb.append(" vs ");
                        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.r(sb, iArr3.length, ")"));
                        return null;
                    }
                    for (int i3 = 0; i3 < iArr2.length; i3++) {
                        fArr[i3] = com.airbnb.lottie.utils.h.f(cVar2.f14351a[i3], cVar3.f14351a[i3], f2);
                        iArr[i3] = in.swiggy.android.widget.instamart.item.kit.marker.c.l(f2, iArr2[i3], iArr3[i3]);
                    }
                    for (int length2 = iArr2.length; length2 < fArr.length; length2++) {
                        fArr[length2] = fArr[iArr2.length - 1];
                        iArr[length2] = iArr[iArr2.length - 1];
                    }
                }
                return cVar;
            case 1:
                return m(aVar, f2, f2, f2);
            default:
                com.airbnb.lottie.value.c cVar4 = (com.airbnb.lottie.value.c) obj2;
                Object obj3 = aVar.b;
                if (obj3 == null || (obj = aVar.f14576c) == null) {
                    defpackage.e.f("Missing values for keyframe.");
                    return null;
                }
                com.airbnb.lottie.value.c cVar5 = (com.airbnb.lottie.value.c) obj3;
                com.airbnb.lottie.value.c cVar6 = (com.airbnb.lottie.value.c) obj;
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.f14081e;
                if (jVar != null) {
                    f3 = f2;
                    com.airbnb.lottie.value.c cVar7 = (com.airbnb.lottie.value.c) jVar.x(aVar.f14580g, aVar.f14581h.floatValue(), cVar5, cVar6, f3, e(), this.f14080d);
                    if (cVar7 != null) {
                        return cVar7;
                    }
                } else {
                    f3 = f2;
                }
                float f4 = com.airbnb.lottie.utils.h.f(cVar5.f14593a, cVar6.f14593a, f3);
                float f5 = com.airbnb.lottie.utils.h.f(cVar5.b, cVar6.b, f3);
                cVar4.f14593a = f4;
                cVar4.b = f5;
                return cVar4;
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public /* bridge */ /* synthetic */ Object h(com.airbnb.lottie.value.a aVar, float f2, float f3, float f4) {
        switch (this.f14093i) {
            case 1:
                return m(aVar, f2, f3, f4);
            default:
                return super.h(aVar, f2, f3, f4);
        }
    }

    public PointF m(com.airbnb.lottie.value.a aVar, float f2, float f3, float f4) {
        Object obj;
        PointF pointF;
        PointF pointF2 = (PointF) this.f14094j;
        Object obj2 = aVar.b;
        if (obj2 == null || (obj = aVar.f14576c) == null) {
            defpackage.e.f("Missing values for keyframe.");
            return null;
        }
        PointF pointF3 = (PointF) obj2;
        PointF pointF4 = (PointF) obj;
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.f14081e;
        if (jVar != null && (pointF = (PointF) jVar.x(aVar.f14580g, aVar.f14581h.floatValue(), pointF3, pointF4, f2, e(), this.f14080d)) != null) {
            return pointF;
        }
        float f5 = pointF3.x;
        float fA = a1.a(pointF4.x, f5, f3, f5);
        float f6 = pointF3.y;
        pointF2.set(fA, a1.a(pointF4.y, f6, f4, f6));
        return pointF2;
    }
}
