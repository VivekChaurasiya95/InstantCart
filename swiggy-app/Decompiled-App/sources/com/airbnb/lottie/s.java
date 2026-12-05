package com.airbnb.lottie;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14528a;
    public final /* synthetic */ x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f14529c;

    public /* synthetic */ s(x xVar, float f2, int i2) {
        this.f14528a = i2;
        this.b = xVar;
        this.f14529c = f2;
    }

    @Override // com.airbnb.lottie.w
    public final void run() {
        int i2 = this.f14528a;
        float f2 = this.f14529c;
        x xVar = this.b;
        switch (i2) {
            case 0:
                j jVar = xVar.f14594a;
                if (jVar != null) {
                    com.airbnb.lottie.utils.f fVar = xVar.b;
                    fVar.j(fVar.f14550j, com.airbnb.lottie.utils.h.f(jVar.f14300l, jVar.f14301m, f2));
                } else {
                    xVar.f14599g.add(new s(xVar, f2, 0));
                }
                break;
            case 1:
                j jVar2 = xVar.f14594a;
                if (jVar2 != null) {
                    xVar.y((int) com.airbnb.lottie.utils.h.f(jVar2.f14300l, jVar2.f14301m, f2));
                } else {
                    xVar.f14599g.add(new s(xVar, f2, 1));
                }
                break;
            default:
                xVar.A(f2);
                break;
        }
    }
}
