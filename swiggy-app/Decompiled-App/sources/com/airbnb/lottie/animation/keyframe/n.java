package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f14105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PointF f14106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f14107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f14108l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.widget.compact.item.v2.compose.factory.j f14109m;
    public in.swiggy.android.widget.compact.item.v2.compose.factory.j n;

    public n(h hVar, h hVar2) {
        super(Collections.EMPTY_LIST);
        this.f14105i = new PointF();
        this.f14106j = new PointF();
        this.f14107k = hVar;
        this.f14108l = hVar2;
        j(this.f14080d);
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public final Object f() {
        return m();
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public final /* bridge */ /* synthetic */ Object g(com.airbnb.lottie.value.a aVar, float f2) {
        return m();
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public final void j(float f2) {
        h hVar = this.f14107k;
        hVar.j(f2);
        h hVar2 = this.f14108l;
        hVar2.j(f2);
        this.f14105i.set(((Float) hVar.f()).floatValue(), ((Float) hVar2.f()).floatValue());
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f14078a;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i2)).a();
            i2++;
        }
    }

    public final PointF m() {
        Float f2;
        h hVar;
        com.airbnb.lottie.value.a aVarB;
        h hVar2;
        com.airbnb.lottie.value.a aVarB2;
        Float f3 = null;
        if (this.f14109m == null || (aVarB2 = (hVar2 = this.f14107k).b()) == null) {
            f2 = null;
        } else {
            Float f4 = aVarB2.f14581h;
            in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.f14109m;
            float f5 = aVarB2.f14580g;
            f2 = (Float) jVar.x(f5, f4 == null ? f5 : f4.floatValue(), (Float) aVarB2.b, (Float) aVarB2.f14576c, hVar2.d(), hVar2.e(), hVar2.f14080d);
        }
        if (this.n != null && (aVarB = (hVar = this.f14108l).b()) != null) {
            Float f6 = aVarB.f14581h;
            in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = this.n;
            float f7 = aVarB.f14580g;
            f3 = (Float) jVar2.x(f7, f6 == null ? f7 : f6.floatValue(), (Float) aVarB.b, (Float) aVarB.f14576c, hVar.d(), hVar.e(), hVar.f14080d);
        }
        PointF pointF = this.f14105i;
        PointF pointF2 = this.f14106j;
        if (f2 == null) {
            pointF2.set(pointF.x, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            pointF2.set(f2.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        if (f3 == null) {
            pointF2.set(pointF2.x, pointF.y);
            return pointF2;
        }
        pointF2.set(pointF2.x, f3.floatValue());
        return pointF2;
    }
}
