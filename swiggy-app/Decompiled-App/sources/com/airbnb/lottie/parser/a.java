package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.compose.factory.j f14462a = in.swiggy.android.widget.compact.item.compose.factory.j.m("k", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "y");

    public static com.airbnb.lottie.model.animatable.c a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        ArrayList arrayList = new ArrayList();
        if (cVar.G() == JsonReader$Token.BEGIN_ARRAY) {
            cVar.a();
            while (cVar.r()) {
                com.airbnb.lottie.parser.moshi.c cVar2 = cVar;
                com.airbnb.lottie.j jVar2 = jVar;
                arrayList.add(new com.airbnb.lottie.animation.keyframe.k(jVar2, q.b(cVar2, jVar2, com.airbnb.lottie.utils.k.c(), f.f14475e, cVar.G() == JsonReader$Token.BEGIN_OBJECT, false)));
                cVar = cVar2;
                jVar = jVar2;
            }
            cVar.e();
            r.b(arrayList);
        } else {
            arrayList.add(new com.airbnb.lottie.value.a(p.b(cVar, com.airbnb.lottie.utils.k.c())));
        }
        return new com.airbnb.lottie.model.animatable.c(arrayList);
    }

    public static com.airbnb.lottie.model.animatable.f b(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        cVar.d();
        com.airbnb.lottie.model.animatable.c cVarA = null;
        com.airbnb.lottie.model.animatable.b bVarH = null;
        boolean z = false;
        com.airbnb.lottie.model.animatable.b bVarH2 = null;
        while (cVar.G() != JsonReader$Token.END_OBJECT) {
            int I = cVar.I(f14462a);
            if (I == 0) {
                cVarA = a(cVar, jVar);
            } else if (I != 1) {
                if (I != 2) {
                    cVar.M();
                    cVar.P();
                } else if (cVar.G() == JsonReader$Token.STRING) {
                    cVar.P();
                    z = true;
                } else {
                    bVarH = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, true);
                }
            } else if (cVar.G() == JsonReader$Token.STRING) {
                cVar.P();
                z = true;
            } else {
                bVarH2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.H(cVar, jVar, true);
            }
        }
        cVar.k();
        if (z) {
            jVar.a("Lottie doesn't support expressions.");
        }
        return cVarA != null ? cVarA : new com.airbnb.lottie.model.animatable.d(bVarH2, bVarH);
    }
}
