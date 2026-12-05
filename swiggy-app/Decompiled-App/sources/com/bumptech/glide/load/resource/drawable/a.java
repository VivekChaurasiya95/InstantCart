package com.bumptech.glide.load.resource.drawable;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.util.n;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnimatedImageDrawable f15450a;

    public a(AnimatedImageDrawable animatedImageDrawable) {
        this.f15450a = animatedImageDrawable;
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final int a() {
        return n.d(Bitmap.Config.ARGB_8888) * this.f15450a.getIntrinsicHeight() * this.f15450a.getIntrinsicWidth() * 2;
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final void c() {
        this.f15450a.stop();
        this.f15450a.clearAnimationCallbacks();
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final Class d() {
        return Drawable.class;
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final Object get() {
        return this.f15450a;
    }
}
