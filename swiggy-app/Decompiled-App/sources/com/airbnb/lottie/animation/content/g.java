package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements o, com.airbnb.lottie.animation.keyframe.a, l {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f13995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.i f13996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.e f13997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.model.content.a f13998f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14000h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f13994a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f13999g = new c((byte) 0, 0);

    public g(x xVar, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.a aVar) {
        this.b = aVar.f14347a;
        this.f13995c = xVar;
        com.airbnb.lottie.animation.keyframe.e eVarC = aVar.f14348c.c();
        this.f13996d = (com.airbnb.lottie.animation.keyframe.i) eVarC;
        com.airbnb.lottie.animation.keyframe.e eVarC2 = aVar.b.c();
        this.f13997e = eVarC2;
        this.f13998f = aVar;
        bVar.h(eVarC);
        bVar.h(eVarC2);
        eVarC.a(this);
        eVarC2.a(this);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        this.f14000h = false;
        this.f13995c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final void b(List list, List list2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i2 >= arrayList.size()) {
                return;
            }
            d dVar = (d) arrayList.get(i2);
            if (dVar instanceof w) {
                w wVar = (w) dVar;
                if (wVar.f14070c == ShapeTrimPath$Type.SIMULTANEOUSLY) {
                    this.f13999g.b.add(wVar);
                    wVar.e(this);
                }
            }
            i2++;
        }
    }

    @Override // com.airbnb.lottie.animation.content.o
    public final Path c() {
        boolean z = this.f14000h;
        Path path = this.f13994a;
        if (z) {
            return path;
        }
        path.reset();
        com.airbnb.lottie.model.content.a aVar = this.f13998f;
        if (aVar.f14350e) {
            this.f14000h = true;
            return path;
        }
        PointF pointF = (PointF) this.f13996d.f();
        float f2 = pointF.x / 2.0f;
        float f3 = pointF.y / 2.0f;
        float f4 = f2 * 0.55228f;
        float f5 = f3 * 0.55228f;
        path.reset();
        if (aVar.f14349d) {
            float f6 = -f3;
            path.moveTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6);
            float f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f4;
            float f8 = -f2;
            float f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f5;
            path.cubicTo(f7, f6, f8, f9, f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            float f10 = f5 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            path.cubicTo(f8, f10, f7, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3);
            float f11 = f4 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            path.cubicTo(f11, f3, f2, f10, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            path.cubicTo(f2, f9, f11, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6);
        } else {
            float f12 = -f3;
            path.moveTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f12);
            float f13 = f4 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float f14 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f5;
            path.cubicTo(f13, f12, f2, f14, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            float f15 = f5 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            path.cubicTo(f2, f15, f13, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3);
            float f16 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f4;
            float f17 = -f2;
            path.cubicTo(f16, f3, f17, f15, f17, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            path.cubicTo(f17, f14, f16, f12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f12);
        }
        PointF pointF2 = (PointF) this.f13997e.f();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.f13999g.e(path);
        this.f14000h = true;
        return path;
    }

    @Override // com.airbnb.lottie.model.f
    public final void e(com.airbnb.lottie.model.e eVar, int i2, ArrayList arrayList, com.airbnb.lottie.model.e eVar2) {
        com.airbnb.lottie.utils.h.g(eVar, i2, arrayList, eVar2, this);
    }

    @Override // com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        if (obj == b0.f14131f) {
            this.f13996d.k(jVar);
        } else if (obj == b0.f14134i) {
            this.f13997e.k(jVar);
        }
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final String getName() {
        return this.b;
    }
}
