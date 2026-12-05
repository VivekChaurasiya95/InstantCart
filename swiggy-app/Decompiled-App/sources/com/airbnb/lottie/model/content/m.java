package com.airbnb.lottie.model.content;

import android.graphics.Path;
import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f14394a;
    public final Path.FillType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f14398f;

    public m(String str, boolean z, Path.FillType fillType, com.airbnb.lottie.model.animatable.a aVar, com.airbnb.lottie.model.animatable.a aVar2, boolean z2) {
        this.f14395c = str;
        this.f14394a = z;
        this.b = fillType;
        this.f14396d = aVar;
        this.f14397e = aVar2;
        this.f14398f = z2;
    }

    @Override // com.airbnb.lottie.model.content.b
    public final com.airbnb.lottie.animation.content.d a(x xVar, com.airbnb.lottie.j jVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.h(xVar, bVar, this);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.x(new StringBuilder("ShapeFill{color=, fillEnabled="), this.f14394a, '}');
    }
}
