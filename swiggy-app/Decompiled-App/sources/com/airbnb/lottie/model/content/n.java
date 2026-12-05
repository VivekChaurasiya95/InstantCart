package com.airbnb.lottie.model.content;

import com.airbnb.lottie.x;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14399a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14400c;

    public n(String str, List list, boolean z) {
        this.f14399a = str;
        this.b = list;
        this.f14400c = z;
    }

    @Override // com.airbnb.lottie.model.content.b
    public final com.airbnb.lottie.animation.content.d a(x xVar, com.airbnb.lottie.j jVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.e(xVar, bVar, this, jVar);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f14399a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}
