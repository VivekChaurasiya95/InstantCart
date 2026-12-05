package com.airbnb.lottie.parser;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.MergePaths$MergePathsMode;
import com.airbnb.lottie.model.content.PolystarShape$Type;
import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.compose.factory.j f14480a = in.swiggy.android.widget.compact.item.compose.factory.j.m("ty", PayUAnalyticsConstant.PA_CT_DATA_PARAM);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:117:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    public static com.airbnb.lottie.model.content.b a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        String strE;
        com.airbnb.lottie.model.content.b aVar;
        com.airbnb.lottie.model.content.b mVar;
        com.airbnb.lottie.model.content.b dVar;
        com.airbnb.lottie.model.content.b nVar;
        cVar.d();
        int iV = 2;
        while (true) {
            if (!cVar.r()) {
                strE = null;
                break;
            }
            int I = cVar.I(f14480a);
            if (I == 0) {
                strE = cVar.E();
                break;
            }
            if (I != 1) {
                cVar.M();
                cVar.P();
            } else {
                iV = cVar.v();
            }
        }
        if (strE == null) {
            return null;
        }
        boolean zS = false;
        switch (strE) {
            case "el":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar2 = e.f14471a;
                boolean z = iV == 3;
                boolean zS2 = false;
                String strE2 = null;
                com.airbnb.lottie.model.animatable.f fVarB = null;
                com.airbnb.lottie.model.animatable.a aVarK = null;
                while (cVar.r()) {
                    int I2 = cVar.I(e.f14471a);
                    if (I2 == 0) {
                        strE2 = cVar.E();
                    } else if (I2 == 1) {
                        fVarB = a.b(cVar, jVar);
                    } else if (I2 == 2) {
                        aVarK = in.swiggy.android.widget.rxcards.viewmodels.rig.o.K(cVar, jVar);
                    } else if (I2 == 3) {
                        zS2 = cVar.s();
                    } else if (I2 != 4) {
                        cVar.M();
                        cVar.P();
                    } else {
                        z = cVar.v() == 3;
                    }
                }
                aVar = new com.airbnb.lottie.model.content.a(strE2, fVarB, aVarK, z, zS2);
                mVar = aVar;
                break;
            case "fl":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar3 = b0.f14466a;
                int iV2 = 1;
                boolean zS3 = false;
                boolean zS4 = false;
                com.airbnb.lottie.model.animatable.a aVar2 = null;
                String strE3 = null;
                com.airbnb.lottie.model.animatable.a aVarG = null;
                while (cVar.r()) {
                    int I3 = cVar.I(b0.f14466a);
                    if (I3 == 0) {
                        strE3 = cVar.E();
                    } else if (I3 == 1) {
                        aVarG = in.swiggy.android.widget.rxcards.viewmodels.rig.o.G(cVar, jVar);
                    } else if (I3 == 2) {
                        aVar2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.J(cVar, jVar);
                    } else if (I3 == 3) {
                        zS3 = cVar.s();
                    } else if (I3 == 4) {
                        iV2 = cVar.v();
                    } else if (I3 != 5) {
                        cVar.M();
                        cVar.P();
                    } else {
                        zS4 = cVar.s();
                    }
                }
                if (aVar2 == null) {
                    aVar2 = new com.airbnb.lottie.model.animatable.a(Collections.singletonList(new com.airbnb.lottie.value.a(100)), 2);
                }
                mVar = new com.airbnb.lottie.model.content.m(strE3, zS3, iV2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarG, aVar2, zS4);
                break;
            case "gf":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar4 = m.f14491a;
                Path.FillType fillType = Path.FillType.WINDING;
                boolean zS5 = false;
                com.airbnb.lottie.model.animatable.a aVar3 = null;
                String strE4 = null;
                GradientType gradientType = null;
                com.airbnb.lottie.model.animatable.a aVarI = null;
                com.airbnb.lottie.model.animatable.a aVarK2 = null;
                com.airbnb.lottie.model.animatable.a aVarK3 = null;
                while (cVar.r()) {
                    switch (cVar.I(m.f14491a)) {
                        case 0:
                            strE4 = cVar.E();
                            break;
                        case 1:
                            cVar.d();
                            int iV3 = -1;
                            while (cVar.r()) {
                                int I4 = cVar.I(m.b);
                                if (I4 == 0) {
                                    iV3 = cVar.v();
                                } else if (I4 != 1) {
                                    cVar.M();
                                    cVar.P();
                                } else {
                                    aVarI = in.swiggy.android.widget.rxcards.viewmodels.rig.o.I(cVar, jVar, iV3);
                                }
                            }
                            cVar.k();
                            break;
                        case 2:
                            aVar3 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.J(cVar, jVar);
                            break;
                        case 3:
                            gradientType = cVar.v() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        case 4:
                            aVarK2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.K(cVar, jVar);
                            break;
                        case 5:
                            aVarK3 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.K(cVar, jVar);
                            break;
                        case 6:
                            fillType = cVar.v() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zS5 = cVar.s();
                            break;
                        default:
                            cVar.M();
                            cVar.P();
                            break;
                    }
                }
                if (aVar3 == null) {
                    aVar3 = new com.airbnb.lottie.model.animatable.a(Collections.singletonList(new com.airbnb.lottie.value.a(100)), 2);
                }
                dVar = new com.airbnb.lottie.model.content.d(strE4, gradientType, fillType, aVarI, aVar3, aVarK2, aVarK3, zS5);
                mVar = dVar;
                break;
            case "gr":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar5 = c0.f14468a;
                ArrayList arrayList = new ArrayList();
                String strE5 = null;
                while (cVar.r()) {
                    int I5 = cVar.I(c0.f14468a);
                    if (I5 == 0) {
                        strE5 = cVar.E();
                    } else if (I5 == 1) {
                        zS = cVar.s();
                    } else if (I5 != 2) {
                        cVar.P();
                    } else {
                        cVar.a();
                        while (cVar.r()) {
                            com.airbnb.lottie.model.content.b bVarA = a(cVar, jVar);
                            if (bVarA != null) {
                                arrayList.add(bVarA);
                            }
                        }
                        cVar.e();
                    }
                }
                nVar = new com.airbnb.lottie.model.content.n(strE5, arrayList, zS);
                mVar = nVar;
                break;
            case "gs":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar6 = n.f14504a;
                ArrayList arrayList2 = new ArrayList();
                boolean zS6 = false;
                float fU = 0.0f;
                com.airbnb.lottie.model.animatable.a aVar4 = null;
                String strE6 = null;
                GradientType gradientType2 = null;
                com.airbnb.lottie.model.animatable.a aVarI2 = null;
                com.airbnb.lottie.model.animatable.a aVarK4 = null;
                com.airbnb.lottie.model.animatable.a aVarK5 = null;
                com.airbnb.lottie.model.animatable.b bVarH = null;
                ShapeStroke$LineCapType shapeStroke$LineCapType = null;
                ShapeStroke$LineJoinType shapeStroke$LineJoinType = null;
                com.airbnb.lottie.model.animatable.b bVar = null;
                while (cVar.r()) {
                    switch (cVar.I(n.f14504a)) {
                        case 0:
                            strE6 = cVar.E();
                            break;
                        case 1:
                            cVar.d();
                            int iV4 = -1;
                            while (cVar.r()) {
                                int I6 = cVar.I(n.b);
                                if (I6 == 0) {
                                    iV4 = cVar.v();
                                } else if (I6 != 1) {
                                    cVar.M();
                                    cVar.P();
                                } else {
                                    aVarI2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.I(cVar, jVar, iV4);
                                }
                            }
                            cVar.k();
                            break;
                        case 2:
                            aVar4 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.J(cVar, jVar);
                            break;
                        case 3:
                            gradientType2 = cVar.v() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        case 4:
                            aVarK4 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.K(cVar, jVar);
                            break;
                        case 5:
                            aVarK5 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.K(cVar, jVar);
                            break;
                        case 6:
                            bVarH = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, true);
                            break;
                        case 7:
                            shapeStroke$LineCapType = ShapeStroke$LineCapType.values()[cVar.v() - 1];
                            break;
                        case 8:
                            shapeStroke$LineJoinType = ShapeStroke$LineJoinType.values()[cVar.v() - 1];
                            break;
                        case 9:
                            fU = (float) cVar.u();
                            break;
                        case 10:
                            zS6 = cVar.s();
                            break;
                        case 11:
                            cVar.a();
                            while (cVar.r()) {
                                cVar.d();
                                String strE7 = null;
                                com.airbnb.lottie.model.animatable.b bVarH2 = null;
                                while (cVar.r()) {
                                    int I7 = cVar.I(n.f14505c);
                                    if (I7 == 0) {
                                        strE7 = cVar.E();
                                    } else if (I7 != 1) {
                                        cVar.M();
                                        cVar.P();
                                    } else {
                                        bVarH2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, true);
                                    }
                                }
                                cVar.k();
                                if (strE7.equals("o")) {
                                    bVar = bVarH2;
                                } else if (strE7.equals(PayUAnalyticsConstant.PA_CT_DATA_PARAM) || strE7.equals("g")) {
                                    jVar.o = true;
                                    arrayList2.add(bVarH2);
                                }
                            }
                            cVar.e();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((com.airbnb.lottie.model.animatable.b) arrayList2.get(0));
                            }
                            break;
                        default:
                            cVar.M();
                            cVar.P();
                            break;
                    }
                }
                if (aVar4 == null) {
                    aVar4 = new com.airbnb.lottie.model.animatable.a(Collections.singletonList(new com.airbnb.lottie.value.a(100)), 2);
                }
                dVar = new com.airbnb.lottie.model.content.e(strE6, gradientType2, aVarI2, aVar4, aVarK4, aVarK5, bVarH, shapeStroke$LineCapType, shapeStroke$LineJoinType, fU, arrayList2, bVar, zS6);
                mVar = dVar;
                break;
            case "mm":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar7 = v.f14518a;
                MergePaths$MergePathsMode mergePaths$MergePathsModeForId = null;
                String strE8 = null;
                while (cVar.r()) {
                    int I8 = cVar.I(v.f14518a);
                    if (I8 == 0) {
                        strE8 = cVar.E();
                    } else if (I8 == 1) {
                        mergePaths$MergePathsModeForId = MergePaths$MergePathsMode.forId(cVar.v());
                    } else if (I8 != 2) {
                        cVar.M();
                        cVar.P();
                    } else {
                        zS = cVar.s();
                    }
                }
                com.airbnb.lottie.model.content.h hVar = new com.airbnb.lottie.model.content.h(strE8, mergePaths$MergePathsModeForId, zS);
                jVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                mVar = hVar;
                break;
            case "rc":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar8 = x.f14520a;
                boolean zS7 = false;
                String strE9 = null;
                com.airbnb.lottie.model.animatable.f fVarB2 = null;
                com.airbnb.lottie.model.animatable.a aVarK6 = null;
                com.airbnb.lottie.model.animatable.b bVarH3 = null;
                while (cVar.r()) {
                    int I9 = cVar.I(x.f14520a);
                    if (I9 == 0) {
                        strE9 = cVar.E();
                    } else if (I9 == 1) {
                        fVarB2 = a.b(cVar, jVar);
                    } else if (I9 == 2) {
                        aVarK6 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.K(cVar, jVar);
                    } else if (I9 == 3) {
                        bVarH3 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, true);
                    } else if (I9 != 4) {
                        cVar.P();
                    } else {
                        zS7 = cVar.s();
                    }
                }
                aVar = new com.airbnb.lottie.model.content.j(strE9, fVarB2, aVarK6, bVarH3, zS7);
                mVar = aVar;
                break;
            case "rd":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar9 = z.f14522a;
                String strE10 = null;
                com.airbnb.lottie.model.animatable.b bVarH4 = null;
                while (cVar.r()) {
                    int I10 = cVar.I(z.f14522a);
                    if (I10 == 0) {
                        strE10 = cVar.E();
                    } else if (I10 == 1) {
                        bVarH4 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, true);
                    } else if (I10 != 2) {
                        cVar.P();
                    } else {
                        zS = cVar.s();
                    }
                }
                if (zS) {
                    mVar = null;
                    break;
                } else {
                    mVar = new com.airbnb.lottie.model.content.k(strE10, bVarH4);
                    break;
                }
                break;
            case "rp":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar10 = y.f14521a;
                boolean zS8 = false;
                String strE11 = null;
                com.airbnb.lottie.model.animatable.b bVarH5 = null;
                com.airbnb.lottie.model.animatable.b bVarH6 = null;
                com.airbnb.lottie.model.animatable.e eVarC = null;
                while (cVar.r()) {
                    int I11 = cVar.I(y.f14521a);
                    if (I11 == 0) {
                        strE11 = cVar.E();
                    } else if (I11 == 1) {
                        bVarH5 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    } else if (I11 == 2) {
                        bVarH6 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    } else if (I11 == 3) {
                        eVarC = c.c(cVar, jVar);
                    } else if (I11 != 4) {
                        cVar.P();
                    } else {
                        zS8 = cVar.s();
                    }
                }
                aVar = new com.airbnb.lottie.model.content.j(strE11, bVarH5, bVarH6, eVarC, zS8);
                mVar = aVar;
                break;
            case "sh":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar11 = d0.f14470a;
                int iV5 = 0;
                boolean zS9 = false;
                com.airbnb.lottie.model.animatable.a aVar5 = null;
                String strE12 = null;
                while (cVar.r()) {
                    int I12 = cVar.I(d0.f14470a);
                    if (I12 == 0) {
                        strE12 = cVar.E();
                    } else if (I12 == 1) {
                        iV5 = cVar.v();
                    } else if (I12 == 2) {
                        aVar5 = new com.airbnb.lottie.model.animatable.a(r.a(cVar, jVar, com.airbnb.lottie.utils.k.c(), a0.f14463a, false), 5);
                    } else if (I12 != 3) {
                        cVar.P();
                    } else {
                        zS9 = cVar.s();
                    }
                }
                nVar = new com.airbnb.lottie.model.content.o(strE12, iV5, aVar5, zS9);
                mVar = nVar;
                break;
            case "sr":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar12 = w.f14519a;
                boolean z2 = iV == 3;
                boolean zS10 = false;
                String strE13 = null;
                PolystarShape$Type polystarShape$TypeForValue = null;
                com.airbnb.lottie.model.animatable.b bVarH7 = null;
                com.airbnb.lottie.model.animatable.f fVarB3 = null;
                com.airbnb.lottie.model.animatable.b bVarH8 = null;
                com.airbnb.lottie.model.animatable.b bVarH9 = null;
                com.airbnb.lottie.model.animatable.b bVarH10 = null;
                com.airbnb.lottie.model.animatable.b bVarH11 = null;
                com.airbnb.lottie.model.animatable.b bVarH12 = null;
                while (cVar.r()) {
                    switch (cVar.I(w.f14519a)) {
                        case 0:
                            strE13 = cVar.E();
                            break;
                        case 1:
                            polystarShape$TypeForValue = PolystarShape$Type.forValue(cVar.v());
                            break;
                        case 2:
                            bVarH7 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                            break;
                        case 3:
                            fVarB3 = a.b(cVar, jVar);
                            break;
                        case 4:
                            bVarH8 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                            break;
                        case 5:
                            bVarH10 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, true);
                            break;
                        case 6:
                            bVarH12 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                            break;
                        case 7:
                            bVarH9 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, true);
                            break;
                        case 8:
                            bVarH11 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                            break;
                        case 9:
                            zS10 = cVar.s();
                            break;
                        case 10:
                            z2 = cVar.v() == 3;
                            break;
                        default:
                            cVar.M();
                            cVar.P();
                            break;
                    }
                }
                aVar = new com.airbnb.lottie.model.content.i(strE13, polystarShape$TypeForValue, bVarH7, fVarB3, bVarH8, bVarH9, bVarH10, bVarH11, bVarH12, zS10, z2);
                mVar = aVar;
                break;
            case "st":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar13 = e0.f14472a;
                ArrayList arrayList3 = new ArrayList();
                boolean zS11 = false;
                float fU2 = 0.0f;
                com.airbnb.lottie.model.animatable.a aVar6 = null;
                ShapeStroke$LineCapType shapeStroke$LineCapType2 = null;
                ShapeStroke$LineJoinType shapeStroke$LineJoinType2 = null;
                String strE14 = null;
                com.airbnb.lottie.model.animatable.b bVar2 = null;
                com.airbnb.lottie.model.animatable.a aVarG2 = null;
                com.airbnb.lottie.model.animatable.b bVarH13 = null;
                while (cVar.r()) {
                    switch (cVar.I(e0.f14472a)) {
                        case 0:
                            strE14 = cVar.E();
                            break;
                        case 1:
                            aVarG2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.G(cVar, jVar);
                            break;
                        case 2:
                            bVarH13 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, true);
                            break;
                        case 3:
                            aVar6 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.J(cVar, jVar);
                            break;
                        case 4:
                            shapeStroke$LineCapType2 = ShapeStroke$LineCapType.values()[cVar.v() - 1];
                            break;
                        case 5:
                            shapeStroke$LineJoinType2 = ShapeStroke$LineJoinType.values()[cVar.v() - 1];
                            break;
                        case 6:
                            fU2 = (float) cVar.u();
                            break;
                        case 7:
                            zS11 = cVar.s();
                            break;
                        case 8:
                            cVar.a();
                            while (cVar.r()) {
                                cVar.d();
                                String strE15 = null;
                                com.airbnb.lottie.model.animatable.b bVarH14 = null;
                                while (cVar.r()) {
                                    int I13 = cVar.I(e0.b);
                                    if (I13 == 0) {
                                        strE15 = cVar.E();
                                    } else if (I13 != 1) {
                                        cVar.M();
                                        cVar.P();
                                    } else {
                                        bVarH14 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, true);
                                    }
                                }
                                cVar.k();
                                strE15.getClass();
                                switch (strE15) {
                                    case "d":
                                    case "g":
                                        jVar.o = true;
                                        arrayList3.add(bVarH14);
                                        break;
                                    case "o":
                                        bVar2 = bVarH14;
                                        break;
                                }
                            }
                            cVar.e();
                            if (arrayList3.size() == 1) {
                                arrayList3.add((com.airbnb.lottie.model.animatable.b) arrayList3.get(0));
                            }
                            break;
                        default:
                            cVar.P();
                            break;
                    }
                }
                if (aVar6 == null) {
                    aVar6 = new com.airbnb.lottie.model.animatable.a(Collections.singletonList(new com.airbnb.lottie.value.a(100)), 2);
                }
                com.airbnb.lottie.model.animatable.a aVar7 = aVar6;
                if (shapeStroke$LineCapType2 == null) {
                    shapeStroke$LineCapType2 = ShapeStroke$LineCapType.BUTT;
                }
                ShapeStroke$LineCapType shapeStroke$LineCapType3 = shapeStroke$LineCapType2;
                if (shapeStroke$LineJoinType2 == null) {
                    shapeStroke$LineJoinType2 = ShapeStroke$LineJoinType.MITER;
                }
                mVar = new com.airbnb.lottie.model.content.q(strE14, bVar2, arrayList3, aVarG2, aVar7, bVarH13, shapeStroke$LineCapType3, shapeStroke$LineJoinType2, fU2, zS11);
                break;
            case "tm":
                in.swiggy.android.widget.compact.item.compose.factory.j jVar14 = f0.f14479a;
                boolean zS12 = false;
                String strE16 = null;
                ShapeTrimPath$Type shapeTrimPath$TypeForId = null;
                com.airbnb.lottie.model.animatable.b bVarH15 = null;
                com.airbnb.lottie.model.animatable.b bVarH16 = null;
                com.airbnb.lottie.model.animatable.b bVarH17 = null;
                while (cVar.r()) {
                    int I14 = cVar.I(f0.f14479a);
                    if (I14 == 0) {
                        bVarH15 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    } else if (I14 == 1) {
                        bVarH16 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    } else if (I14 == 2) {
                        bVarH17 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                    } else if (I14 == 3) {
                        strE16 = cVar.E();
                    } else if (I14 == 4) {
                        shapeTrimPath$TypeForId = ShapeTrimPath$Type.forId(cVar.v());
                    } else if (I14 != 5) {
                        cVar.P();
                    } else {
                        zS12 = cVar.s();
                    }
                }
                aVar = new com.airbnb.lottie.model.content.j(strE16, shapeTrimPath$TypeForId, bVarH15, bVarH16, bVarH17, zS12);
                mVar = aVar;
                break;
            case "tr":
                mVar = c.c(cVar, jVar);
                break;
            default:
                com.airbnb.lottie.utils.d.b("Unknown shape type ".concat(strE));
                mVar = null;
                break;
        }
        while (cVar.r()) {
            cVar.P();
        }
        cVar.k();
        return mVar;
    }
}
