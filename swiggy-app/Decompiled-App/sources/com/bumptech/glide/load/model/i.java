package com.bumptech.glide.load.model;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class i implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15341a;
    public final Object b;

    public /* synthetic */ i(Object obj, int i2) {
        this.f15341a = i2;
        this.b = obj;
    }

    @Override // com.bumptech.glide.load.model.v
    public final boolean a(Object obj) {
        switch (this.f15341a) {
            case 0:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }

    @Override // com.bumptech.glide.load.model.v
    public final u b(Object obj, int i2, int i3, com.bumptech.glide.load.g gVar) {
        int i4 = this.f15341a;
        Object obj2 = this.b;
        switch (i4) {
            case 0:
                return new u(new com.bumptech.glide.signature.d(obj), new r(obj.toString(), (e) obj2));
            default:
                File file = (File) obj;
                return new u(new com.bumptech.glide.signature.d(file), new com.bumptech.glide.load.data.mediastore.b(file, (e) obj2, 1));
        }
    }
}
