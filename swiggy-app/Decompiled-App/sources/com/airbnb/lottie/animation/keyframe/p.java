package com.airbnb.lottie.animation.keyframe;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14113a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(Object obj, int i2) {
        this.f14113a = i2;
        this.b = obj;
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        int i2 = this.f14113a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((q) obj).f14123k = true;
                break;
            case 1:
                ((q) obj).f14123k = true;
                break;
            case 2:
                ((q) obj).f14123k = true;
                break;
            default:
                com.airbnb.lottie.model.layer.b bVar = (com.airbnb.lottie.model.layer.b) obj;
                boolean z = bVar.r.m() == 1.0f;
                if (z != bVar.x) {
                    bVar.x = z;
                    bVar.o.invalidateSelf();
                }
                break;
        }
    }
}
