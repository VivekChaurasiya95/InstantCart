package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.util.n;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15581a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.request.c f15582c;

    public b(int i2, int i3) {
        if (!n.j(i2, i3)) {
            com.google.gson.internal.c.t(w.g(i2, i3, "Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", " and height: "));
            throw null;
        }
        this.f15581a = i2;
        this.b = i3;
    }

    @Override // com.bumptech.glide.request.target.i
    public final com.bumptech.glide.request.c a() {
        return this.f15582c;
    }

    @Override // com.bumptech.glide.manager.i
    public final void b() {
    }

    @Override // com.bumptech.glide.request.target.i
    public final void d(com.bumptech.glide.request.h hVar) {
        hVar.l(this.f15581a, this.b);
    }

    @Override // com.bumptech.glide.request.target.i
    public final void e(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.i
    public final void h(com.bumptech.glide.request.c cVar) {
        this.f15582c = cVar;
    }

    @Override // com.bumptech.glide.request.target.i
    public void j(Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.i
    public final void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.i
    public final void onStart() {
    }

    public b() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.request.target.i
    public final void c(com.bumptech.glide.request.h hVar) {
    }
}
