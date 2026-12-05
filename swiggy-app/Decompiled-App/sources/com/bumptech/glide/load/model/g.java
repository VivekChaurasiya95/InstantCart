package com.bumptech.glide.load.model;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements v {
    @Override // com.bumptech.glide.load.model.v
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.v
    public final u b(Object obj, int i2, int i3, com.bumptech.glide.load.g gVar) {
        File file = (File) obj;
        return new u(new com.bumptech.glide.signature.d(file), new f(file));
    }
}
