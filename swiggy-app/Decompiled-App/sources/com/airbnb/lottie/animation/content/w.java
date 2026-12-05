package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements d, com.airbnb.lottie.animation.keyframe.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f14069a;
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ShapeTrimPath$Type f14070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.h f14071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.h f14072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.h f14073f;

    public w(com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.j jVar) {
        this.f14069a = jVar.f14388d;
        this.f14070c = (ShapeTrimPath$Type) jVar.b;
        com.airbnb.lottie.animation.keyframe.h hVarC = jVar.f14387c.c();
        this.f14071d = hVarC;
        com.airbnb.lottie.animation.keyframe.h hVarC2 = ((com.airbnb.lottie.model.animatable.b) jVar.f14389e).c();
        this.f14072e = hVarC2;
        com.airbnb.lottie.animation.keyframe.h hVarC3 = ((com.airbnb.lottie.model.animatable.b) jVar.f14390f).c();
        this.f14073f = hVarC3;
        bVar.h(hVarC);
        bVar.h(hVarC2);
        bVar.h(hVarC3);
        hVarC.a(this);
        hVarC2.a(this);
        hVarC3.a(this);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((com.airbnb.lottie.animation.keyframe.a) arrayList.get(i2)).a();
            i2++;
        }
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final void b(List list, List list2) {
    }

    public final void e(com.airbnb.lottie.animation.keyframe.a aVar) {
        this.b.add(aVar);
    }
}
