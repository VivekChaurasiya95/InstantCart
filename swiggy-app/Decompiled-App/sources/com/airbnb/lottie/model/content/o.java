package com.airbnb.lottie.model.content;

import com.airbnb.lottie.animation.content.u;
import com.airbnb.lottie.x;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14401a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f14403d;

    public o(String str, int i2, com.airbnb.lottie.model.animatable.a aVar, boolean z) {
        this.f14401a = str;
        this.b = i2;
        this.f14402c = aVar;
        this.f14403d = z;
    }

    @Override // com.airbnb.lottie.model.content.b
    public final com.airbnb.lottie.animation.content.d a(x xVar, com.airbnb.lottie.j jVar, com.airbnb.lottie.model.layer.b bVar) {
        return new u(xVar, bVar, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.f14401a);
        sb.append(", index=");
        return w.o(sb, this.b, '}');
    }
}
