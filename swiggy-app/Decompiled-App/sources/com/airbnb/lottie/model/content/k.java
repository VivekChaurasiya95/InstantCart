package com.airbnb.lottie.model.content;

import com.airbnb.lottie.animation.content.t;
import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.f f14391a;

    public k(String str, com.airbnb.lottie.model.animatable.b bVar) {
        this.f14391a = bVar;
    }

    @Override // com.airbnb.lottie.model.content.b
    public final com.airbnb.lottie.animation.content.d a(x xVar, com.airbnb.lottie.j jVar, com.airbnb.lottie.model.layer.b bVar) {
        return new t(xVar, bVar, this);
    }
}
