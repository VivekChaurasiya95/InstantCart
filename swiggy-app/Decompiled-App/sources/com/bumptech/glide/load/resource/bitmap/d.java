package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.c0;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c0, com.bumptech.glide.load.engine.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15407a = 1;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15408c;

    public d(Bitmap bitmap, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        com.bumptech.glide.e.h(bitmap, "Bitmap must not be null");
        this.b = bitmap;
        com.bumptech.glide.e.h(bVar, "BitmapPool must not be null");
        this.f15408c = bVar;
    }

    public static d e(Bitmap bitmap, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        if (bitmap == null) {
            return null;
        }
        return new d(bitmap, bVar);
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final int a() {
        switch (this.f15407a) {
            case 0:
                return com.bumptech.glide.util.n.c((Bitmap) this.b);
            default:
                return ((c0) this.f15408c).a();
        }
    }

    @Override // com.bumptech.glide.load.engine.z
    public final void b() {
        switch (this.f15407a) {
            case 0:
                ((Bitmap) this.b).prepareToDraw();
                break;
            default:
                c0 c0Var = (c0) this.f15408c;
                if (c0Var instanceof com.bumptech.glide.load.engine.z) {
                    ((com.bumptech.glide.load.engine.z) c0Var).b();
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final void c() {
        switch (this.f15407a) {
            case 0:
                ((com.bumptech.glide.load.engine.bitmap_recycle.b) this.f15408c).g((Bitmap) this.b);
                break;
            default:
                ((c0) this.f15408c).c();
                break;
        }
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final Class d() {
        switch (this.f15407a) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final Object get() {
        switch (this.f15407a) {
            case 0:
                return (Bitmap) this.b;
            default:
                return new BitmapDrawable((Resources) this.b, (Bitmap) ((c0) this.f15408c).get());
        }
    }

    public d(Resources resources, c0 c0Var) {
        com.bumptech.glide.e.h(resources, "Argument must not be null");
        this.b = resources;
        com.bumptech.glide.e.h(c0Var, "Argument must not be null");
        this.f15408c = c0Var;
    }
}
