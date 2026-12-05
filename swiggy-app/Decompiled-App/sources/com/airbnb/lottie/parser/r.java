package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.compose.factory.j f14511a = in.swiggy.android.widget.compact.item.compose.factory.j.m("k");

    public static ArrayList a(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.j jVar, float f2, g0 g0Var, boolean z) {
        com.airbnb.lottie.parser.moshi.a aVar2;
        com.airbnb.lottie.j jVar2;
        float f3;
        g0 g0Var2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (aVar.G() == JsonReader$Token.STRING) {
            jVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        aVar.d();
        while (aVar.r()) {
            if (aVar.I(f14511a) != 0) {
                aVar.P();
            } else if (aVar.G() == JsonReader$Token.BEGIN_ARRAY) {
                aVar.a();
                if (aVar.G() == JsonReader$Token.NUMBER) {
                    com.airbnb.lottie.parser.moshi.a aVar3 = aVar;
                    com.airbnb.lottie.j jVar3 = jVar;
                    float f4 = f2;
                    g0 g0Var3 = g0Var;
                    boolean z3 = z;
                    com.airbnb.lottie.value.a aVarB = q.b(aVar3, jVar3, f4, g0Var3, false, z3);
                    aVar2 = aVar3;
                    jVar2 = jVar3;
                    f3 = f4;
                    g0Var2 = g0Var3;
                    z2 = z3;
                    arrayList.add(aVarB);
                } else {
                    aVar2 = aVar;
                    jVar2 = jVar;
                    f3 = f2;
                    g0Var2 = g0Var;
                    z2 = z;
                    while (aVar2.r()) {
                        arrayList.add(q.b(aVar2, jVar2, f3, g0Var2, true, z2));
                    }
                }
                aVar2.e();
                aVar = aVar2;
                jVar = jVar2;
                f2 = f3;
                g0Var = g0Var2;
                z = z2;
            } else {
                com.airbnb.lottie.parser.moshi.a aVar4 = aVar;
                arrayList.add(q.b(aVar4, jVar, f2, g0Var, false, z));
                aVar = aVar4;
            }
        }
        aVar.k();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i2;
        Object obj;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            i2 = size - 1;
            if (i3 >= i2) {
                break;
            }
            com.airbnb.lottie.value.a aVar = (com.airbnb.lottie.value.a) arrayList.get(i3);
            i3++;
            com.airbnb.lottie.value.a aVar2 = (com.airbnb.lottie.value.a) arrayList.get(i3);
            aVar.f14581h = Float.valueOf(aVar2.f14580g);
            if (aVar.f14576c == null && (obj = aVar2.b) != null) {
                aVar.f14576c = obj;
                if (aVar instanceof com.airbnb.lottie.animation.keyframe.k) {
                    ((com.airbnb.lottie.animation.keyframe.k) aVar).d();
                }
            }
        }
        com.airbnb.lottie.value.a aVar3 = (com.airbnb.lottie.value.a) arrayList.get(i2);
        if ((aVar3.b == null || aVar3.f14576c == null) && arrayList.size() > 1) {
            arrayList.remove(aVar3);
        }
    }
}
