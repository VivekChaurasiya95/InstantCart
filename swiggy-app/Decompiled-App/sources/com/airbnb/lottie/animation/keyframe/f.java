package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f14085i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(List list, int i2) {
        super(list);
        this.f14085i = i2;
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public final Object g(com.airbnb.lottie.value.a aVar, float f2) {
        int i2;
        int iIntValue;
        Integer num;
        Object obj;
        switch (this.f14085i) {
            case 0:
                return Integer.valueOf(m(aVar, f2));
            case 1:
                Object obj2 = aVar.b;
                if (obj2 == null) {
                    defpackage.e.f("Missing values for keyframe.");
                    return null;
                }
                Object obj3 = aVar.f14576c;
                if (obj3 == null) {
                    if (aVar.f14584k == 784923401) {
                        aVar.f14584k = ((Integer) obj2).intValue();
                    }
                    i2 = aVar.f14584k;
                } else {
                    if (aVar.f14585l == 784923401) {
                        aVar.f14585l = ((Integer) obj3).intValue();
                    }
                    i2 = aVar.f14585l;
                }
                int i3 = i2;
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.f14081e;
                if (jVar == null || (num = (Integer) jVar.x(aVar.f14580g, aVar.f14581h.floatValue(), (Integer) obj2, Integer.valueOf(i3), f2, e(), this.f14080d)) == null) {
                    if (aVar.f14584k == 784923401) {
                        aVar.f14584k = ((Integer) obj2).intValue();
                    }
                    int i4 = aVar.f14584k;
                    PointF pointF = com.airbnb.lottie.utils.h.f14555a;
                    iIntValue = (int) ((f2 * (i3 - i4)) + i4);
                } else {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(iIntValue);
            default:
                Object obj4 = aVar.b;
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = this.f14081e;
                if (jVar2 == null) {
                    return (f2 != 1.0f || (obj = aVar.f14576c) == null) ? (com.airbnb.lottie.model.b) obj4 : (com.airbnb.lottie.model.b) obj;
                }
                float f3 = aVar.f14580g;
                Float f4 = aVar.f14581h;
                float fFloatValue = f4 == null ? Float.MAX_VALUE : f4.floatValue();
                com.airbnb.lottie.model.b bVar = (com.airbnb.lottie.model.b) obj4;
                Object obj5 = aVar.f14576c;
                return (com.airbnb.lottie.model.b) jVar2.x(f3, fFloatValue, bVar, obj5 == null ? bVar : (com.airbnb.lottie.model.b) obj5, f2, d(), this.f14080d);
        }
    }

    public int m(com.airbnb.lottie.value.a aVar, float f2) {
        float f3;
        Float f4;
        Object obj = aVar.b;
        Object obj2 = aVar.b;
        if (obj == null || aVar.f14576c == null) {
            defpackage.e.f("Missing values for keyframe.");
            return 0;
        }
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.f14081e;
        if (jVar == null || (f4 = aVar.f14581h) == null) {
            f3 = f2;
        } else {
            f3 = f2;
            Integer num = (Integer) jVar.x(aVar.f14580g, f4.floatValue(), (Integer) obj2, (Integer) aVar.f14576c, f3, e(), this.f14080d);
            if (num != null) {
                return num.intValue();
            }
        }
        return in.swiggy.android.widget.instamart.item.kit.marker.c.l(com.airbnb.lottie.utils.h.b(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), ((Integer) obj2).intValue(), ((Integer) aVar.f14576c).intValue());
    }
}
