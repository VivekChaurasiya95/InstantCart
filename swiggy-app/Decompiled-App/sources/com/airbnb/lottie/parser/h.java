package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData$Justification;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f14481a = new h();
    public static final in.swiggy.android.widget.compact.item.compose.factory.j b = in.swiggy.android.widget.compact.item.compose.factory.j.m("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // com.airbnb.lottie.parser.g0
    public final Object a(com.airbnb.lottie.parser.moshi.a aVar, float f2) {
        DocumentData$Justification documentData$Justification = DocumentData$Justification.CENTER;
        aVar.d();
        String strE = null;
        float fU = 0.0f;
        float fU2 = 0.0f;
        float fU3 = 0.0f;
        float fU4 = 0.0f;
        int iV = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zS = true;
        String strE2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (aVar.r()) {
            switch (aVar.I(b)) {
                case 0:
                    strE = aVar.E();
                    break;
                case 1:
                    strE2 = aVar.E();
                    break;
                case 2:
                    fU = (float) aVar.u();
                    break;
                case 3:
                    int iV2 = aVar.v();
                    DocumentData$Justification documentData$Justification2 = DocumentData$Justification.CENTER;
                    documentData$Justification = (iV2 <= documentData$Justification2.ordinal() && iV2 >= 0) ? DocumentData$Justification.values()[iV2] : documentData$Justification2;
                    break;
                case 4:
                    iV = aVar.v();
                    break;
                case 5:
                    fU2 = (float) aVar.u();
                    break;
                case 6:
                    fU3 = (float) aVar.u();
                    break;
                case 7:
                    iA = p.a(aVar);
                    break;
                case 8:
                    iA2 = p.a(aVar);
                    break;
                case 9:
                    fU4 = (float) aVar.u();
                    break;
                case 10:
                    zS = aVar.s();
                    break;
                case 11:
                    aVar.a();
                    pointF = new PointF(((float) aVar.u()) * f2, ((float) aVar.u()) * f2);
                    aVar.e();
                    break;
                case 12:
                    aVar.a();
                    pointF2 = new PointF(((float) aVar.u()) * f2, ((float) aVar.u()) * f2);
                    aVar.e();
                    break;
                default:
                    aVar.M();
                    aVar.P();
                    break;
            }
        }
        aVar.k();
        com.airbnb.lottie.model.b bVar = new com.airbnb.lottie.model.b();
        bVar.f14332a = strE;
        bVar.b = strE2;
        bVar.f14333c = fU;
        bVar.f14334d = documentData$Justification;
        bVar.f14335e = iV;
        bVar.f14336f = fU2;
        bVar.f14337g = fU3;
        bVar.f14338h = iA;
        bVar.f14339i = iA2;
        bVar.f14340j = fU4;
        bVar.f14341k = zS;
        bVar.f14342l = pointF;
        bVar.f14343m = pointF2;
        return bVar;
    }
}
