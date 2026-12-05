package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f14095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f14096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f14097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final PathMeasure f14098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f14099m;

    public l(ArrayList arrayList) {
        super(arrayList);
        this.f14095i = new PointF();
        this.f14096j = new float[2];
        this.f14097k = new float[2];
        this.f14098l = new PathMeasure();
    }

    @Override // com.airbnb.lottie.animation.keyframe.e
    public final Object g(com.airbnb.lottie.value.a aVar, float f2) {
        float f3;
        k kVar = (k) aVar;
        Path path = kVar.q;
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.f14081e;
        if (jVar == null || aVar.f14581h == null) {
            f3 = f2;
        } else {
            f3 = f2;
            PointF pointF = (PointF) jVar.x(kVar.f14580g, kVar.f14581h.floatValue(), (PointF) kVar.b, (PointF) kVar.f14576c, e(), f3, this.f14080d);
            if (pointF != null) {
                return pointF;
            }
        }
        if (path == null) {
            return (PointF) aVar.b;
        }
        k kVar2 = this.f14099m;
        PathMeasure pathMeasure = this.f14098l;
        if (kVar2 != kVar) {
            pathMeasure.setPath(path, false);
            this.f14099m = kVar;
        }
        float length = pathMeasure.getLength();
        float f4 = f3 * length;
        float[] fArr = this.f14096j;
        float[] fArr2 = this.f14097k;
        pathMeasure.getPosTan(f4, fArr, fArr2);
        float f5 = fArr[0];
        float f6 = fArr[1];
        PointF pointF2 = this.f14095i;
        pointF2.set(f5, f6);
        if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            pointF2.offset(fArr2[0] * f4, fArr2[1] * f4);
            return pointF2;
        }
        if (f4 > length) {
            float f7 = f4 - length;
            pointF2.offset(fArr2[0] * f7, fArr2[1] * f7);
        }
        return pointF2;
    }
}
