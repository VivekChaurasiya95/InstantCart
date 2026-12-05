package com.airbnb.lottie.model.content;

import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14347a;
    public final com.airbnb.lottie.model.animatable.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f14349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14350e;

    public a(String str, com.airbnb.lottie.model.animatable.f fVar, com.airbnb.lottie.model.animatable.a aVar, boolean z, boolean z2) {
        this.f14347a = str;
        this.b = fVar;
        this.f14348c = aVar;
        this.f14349d = z;
        this.f14350e = z2;
    }

    @Override // com.airbnb.lottie.model.content.b
    public final com.airbnb.lottie.animation.content.d a(x xVar, com.airbnb.lottie.j jVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.g(xVar, bVar, this);
    }
}
