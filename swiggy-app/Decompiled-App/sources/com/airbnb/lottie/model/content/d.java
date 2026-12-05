package com.airbnb.lottie.model.content;

import android.graphics.Path;
import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GradientType f14352a;
    public final Path.FillType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f14357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f14358h;

    public d(String str, GradientType gradientType, Path.FillType fillType, com.airbnb.lottie.model.animatable.a aVar, com.airbnb.lottie.model.animatable.a aVar2, com.airbnb.lottie.model.animatable.a aVar3, com.airbnb.lottie.model.animatable.a aVar4, boolean z) {
        this.f14352a = gradientType;
        this.b = fillType;
        this.f14353c = aVar;
        this.f14354d = aVar2;
        this.f14355e = aVar3;
        this.f14356f = aVar4;
        this.f14357g = str;
        this.f14358h = z;
    }

    @Override // com.airbnb.lottie.model.content.b
    public final com.airbnb.lottie.animation.content.d a(x xVar, com.airbnb.lottie.j jVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.i(xVar, jVar, bVar, this);
    }
}
