package com.airbnb.lottie;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14458a;
    public final /* synthetic */ x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14459c;

    public /* synthetic */ o(x xVar, String str, int i2) {
        this.f14458a = i2;
        this.b = xVar;
        this.f14459c = str;
    }

    @Override // com.airbnb.lottie.w
    public final void run() {
        int i2 = this.f14458a;
        String str = this.f14459c;
        x xVar = this.b;
        switch (i2) {
            case 0:
                xVar.w(str);
                break;
            case 1:
                xVar.u(str);
                break;
            default:
                xVar.z(str);
                break;
        }
    }
}
