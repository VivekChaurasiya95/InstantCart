package com.airbnb.lottie.animation.keyframe;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends j {
    @Override // com.airbnb.lottie.animation.keyframe.e
    public final Object g(com.airbnb.lottie.value.a aVar, float f2) {
        return Float.valueOf(n(aVar, f2));
    }

    public final float m() {
        return n(b(), d());
    }

    public final float n(com.airbnb.lottie.value.a aVar, float f2) {
        float f3;
        Object obj = aVar.b;
        Object obj2 = aVar.b;
        if (obj == null || aVar.f14576c == null) {
            defpackage.e.f("Missing values for keyframe.");
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.f14081e;
        if (jVar != null) {
            f3 = f2;
            Float f4 = (Float) jVar.x(aVar.f14580g, aVar.f14581h.floatValue(), (Float) obj2, (Float) aVar.f14576c, f3, e(), this.f14080d);
            if (f4 != null) {
                return f4.floatValue();
            }
        } else {
            f3 = f2;
        }
        if (aVar.f14582i == -3987645.8f) {
            aVar.f14582i = ((Float) obj2).floatValue();
        }
        float f5 = aVar.f14582i;
        if (aVar.f14583j == -3987645.8f) {
            aVar.f14583j = ((Float) aVar.f14576c).floatValue();
        }
        return com.airbnb.lottie.utils.h.f(f5, aVar.f14583j, f3);
    }
}
