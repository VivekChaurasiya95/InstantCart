package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f14463a = new a0();
    public static final in.swiggy.android.widget.compact.item.compose.factory.j b = in.swiggy.android.widget.compact.item.compose.factory.j.m("c", "v", "i", "o");

    @Override // com.airbnb.lottie.parser.g0
    public final Object a(com.airbnb.lottie.parser.moshi.a aVar, float f2) {
        if (aVar.G() == JsonReader$Token.BEGIN_ARRAY) {
            aVar.a();
        }
        aVar.d();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zS = false;
        while (aVar.r()) {
            int I = aVar.I(b);
            if (I == 0) {
                zS = aVar.s();
            } else if (I == 1) {
                arrayListC = p.c(aVar, f2);
            } else if (I == 2) {
                arrayListC2 = p.c(aVar, f2);
            } else if (I != 3) {
                aVar.M();
                aVar.P();
            } else {
                arrayListC3 = p.c(aVar, f2);
            }
        }
        aVar.k();
        if (aVar.G() == JsonReader$Token.END_ARRAY) {
            aVar.e();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            com.google.gson.internal.c.t("Shape data was missing information.");
            return null;
        }
        if (arrayListC.isEmpty()) {
            return new com.airbnb.lottie.model.content.l(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 1; i2 < size; i2++) {
            PointF pointF2 = (PointF) arrayListC.get(i2);
            int i3 = i2 - 1;
            arrayList.add(new com.airbnb.lottie.model.a(com.airbnb.lottie.utils.h.a((PointF) arrayListC.get(i3), (PointF) arrayListC3.get(i3)), com.airbnb.lottie.utils.h.a(pointF2, (PointF) arrayListC2.get(i2)), pointF2));
        }
        if (zS) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i4 = size - 1;
            arrayList.add(new com.airbnb.lottie.model.a(com.airbnb.lottie.utils.h.a((PointF) arrayListC.get(i4), (PointF) arrayListC3.get(i4)), com.airbnb.lottie.utils.h.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new com.airbnb.lottie.model.content.l(pointF, zS, arrayList);
    }
}
