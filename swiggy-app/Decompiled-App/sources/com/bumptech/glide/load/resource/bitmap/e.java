package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.c0;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements com.bumptech.glide.load.j {
    @Override // com.bumptech.glide.load.j
    public final c0 a(Context context, c0 c0Var, int i2, int i3) {
        if (!com.bumptech.glide.util.n.j(i2, i3)) {
            com.google.gson.internal.c.t(defpackage.w.l("Cannot apply transformation on width: ", " or height: ", i2, i3, " less than or equal to zero and not Target.SIZE_ORIGINAL"));
            return null;
        }
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar = com.bumptech.glide.c.a(context).f14980a;
        Bitmap bitmap = (Bitmap) c0Var.get();
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getWidth();
        }
        if (i3 == Integer.MIN_VALUE) {
            i3 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(bVar, bitmap, i2, i3);
        return bitmap.equals(bitmapC) ? c0Var : d.e(bitmapC, bVar);
    }

    public abstract Bitmap c(com.bumptech.glide.load.engine.bitmap_recycle.b bVar, Bitmap bitmap, int i2, int i3);
}
