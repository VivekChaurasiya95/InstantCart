package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.compose.factory.j f14467a = in.swiggy.android.widget.compact.item.compose.factory.j.m("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa", "rx", "ry");
    public static final in.swiggy.android.widget.compact.item.compose.factory.j b = in.swiggy.android.widget.compact.item.compose.factory.j.m("k");

    public static void a(com.airbnb.lottie.model.animatable.b bVar, com.airbnb.lottie.j jVar) {
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        List list = (List) bVar.b;
        if (list.isEmpty()) {
            list.add(new com.airbnb.lottie.value.a(jVar, fValueOf, fValueOf, (Interpolator) null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.valueOf(jVar.f14301m)));
        } else if (((com.airbnb.lottie.value.a) list.get(0)).b == null) {
            list.set(0, new com.airbnb.lottie.value.a(jVar, fValueOf, fValueOf, (Interpolator) null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.valueOf(jVar.f14301m)));
        }
    }

    public static boolean b(com.airbnb.lottie.model.animatable.b bVar) {
        if (bVar != null) {
            return bVar.isStatic() && ((Float) ((com.airbnb.lottie.value.a) ((List) bVar.b).get(0)).b).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0122  */
    public static com.airbnb.lottie.model.animatable.e c(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        com.airbnb.lottie.model.animatable.a aVar;
        boolean z = cVar.G() == JsonReader$Token.BEGIN_OBJECT;
        if (z) {
            cVar.d();
        }
        com.airbnb.lottie.model.animatable.c cVarA = null;
        com.airbnb.lottie.model.animatable.f fVarB = null;
        com.airbnb.lottie.model.animatable.b bVarH = null;
        com.airbnb.lottie.model.animatable.a aVar2 = null;
        com.airbnb.lottie.model.animatable.b bVarH2 = null;
        com.airbnb.lottie.model.animatable.b bVarH3 = null;
        com.airbnb.lottie.model.animatable.b bVarH4 = null;
        com.airbnb.lottie.model.animatable.b bVarH5 = null;
        com.airbnb.lottie.model.animatable.b bVarH6 = null;
        com.airbnb.lottie.model.animatable.a aVarJ = null;
        com.airbnb.lottie.model.animatable.b bVarH7 = null;
        com.airbnb.lottie.model.animatable.b bVarH8 = null;
        while (cVar.r()) {
            switch (cVar.I(f14467a)) {
                case 0:
                    cVar.d();
                    while (cVar.r()) {
                        if (cVar.I(b) != 0) {
                            cVar.M();
                            cVar.P();
                        } else {
                            cVarA = a.a(cVar, jVar);
                        }
                    }
                    cVar.k();
                    break;
                case 1:
                    fVarB = a.b(cVar, jVar);
                    break;
                case 2:
                    aVar2 = new com.airbnb.lottie.model.animatable.a(r.a(cVar, jVar, 1.0f, f.f14477g, false), 4);
                    break;
                case 3:
                    bVarH6 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    a(bVarH6, jVar);
                    break;
                case 4:
                    bVarH = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    a(bVarH, jVar);
                    break;
                case 5:
                    aVarJ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.J(cVar, jVar);
                    break;
                case 6:
                    bVarH7 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    break;
                case 7:
                    bVarH8 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    break;
                case 8:
                    bVarH2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    break;
                case 9:
                    bVarH3 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    break;
                case 10:
                    bVarH4 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    a(bVarH4, jVar);
                    break;
                case 11:
                    bVarH5 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    a(bVarH5, jVar);
                    break;
                default:
                    cVar.M();
                    cVar.P();
                    break;
            }
        }
        if (z) {
            cVar.k();
        }
        if (cVarA == null || (cVarA.isStatic() && ((PointF) ((com.airbnb.lottie.value.a) cVarA.f14318a.get(0)).b).equals(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            cVarA = null;
        }
        com.airbnb.lottie.model.animatable.f fVar = (fVarB == null || (!(fVarB instanceof com.airbnb.lottie.model.animatable.d) && fVarB.isStatic() && ((PointF) ((com.airbnb.lottie.value.a) fVarB.e().get(0)).b).equals(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) ? null : fVarB;
        com.airbnb.lottie.model.animatable.b bVar = b(bVarH) ? null : bVarH;
        if (aVar2 == null) {
            aVar = null;
        } else {
            if (aVar2.isStatic()) {
                com.airbnb.lottie.value.c cVar2 = (com.airbnb.lottie.value.c) ((com.airbnb.lottie.value.a) ((List) aVar2.b).get(0)).b;
                if (cVar2.f14593a == 1.0f && cVar2.b == 1.0f) {
                    aVar = null;
                }
            }
            aVar = aVar2;
        }
        return new com.airbnb.lottie.model.animatable.e(cVarA, fVar, aVar, bVar, aVarJ, bVarH7, bVarH8, (bVarH2 == null || (bVarH2.isStatic() && ((Float) ((com.airbnb.lottie.value.a) ((List) bVarH2.b).get(0)).b).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? null : bVarH2, (bVarH3 == null || (bVarH3.isStatic() && ((Float) ((com.airbnb.lottie.value.a) ((List) bVarH3.b).get(0)).b).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? null : bVarH3, b(bVarH4) ? null : bVarH4, b(bVarH5) ? null : bVarH5, b(bVarH6) ? null : bVarH6);
    }
}
