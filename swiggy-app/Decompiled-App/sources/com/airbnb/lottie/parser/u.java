package com.airbnb.lottie.parser;

import android.graphics.Rect;
import androidx.collection.a1;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.compose.factory.j f14515a = in.swiggy.android.widget.compact.item.compose.factory.j.m("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static final in.swiggy.android.widget.compact.item.compose.factory.j b = in.swiggy.android.widget.compact.item.compose.factory.j.m("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.compose.factory.j f14516c = in.swiggy.android.widget.compact.item.compose.factory.j.m("list");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.compose.factory.j f14517d = in.swiggy.android.widget.compact.item.compose.factory.j.m("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0045. Please report as an issue. */
    public static com.airbnb.lottie.j a(com.airbnb.lottie.parser.moshi.c cVar) throws JsonEncodingException, EOFException {
        com.airbnb.lottie.j jVar;
        int i2;
        float f2;
        com.airbnb.lottie.j jVar2;
        float f3;
        float f4;
        float fC = com.airbnb.lottie.utils.k.c();
        androidx.collection.u uVar = new androidx.collection.u((Object) null);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        a1 a1Var = new a1(0);
        com.airbnb.lottie.j jVar3 = new com.airbnb.lottie.j();
        cVar.d();
        int iU = 0;
        int iU2 = 0;
        float fU = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fU2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fU3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        while (cVar.r()) {
            switch (cVar.I(f14515a)) {
                case 0:
                    iU = (int) cVar.u();
                    jVar3 = jVar3;
                    break;
                case 1:
                    iU2 = (int) cVar.u();
                    jVar3 = jVar3;
                    break;
                case 2:
                    fU2 = (float) cVar.u();
                    jVar3 = jVar3;
                    break;
                case 3:
                    fU = ((float) cVar.u()) - 0.01f;
                    jVar3 = jVar3;
                    fC = fC;
                    break;
                case 4:
                    fU3 = (float) cVar.u();
                    jVar3 = jVar3;
                    fC = fC;
                    break;
                case 5:
                    fC = fC;
                    jVar = jVar3;
                    i2 = iU2;
                    f2 = fU2;
                    String[] strArrSplit = cVar.E().split("\\.");
                    int i3 = Integer.parseInt(strArrSplit[0]);
                    int i4 = Integer.parseInt(strArrSplit[1]);
                    int i5 = Integer.parseInt(strArrSplit[2]);
                    if (i3 < 4 || (i3 <= 4 && (i4 < 4 || (i4 <= 4 && i5 < 0)))) {
                        jVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    jVar3 = jVar;
                    iU2 = i2;
                    fU2 = f2;
                    fC = fC;
                    break;
                case 6:
                    fC = fC;
                    com.airbnb.lottie.j jVar4 = jVar3;
                    i2 = iU2;
                    f2 = fU2;
                    cVar.a();
                    int i6 = 0;
                    while (cVar.r()) {
                        com.airbnb.lottie.j jVar5 = jVar4;
                        com.airbnb.lottie.model.layer.f fVarA = t.a(cVar, jVar5);
                        if (fVarA.f14440e == Layer$LayerType.IMAGE) {
                            i6++;
                        }
                        arrayList.add(fVarA);
                        uVar.f(fVarA.f14439d, fVarA);
                        if (i6 > 4) {
                            com.airbnb.lottie.utils.d.b("You have " + i6 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                        jVar4 = jVar5;
                    }
                    jVar = jVar4;
                    cVar.e();
                    jVar3 = jVar;
                    iU2 = i2;
                    fU2 = f2;
                    fC = fC;
                    break;
                case 7:
                    fC = fC;
                    i2 = iU2;
                    f2 = fU2;
                    cVar.a();
                    while (cVar.r()) {
                        ArrayList arrayList3 = new ArrayList();
                        androidx.collection.u uVar2 = new androidx.collection.u((Object) null);
                        cVar.d();
                        String strE = null;
                        String strE2 = null;
                        String strE3 = null;
                        int iV = 0;
                        int iV2 = 0;
                        while (cVar.r()) {
                            int I = cVar.I(b);
                            if (I != 0) {
                                if (I == 1) {
                                    cVar.a();
                                    while (cVar.r()) {
                                        com.airbnb.lottie.model.layer.f fVarA2 = t.a(cVar, jVar3);
                                        uVar2.f(fVarA2.f14439d, fVarA2);
                                        arrayList3.add(fVarA2);
                                        jVar3 = jVar3;
                                    }
                                    jVar2 = jVar3;
                                    cVar.e();
                                } else if (I == 2) {
                                    iV = cVar.v();
                                } else if (I == 3) {
                                    iV2 = cVar.v();
                                } else if (I == 4) {
                                    strE2 = cVar.E();
                                } else if (I != 5) {
                                    cVar.M();
                                    cVar.P();
                                    jVar2 = jVar3;
                                } else {
                                    strE3 = cVar.E();
                                }
                                jVar3 = jVar2;
                            } else {
                                strE = cVar.E();
                            }
                        }
                        com.airbnb.lottie.j jVar6 = jVar3;
                        cVar.k();
                        if (strE2 != null) {
                            map2.put(strE, new com.airbnb.lottie.y(strE, strE2, iV, iV2, strE3));
                        } else {
                            map.put(strE, arrayList3);
                        }
                        jVar3 = jVar6;
                    }
                    cVar.e();
                    jVar = jVar3;
                    jVar3 = jVar;
                    iU2 = i2;
                    fU2 = f2;
                    fC = fC;
                    break;
                case 8:
                    fC = fC;
                    i2 = iU2;
                    float f5 = fU2;
                    cVar.d();
                    while (cVar.r()) {
                        if (cVar.I(f14516c) != 0) {
                            cVar.M();
                            cVar.P();
                        } else {
                            cVar.a();
                            while (cVar.r()) {
                                in.swiggy.android.widget.compact.item.compose.factory.j jVar7 = k.f14489a;
                                cVar.d();
                                String strE4 = null;
                                String strE5 = null;
                                String strE6 = null;
                                while (cVar.r()) {
                                    int I2 = cVar.I(k.f14489a);
                                    if (I2 != 0) {
                                        float f6 = f5;
                                        if (I2 == 1) {
                                            strE5 = cVar.E();
                                        } else if (I2 == 2) {
                                            strE6 = cVar.E();
                                        } else if (I2 != 3) {
                                            cVar.M();
                                            cVar.P();
                                        } else {
                                            cVar.u();
                                        }
                                        f5 = f6;
                                    } else {
                                        strE4 = cVar.E();
                                    }
                                }
                                cVar.k();
                                map3.put(strE5, new com.airbnb.lottie.model.c(strE4, strE5, strE6));
                                f5 = f5;
                            }
                            cVar.e();
                        }
                    }
                    f2 = f5;
                    cVar.k();
                    jVar = jVar3;
                    jVar3 = jVar;
                    iU2 = i2;
                    fU2 = f2;
                    fC = fC;
                    break;
                case 9:
                    fC = fC;
                    i2 = iU2;
                    f3 = fU2;
                    cVar.a();
                    while (cVar.r()) {
                        in.swiggy.android.widget.compact.item.compose.factory.j jVar8 = j.f14488a;
                        ArrayList arrayList4 = new ArrayList();
                        cVar.d();
                        double dU = 0.0d;
                        char cCharAt = 0;
                        String strE7 = null;
                        String strE8 = null;
                        while (cVar.r()) {
                            int I3 = cVar.I(j.f14488a);
                            if (I3 == 0) {
                                cCharAt = cVar.E().charAt(0);
                            } else if (I3 == 1) {
                                cVar.u();
                            } else if (I3 == 2) {
                                dU = cVar.u();
                            } else if (I3 == 3) {
                                strE7 = cVar.E();
                            } else if (I3 == 4) {
                                strE8 = cVar.E();
                            } else if (I3 != 5) {
                                cVar.M();
                                cVar.P();
                            } else {
                                cVar.d();
                                while (cVar.r()) {
                                    if (cVar.I(j.b) != 0) {
                                        cVar.M();
                                        cVar.P();
                                    } else {
                                        cVar.a();
                                        while (cVar.r()) {
                                            arrayList4.add((com.airbnb.lottie.model.content.n) g.a(cVar, jVar3));
                                        }
                                        cVar.e();
                                    }
                                }
                                cVar.k();
                            }
                        }
                        cVar.k();
                        com.airbnb.lottie.model.d dVar = new com.airbnb.lottie.model.d(arrayList4, cCharAt, dU, strE7, strE8);
                        a1Var.d(dVar.hashCode(), dVar);
                    }
                    cVar.e();
                    f2 = f3;
                    jVar = jVar3;
                    jVar3 = jVar;
                    iU2 = i2;
                    fU2 = f2;
                    fC = fC;
                    break;
                case 10:
                    cVar.a();
                    while (cVar.r()) {
                        cVar.d();
                        String strE9 = null;
                        float fU4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fU5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        while (cVar.r()) {
                            int I4 = cVar.I(f14517d);
                            if (I4 != 0) {
                                f4 = fC;
                                if (I4 == 1) {
                                    fU2 = fU2;
                                    fU4 = (float) cVar.u();
                                } else if (I4 != 2) {
                                    cVar.M();
                                    cVar.P();
                                } else {
                                    fU2 = fU2;
                                    fU5 = (float) cVar.u();
                                }
                                iU2 = iU2;
                            } else {
                                f4 = fC;
                                strE9 = cVar.E();
                            }
                            fC = f4;
                        }
                        cVar.k();
                        arrayList2.add(new com.airbnb.lottie.model.h(strE9, fU4, fU5));
                        fU2 = fU2;
                        iU2 = iU2;
                        fC = fC;
                    }
                    fC = fC;
                    i2 = iU2;
                    f3 = fU2;
                    cVar.e();
                    f2 = f3;
                    jVar = jVar3;
                    jVar3 = jVar;
                    iU2 = i2;
                    fU2 = f2;
                    fC = fC;
                    break;
                default:
                    cVar.M();
                    cVar.P();
                    fC = fC;
                    jVar = jVar3;
                    i2 = iU2;
                    f2 = fU2;
                    jVar3 = jVar;
                    iU2 = i2;
                    fU2 = f2;
                    fC = fC;
                    break;
            }
        }
        float f7 = fC;
        com.airbnb.lottie.j jVar9 = jVar3;
        Rect rect = new Rect(0, 0, (int) (iU * f7), (int) (iU2 * f7));
        float fC2 = com.airbnb.lottie.utils.k.c();
        jVar9.f14299k = rect;
        jVar9.f14300l = fU2;
        jVar9.f14301m = fU;
        jVar9.n = fU3;
        jVar9.f14298j = arrayList;
        jVar9.f14297i = uVar;
        jVar9.f14291c = map;
        jVar9.f14292d = map2;
        jVar9.f14293e = fC2;
        jVar9.f14296h = a1Var;
        jVar9.f14294f = map3;
        jVar9.f14295g = arrayList2;
        return jVar9;
    }
}
