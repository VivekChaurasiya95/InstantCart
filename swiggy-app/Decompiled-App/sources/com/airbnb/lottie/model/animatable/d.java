package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.n;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f14319a;
    public final b b;

    public d(b bVar, b bVar2) {
        this.f14319a = bVar;
        this.b = bVar2;
    }

    @Override // com.airbnb.lottie.model.animatable.f
    public final com.airbnb.lottie.animation.keyframe.e c() {
        return new n(this.f14319a.c(), this.b.c());
    }

    @Override // com.airbnb.lottie.model.animatable.f
    public final List e() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.airbnb.lottie.model.animatable.f
    public final boolean isStatic() {
        return this.f14319a.isStatic() && this.b.isStatic();
    }
}
