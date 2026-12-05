package com.bumptech.glide.load.resource.transcode;

import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.gif.e;

/* JADX INFO: loaded from: classes.dex */
public final class d implements a {
    public static final d b = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15490a;

    public /* synthetic */ d(int i2) {
        this.f15490a = i2;
    }

    @Override // com.bumptech.glide.load.resource.transcode.a
    public final c0 h(c0 c0Var, g gVar) {
        switch (this.f15490a) {
            case 0:
                return c0Var;
            default:
                return new com.bumptech.glide.load.resource.c(com.bumptech.glide.util.b.d(((e) ((com.bumptech.glide.load.resource.gif.b) c0Var.get()).f15461a.b).a()));
        }
    }
}
