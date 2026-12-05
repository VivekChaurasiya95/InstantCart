package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.c0;
import com.caverock.androidsvg.q1;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.bumptech.glide.load.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15397a = 0;
    public final com.bumptech.glide.load.engine.bitmap_recycle.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f15398c;

    public b(com.bumptech.glide.load.engine.bitmap_recycle.h hVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        hVar.getClass();
        bVar.getClass();
        this.b = bVar;
        this.f15398c = new c(hVar);
    }

    @Override // com.bumptech.glide.load.a
    public final boolean n(Object obj, File file, com.bumptech.glide.load.g gVar) {
        int i2 = this.f15397a;
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar = this.b;
        c cVar = this.f15398c;
        switch (i2) {
            case 0:
                return cVar.n(new d(((BitmapDrawable) ((c0) obj).get()).getBitmap(), bVar), file, gVar);
            default:
                c0 c0Var = (c0) obj;
                c0Var.getClass();
                file.getClass();
                gVar.getClass();
                Object obj2 = c0Var.get();
                obj2.getClass();
                q1 q1Var = (q1) obj2;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(q1Var.d()), (int) Math.ceil(q1Var.c()), Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                q1Var.f(new Canvas(bitmapCreateBitmap), null);
                d dVarE = d.e(bitmapCreateBitmap, bVar);
                if (dVarE == null) {
                    return false;
                }
                return cVar.n(dVarE, file, gVar);
        }
    }

    @Override // com.bumptech.glide.load.i
    public final EncodeStrategy o(com.bumptech.glide.load.g gVar) {
        switch (this.f15397a) {
            case 0:
                return EncodeStrategy.TRANSFORMED;
            default:
                gVar.getClass();
                this.f15398c.getClass();
                EncodeStrategy encodeStrategy = EncodeStrategy.TRANSFORMED;
                encodeStrategy.getClass();
                return encodeStrategy;
        }
    }

    public b(com.bumptech.glide.load.engine.bitmap_recycle.b bVar, c cVar) {
        this.b = bVar;
        this.f15398c = cVar;
    }
}
