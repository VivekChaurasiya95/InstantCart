package com.airbnb.lottie;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14523a;
    public final /* synthetic */ x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14524c;

    public /* synthetic */ q(x xVar, int i2, int i3) {
        this.f14523a = i3;
        this.b = xVar;
        this.f14524c = i2;
    }

    @Override // com.airbnb.lottie.w
    public final void run() {
        int i2 = this.f14523a;
        int i3 = this.f14524c;
        x xVar = this.b;
        switch (i2) {
            case 0:
                xVar.t(i3);
                break;
            case 1:
                xVar.y(i3);
                break;
            default:
                xVar.s(i3);
                break;
        }
    }
}
