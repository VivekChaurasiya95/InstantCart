package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.x;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements com.airbnb.lottie.animation.keyframe.a, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f14061a;
    public final com.airbnb.lottie.animation.keyframe.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.airbnb.lottie.model.content.l f14062c;

    public t(x xVar, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.k kVar) {
        this.f14061a = xVar;
        com.airbnb.lottie.animation.keyframe.e eVarC = kVar.f14391a.c();
        this.b = eVarC;
        bVar.h(eVarC);
        eVarC.a(this);
    }

    public static int e(int i2, int i3) {
        int i4 = i2 / i3;
        if ((i2 ^ i3) < 0 && i4 * i3 != i2) {
            i4--;
        }
        return i2 - (i4 * i3);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        this.f14061a.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final void b(List list, List list2) {
    }
}
