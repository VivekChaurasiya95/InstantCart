package com.airbnb.lottie.animation.keyframe;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f14074a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.airbnb.lottie.value.a f14075c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f14076d = -1.0f;
    public com.airbnb.lottie.value.a b = a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    public c(List list) {
        this.f14074a = list;
    }

    public final com.airbnb.lottie.value.a a(float f2) {
        List list = this.f14074a;
        com.airbnb.lottie.value.a aVar = (com.airbnb.lottie.value.a) androidx.camera.camera2.internal.l.h(1, list);
        if (f2 >= aVar.b()) {
            return aVar;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            com.airbnb.lottie.value.a aVar2 = (com.airbnb.lottie.value.a) list.get(size);
            if (this.b != aVar2 && f2 >= aVar2.b() && f2 < aVar2.a()) {
                return aVar2;
            }
        }
        return (com.airbnb.lottie.value.a) list.get(0);
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public final boolean b(float f2) {
        com.airbnb.lottie.value.a aVar = this.f14075c;
        com.airbnb.lottie.value.a aVar2 = this.b;
        if (aVar == aVar2 && this.f14076d == f2) {
            return true;
        }
        this.f14075c = aVar2;
        this.f14076d = f2;
        return false;
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public final com.airbnb.lottie.value.a d() {
        return this.b;
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public final boolean f(float f2) {
        com.airbnb.lottie.value.a aVar = this.b;
        if (f2 >= aVar.b() && f2 < aVar.a()) {
            return !this.b.c();
        }
        this.b = a(f2);
        return true;
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public final float h() {
        return ((com.airbnb.lottie.value.a) this.f14074a.get(0)).b();
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public final boolean isEmpty() {
        return false;
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public final float m() {
        return ((com.airbnb.lottie.value.a) androidx.camera.camera2.internal.l.h(1, this.f14074a)).a();
    }
}
