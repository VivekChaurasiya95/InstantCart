package com.bumptech.glide.load.model;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements v {
    public static final g0 b = new g0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15338a;

    public /* synthetic */ g0(int i2) {
        this.f15338a = i2;
    }

    @Override // com.bumptech.glide.load.model.v
    public final boolean a(Object obj) {
        switch (this.f15338a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // com.bumptech.glide.load.model.v
    public final u b(Object obj, int i2, int i3, com.bumptech.glide.load.g gVar) {
        switch (this.f15338a) {
            case 0:
                return new u(new com.bumptech.glide.signature.d(obj), new f0(obj));
            default:
                return null;
        }
    }
}
