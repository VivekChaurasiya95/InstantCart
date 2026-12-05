package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f15470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f15472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f15473g;

    public d(Handler handler, int i2, long j2) {
        this.f15470d = handler;
        this.f15471e = i2;
        this.f15472f = j2;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
        this.f15473g = null;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        this.f15473g = (Bitmap) obj;
        Handler handler = this.f15470d;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f15472f);
    }
}
