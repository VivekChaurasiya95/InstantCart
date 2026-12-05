package com.bumptech.glide.load.model;

/* JADX INFO: loaded from: classes.dex */
public final class h implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15339a;
    public final Object b;

    public h(int i2) {
        this.f15339a = i2;
        switch (i2) {
            case 1:
                this.b = new androidx.appcompat.app.v(18);
                break;
            default:
                this.b = new e(1);
                break;
        }
    }

    @Override // com.bumptech.glide.load.model.w
    public final v a(b0 b0Var) {
        int i2 = this.f15339a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new i((e) obj, 0);
            default:
                return new com.bumptech.glide.load.model.stream.a((androidx.appcompat.app.v) obj);
        }
    }
}
