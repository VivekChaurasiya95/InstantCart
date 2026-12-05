package com.airbnb.lottie.animation.keyframe;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends com.airbnb.lottie.value.a {
    public Path q;
    public final com.airbnb.lottie.value.a r;

    public k(com.airbnb.lottie.j jVar, com.airbnb.lottie.value.a aVar) {
        super(jVar, (PointF) aVar.b, (PointF) aVar.f14576c, aVar.f14577d, aVar.f14578e, aVar.f14579f, aVar.f14580g, aVar.f14581h);
        this.r = aVar;
        d();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public final void d() {
        boolean z;
        Object obj;
        Object obj2 = this.f14576c;
        Object obj3 = this.b;
        if (obj2 == null || obj3 == null) {
            z = false;
        } else {
            PointF pointF = (PointF) obj2;
            if (((PointF) obj3).equals(pointF.x, pointF.y)) {
                z = true;
            } else {
                z = false;
            }
        }
        if (obj3 == null || (obj = this.f14576c) == null || z) {
            return;
        }
        PointF pointF2 = (PointF) obj3;
        PointF pointF3 = (PointF) obj;
        com.airbnb.lottie.value.a aVar = this.r;
        PointF pointF4 = aVar.o;
        PointF pointF5 = aVar.p;
        Matrix matrix = com.airbnb.lottie.utils.k.f14569a;
        Path path = new Path();
        path.moveTo(pointF2.x, pointF2.y);
        if (pointF4 == null || pointF5 == null || (pointF4.length() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && pointF5.length() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
            path.lineTo(pointF3.x, pointF3.y);
        } else {
            float f2 = pointF4.x + pointF2.x;
            float f3 = pointF2.y + pointF4.y;
            float f4 = pointF3.x;
            float f5 = f4 + pointF5.x;
            float f6 = pointF3.y;
            path.cubicTo(f2, f3, f5, f6 + pointF5.y, f4, f6);
        }
        this.q = path;
    }
}
