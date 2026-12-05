package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.o;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Handler f15592e = new Handler(Looper.getMainLooper(), new g(0));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f15593d;

    public h(o oVar, int i2, int i3) {
        super(i2, i3);
        this.f15593d = oVar;
    }

    public static h i(o oVar, int i2, int i3) {
        return new h(oVar, i2, i3);
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        com.bumptech.glide.request.c cVar = this.f15582c;
        if (cVar == null || !cVar.b()) {
            return;
        }
        f15592e.obtainMessage(1, this).sendToTarget();
    }
}
