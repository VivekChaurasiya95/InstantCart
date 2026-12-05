package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.view.animation.Interpolator;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask$MaskMode;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.ArrayList;
import java.util.Collections;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.compose.factory.j f14513a = in.swiggy.android.widget.compact.item.compose.factory.j.m("nm", "ind", CLConstants.LABEL_REF_ID, "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");
    public static final in.swiggy.android.widget.compact.item.compose.factory.j b = in.swiggy.android.widget.compact.item.compose.factory.j.m(PayUAnalyticsConstant.PA_CT_DATA_PARAM, "a");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.compose.factory.j f14514c = in.swiggy.android.widget.compact.item.compose.factory.j.m("ty", "nm");

    /* JADX WARN: Code duplicated, block: B:196:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:198:0x03b0  */
    public static com.airbnb.lottie.model.layer.f a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        boolean z;
        String str;
        boolean z2;
        float f2;
        Float f3;
        TextRangeUnits textRangeUnits;
        Float f4;
        com.airbnb.lottie.model.animatable.b bVar;
        com.airbnb.lottie.model.animatable.b bVar2;
        com.airbnb.lottie.model.animatable.b bVar3;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Float fValueOf2 = Float.valueOf(1.0f);
        Layer$MatteType layer$MatteType = Layer$MatteType.NONE;
        LBlendMode lBlendMode = LBlendMode.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        cVar.d();
        boolean z3 = false;
        Layer$MatteType layer$MatteType2 = layer$MatteType;
        LBlendMode lBlendMode2 = lBlendMode;
        float fU = 0.0f;
        float fU2 = 0.0f;
        float fU3 = 0.0f;
        float fU4 = 0.0f;
        float fU5 = 0.0f;
        boolean z4 = false;
        int iC = 0;
        int iC2 = 0;
        int color = 0;
        boolean zS = false;
        com.airbnb.lottie.model.animatable.e eVarC = null;
        Layer$LayerType layer$LayerType = null;
        String strE = null;
        com.google.android.gms.auth.api.signin.internal.h hVar = null;
        androidx.camera.core.imagecapture.k kVar = null;
        com.airbnb.lottie.model.animatable.a aVar = null;
        in.swiggy.android.web.intentChooser.b bVar4 = null;
        com.airbnb.lottie.model.animatable.b bVarH = null;
        float fU6 = 1.0f;
        long jV = 0;
        String strE2 = null;
        String strE3 = "UNSET";
        long jV2 = -1;
        while (cVar.r()) {
            boolean z5 = true;
            switch (cVar.I(f14513a)) {
                case 0:
                    strE3 = cVar.E();
                    strE2 = strE2;
                    break;
                case 1:
                    jV = cVar.v();
                    strE2 = strE2;
                    fValueOf = fValueOf;
                    break;
                case 2:
                    strE = cVar.E();
                    strE2 = strE2;
                    break;
                case 3:
                    fValueOf = fValueOf;
                    str = strE2;
                    z2 = z3;
                    f2 = fU6;
                    int iV = cVar.v();
                    layer$LayerType = Layer$LayerType.UNKNOWN;
                    if (iV < layer$LayerType.ordinal()) {
                        layer$LayerType = Layer$LayerType.values()[iV];
                    }
                    z3 = z2;
                    strE2 = str;
                    fU6 = f2;
                    fValueOf = fValueOf;
                    break;
                case 4:
                    jV2 = cVar.v();
                    strE2 = strE2;
                    fValueOf = fValueOf;
                    break;
                case 5:
                    iC = (int) (com.airbnb.lottie.utils.k.c() * cVar.v());
                    strE2 = strE2;
                    fValueOf = fValueOf;
                    break;
                case 6:
                    iC2 = (int) (com.airbnb.lottie.utils.k.c() * cVar.v());
                    strE2 = strE2;
                    fValueOf = fValueOf;
                    break;
                case 7:
                    color = Color.parseColor(cVar.E());
                    strE2 = strE2;
                    fValueOf = fValueOf;
                    break;
                case 8:
                    eVarC = c.c(cVar, jVar);
                    strE2 = strE2;
                    break;
                case 9:
                    fValueOf = fValueOf;
                    str = strE2;
                    z2 = z3;
                    f2 = fU6;
                    int iV2 = cVar.v();
                    if (iV2 >= Layer$MatteType.values().length) {
                        jVar.a("Unsupported matte type: " + iV2);
                    } else {
                        layer$MatteType2 = Layer$MatteType.values()[iV2];
                        int i2 = s.f14512a[layer$MatteType2.ordinal()];
                        if (i2 == 1) {
                            jVar.a("Unsupported matte type: Luma");
                        } else if (i2 == 2) {
                            jVar.a("Unsupported matte type: Luma Inverted");
                        }
                        jVar.p++;
                    }
                    z3 = z2;
                    strE2 = str;
                    fU6 = f2;
                    fValueOf = fValueOf;
                    break;
                case 10:
                    fValueOf = fValueOf;
                    f2 = fU6;
                    cVar.a();
                    while (cVar.r()) {
                        cVar.d();
                        Mask$MaskMode mask$MaskMode = null;
                        com.airbnb.lottie.model.animatable.a aVar2 = null;
                        com.airbnb.lottie.model.animatable.a aVarJ = null;
                        boolean zS2 = false;
                        while (cVar.r()) {
                            String strX = cVar.X();
                            strX.getClass();
                            switch (strX) {
                                case "o":
                                    strE2 = strE2;
                                    aVarJ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.J(cVar, jVar);
                                    break;
                                case "pt":
                                    strE2 = strE2;
                                    aVar2 = new com.airbnb.lottie.model.animatable.a(r.a(cVar, jVar, com.airbnb.lottie.utils.k.c(), a0.f14463a, false), 5);
                                    break;
                                case "inv":
                                    zS2 = cVar.s();
                                    break;
                                case "mode":
                                    String strE4 = cVar.E();
                                    strE4.getClass();
                                    switch (strE4) {
                                        case "a":
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_ADD;
                                            break;
                                        case "i":
                                            jVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_INTERSECT;
                                            break;
                                        case "n":
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_NONE;
                                            break;
                                        case "s":
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_SUBTRACT;
                                            break;
                                        default:
                                            com.airbnb.lottie.utils.d.b("Unknown mask mode " + strX + ". Defaulting to Add.");
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_ADD;
                                            break;
                                    }
                                    break;
                                default:
                                    cVar.P();
                                    break;
                            }
                            strE2 = strE2;
                        }
                        cVar.k();
                        arrayList.add(new com.airbnb.lottie.model.content.g(mask$MaskMode, aVar2, aVarJ, zS2));
                        strE2 = strE2;
                    }
                    str = strE2;
                    z2 = false;
                    jVar.p += arrayList.size();
                    cVar.e();
                    z3 = z2;
                    strE2 = str;
                    fU6 = f2;
                    fValueOf = fValueOf;
                    break;
                case 11:
                    fValueOf = fValueOf;
                    f2 = fU6;
                    cVar.a();
                    while (cVar.r()) {
                        com.airbnb.lottie.model.content.b bVarA = g.a(cVar, jVar);
                        if (bVarA != null) {
                            arrayList2.add(bVarA);
                        }
                    }
                    cVar.e();
                    str = strE2;
                    z2 = false;
                    z3 = z2;
                    strE2 = str;
                    fU6 = f2;
                    fValueOf = fValueOf;
                    break;
                case 12:
                    f3 = fValueOf;
                    cVar.d();
                    while (cVar.r()) {
                        int I = cVar.I(b);
                        if (I == 0) {
                            aVar = new com.airbnb.lottie.model.animatable.a(r.a(cVar, jVar, com.airbnb.lottie.utils.k.c(), h.f14481a, false), 6);
                        } else if (I != 1) {
                            cVar.M();
                            cVar.P();
                        } else {
                            cVar.a();
                            if (cVar.r()) {
                                in.swiggy.android.widget.compact.item.compose.factory.j jVar2 = b.f14464a;
                                cVar.d();
                                androidx.camera.core.imagecapture.k kVar2 = null;
                                androidx.appcompat.view.f fVar = null;
                                while (cVar.r()) {
                                    int I2 = cVar.I(b.f14464a);
                                    if (I2 != 0) {
                                        boolean z6 = true;
                                        if (I2 != 1) {
                                            cVar.M();
                                            cVar.P();
                                        } else {
                                            cVar.d();
                                            com.airbnb.lottie.model.animatable.a aVarG = null;
                                            com.airbnb.lottie.model.animatable.a aVarG2 = null;
                                            com.airbnb.lottie.model.animatable.b bVarH2 = null;
                                            com.airbnb.lottie.model.animatable.b bVarH3 = null;
                                            com.airbnb.lottie.model.animatable.a aVarJ2 = null;
                                            while (cVar.r()) {
                                                int I3 = cVar.I(b.f14465c);
                                                if (I3 == 0) {
                                                    aVarG = in.swiggy.android.widget.rxcards.viewmodels.rig.o.G(cVar, jVar);
                                                } else if (I3 == z6) {
                                                    aVarG2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.G(cVar, jVar);
                                                } else if (I3 == 2) {
                                                    bVarH2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, z6);
                                                } else if (I3 == 3) {
                                                    bVarH3 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, z6);
                                                } else if (I3 != 4) {
                                                    cVar.M();
                                                    cVar.P();
                                                } else {
                                                    aVarJ2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.J(cVar, jVar);
                                                }
                                                z6 = true;
                                            }
                                            cVar.k();
                                            kVar2 = new androidx.camera.core.imagecapture.k(aVarG, aVarG2, bVarH2, bVarH3, aVarJ2, 7);
                                        }
                                    } else {
                                        cVar.d();
                                        com.airbnb.lottie.model.animatable.a aVar3 = null;
                                        com.airbnb.lottie.model.animatable.a aVarJ3 = null;
                                        com.airbnb.lottie.model.animatable.a aVarJ4 = null;
                                        TextRangeUnits textRangeUnits2 = null;
                                        while (cVar.r()) {
                                            int I4 = cVar.I(b.b);
                                            if (I4 != 0) {
                                                int i3 = 1;
                                                if (I4 == 1) {
                                                    aVarJ3 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.J(cVar, jVar);
                                                } else if (I4 == 2) {
                                                    aVarJ4 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.J(cVar, jVar);
                                                } else if (I4 != 3) {
                                                    cVar.M();
                                                    cVar.P();
                                                } else {
                                                    int iV3 = cVar.v();
                                                    if (iV3 == 1) {
                                                        if (iV3 == i3) {
                                                            textRangeUnits = TextRangeUnits.PERCENT;
                                                        } else {
                                                            textRangeUnits = TextRangeUnits.INDEX;
                                                        }
                                                        textRangeUnits2 = textRangeUnits;
                                                    } else if (iV3 != 2) {
                                                        jVar.a("Unsupported text range units: " + iV3);
                                                        textRangeUnits2 = TextRangeUnits.INDEX;
                                                    } else {
                                                        i3 = 1;
                                                        if (iV3 == i3) {
                                                            textRangeUnits = TextRangeUnits.PERCENT;
                                                        } else {
                                                            textRangeUnits = TextRangeUnits.INDEX;
                                                        }
                                                        textRangeUnits2 = textRangeUnits;
                                                    }
                                                }
                                            } else {
                                                aVar3 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.J(cVar, jVar);
                                            }
                                        }
                                        cVar.k();
                                        if (aVar3 == null && aVarJ3 != null) {
                                            aVar3 = new com.airbnb.lottie.model.animatable.a(Collections.singletonList(new com.airbnb.lottie.value.a(0)), 2);
                                        }
                                        fVar = new androidx.appcompat.view.f(aVar3, aVarJ3, aVarJ4, textRangeUnits2, 9);
                                    }
                                }
                                cVar.k();
                                bVar4 = new in.swiggy.android.web.intentChooser.b(5, kVar2, fVar);
                            }
                            while (cVar.r()) {
                                cVar.P();
                            }
                            cVar.e();
                        }
                    }
                    cVar.k();
                    fU6 = fU6;
                    fValueOf = f3;
                    z3 = false;
                    break;
                case 13:
                    cVar.a();
                    ArrayList arrayList3 = new ArrayList();
                    while (cVar.r()) {
                        cVar.d();
                        while (cVar.r()) {
                            int I5 = cVar.I(f14514c);
                            if (I5 == 0) {
                                int iV4 = cVar.v();
                                if (iV4 == 29) {
                                    in.swiggy.android.widget.compact.item.compose.factory.j jVar3 = d.f14469a;
                                    hVar = null;
                                    while (cVar.r()) {
                                        if (cVar.I(d.f14469a) != 0) {
                                            cVar.M();
                                            cVar.P();
                                        } else {
                                            cVar.a();
                                            while (cVar.r()) {
                                                cVar.d();
                                                boolean z7 = false;
                                                com.google.android.gms.auth.api.signin.internal.h hVar2 = null;
                                                while (cVar.r()) {
                                                    int I6 = cVar.I(d.b);
                                                    if (I6 == 0) {
                                                        z7 = cVar.v() == 0;
                                                    } else if (I6 != z5) {
                                                        cVar.M();
                                                        cVar.P();
                                                    } else if (z7) {
                                                        hVar2 = new com.google.android.gms.auth.api.signin.internal.h(in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, z5), 20);
                                                    } else {
                                                        cVar.P();
                                                    }
                                                    z5 = true;
                                                }
                                                cVar.k();
                                                if (hVar2 != null) {
                                                    hVar = hVar2;
                                                }
                                                z5 = true;
                                            }
                                            cVar.e();
                                            z5 = true;
                                        }
                                    }
                                } else {
                                    if (iV4 == 25) {
                                        i iVar = new i();
                                        while (cVar.r()) {
                                            if (cVar.I(i.f14482f) != 0) {
                                                cVar.M();
                                                cVar.P();
                                            } else {
                                                cVar.a();
                                                while (cVar.r()) {
                                                    cVar.d();
                                                    String strE5 = "";
                                                    while (cVar.r()) {
                                                        int I7 = cVar.I(i.f14483g);
                                                        if (I7 == 0) {
                                                            strE5 = cVar.E();
                                                        } else if (I7 == 1) {
                                                            strE5.getClass();
                                                            switch (strE5) {
                                                                case "Distance":
                                                                    iVar.f14486d = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, true);
                                                                    break;
                                                                case "Opacity":
                                                                    iVar.b = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                                                                    break;
                                                                case "Direction":
                                                                    iVar.f14485c = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, false);
                                                                    break;
                                                                case "Shadow Color":
                                                                    iVar.f14484a = in.swiggy.android.widget.rxcards.viewmodels.rig.o.G(cVar, jVar);
                                                                    break;
                                                                case "Softness":
                                                                    iVar.f14487e = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, true);
                                                                    break;
                                                                default:
                                                                    cVar.P();
                                                                    break;
                                                            }
                                                        } else {
                                                            cVar.M();
                                                            cVar.P();
                                                        }
                                                    }
                                                    cVar.k();
                                                }
                                                cVar.e();
                                            }
                                        }
                                        com.airbnb.lottie.model.animatable.a aVar4 = iVar.f14484a;
                                        if (aVar4 == null || (bVar = iVar.b) == null || (bVar2 = iVar.f14485c) == null) {
                                            f4 = fValueOf;
                                        } else {
                                            f4 = fValueOf;
                                            com.airbnb.lottie.model.animatable.b bVar5 = iVar.f14486d;
                                            if (bVar5 != null && (bVar3 = iVar.f14487e) != null) {
                                                kVar = new androidx.camera.core.imagecapture.k(aVar4, bVar, bVar2, bVar5, bVar3, 8);
                                            }
                                        }
                                        kVar = null;
                                    }
                                    fValueOf = f4;
                                    z5 = true;
                                }
                            } else if (I5 != z5) {
                                cVar.M();
                                cVar.P();
                            } else {
                                arrayList3.add(cVar.E());
                            }
                            f4 = fValueOf;
                            fValueOf = f4;
                            z5 = true;
                        }
                        cVar.k();
                        z5 = true;
                    }
                    f3 = fValueOf;
                    cVar.e();
                    jVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fU6 = fU6;
                    fValueOf = f3;
                    z3 = false;
                    break;
                case 14:
                    fU6 = (float) cVar.u();
                    z3 = false;
                    break;
                case 15:
                    fU5 = (float) cVar.u();
                    z3 = false;
                    break;
                case 16:
                    fU3 = (float) (cVar.u() * ((double) com.airbnb.lottie.utils.k.c()));
                    fU6 = fU6;
                    z3 = false;
                    break;
                case 17:
                    fU4 = (float) (cVar.u() * ((double) com.airbnb.lottie.utils.k.c()));
                    fU6 = fU6;
                    z3 = false;
                    break;
                case 18:
                    fU = (float) cVar.u();
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    fU2 = (float) cVar.u();
                    break;
                case 20:
                    bVarH = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, z3);
                    break;
                case 21:
                    strE2 = cVar.E();
                    break;
                case 22:
                    zS = cVar.s();
                    break;
                case 23:
                    z4 = cVar.v() != 1 ? z3 : true;
                    break;
                case 24:
                    int iV5 = cVar.v();
                    if (iV5 < LBlendMode.values().length) {
                        lBlendMode2 = LBlendMode.values()[iV5];
                    } else {
                        jVar.a("Unsupported Blend Mode: " + iV5);
                        lBlendMode2 = LBlendMode.NORMAL;
                    }
                    break;
                default:
                    cVar.M();
                    cVar.P();
                    fValueOf = fValueOf;
                    str = strE2;
                    z2 = z3;
                    f2 = fU6;
                    z3 = z2;
                    strE2 = str;
                    fU6 = f2;
                    fValueOf = fValueOf;
                    break;
            }
        }
        Float f5 = fValueOf;
        String str2 = strE2;
        float f6 = fU6;
        cVar.k();
        ArrayList arrayList4 = new ArrayList();
        if (fU > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            z = z4;
            arrayList4.add(new com.airbnb.lottie.value.a(jVar, f5, f5, (Interpolator) null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.valueOf(fU)));
        } else {
            z = z4;
        }
        if (fU2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fU2 = jVar.f14301m;
        }
        arrayList4.add(new com.airbnb.lottie.value.a(jVar, fValueOf2, fValueOf2, (Interpolator) null, fU, Float.valueOf(fU2)));
        arrayList4.add(new com.airbnb.lottie.value.a(jVar, f5, f5, (Interpolator) null, fU2, Float.valueOf(Float.MAX_VALUE)));
        if (strE3.endsWith(".ai") || "ai".equals(str2)) {
            jVar.a("Convert your Illustrator layers to shape layers.");
        }
        if (z) {
            com.airbnb.lottie.model.animatable.e eVar = eVarC == null ? new com.airbnb.lottie.model.animatable.e() : eVarC;
            eVar.f14331m = z;
            eVarC = eVar;
        }
        return new com.airbnb.lottie.model.layer.f(arrayList2, jVar, strE3, jV, layer$LayerType, jV2, strE, arrayList, eVarC, iC, iC2, color, f6, fU5, fU3, fU4, aVar, bVar4, arrayList4, layer$MatteType2, bVarH, zS, hVar, kVar, lBlendMode2);
    }
}
