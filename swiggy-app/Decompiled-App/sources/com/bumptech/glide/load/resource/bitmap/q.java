package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.c0;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class q implements com.bumptech.glide.load.j {
    public final com.bumptech.glide.load.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15430c;

    public q(com.bumptech.glide.load.j jVar, boolean z) {
        this.b = jVar;
        this.f15430c = z;
    }

    @Override // com.bumptech.glide.load.j
    public final c0 a(Context context, c0 c0Var, int i2, int i3) {
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar = com.bumptech.glide.c.a(context).f14980a;
        Drawable drawable = (Drawable) c0Var.get();
        d dVarA = p.a(bVar, drawable, i2, i3);
        if (dVarA == null) {
            if (!this.f15430c) {
                return c0Var;
            }
            kotlinx.io.a.h(drawable, "Unable to convert ", " to a Bitmap");
            return null;
        }
        c0 c0VarA = this.b.a(context, dVarA, i2, i3);
        if (!c0VarA.equals(dVarA)) {
            return new d(context.getResources(), c0VarA);
        }
        c0VarA.c();
        return c0Var;
    }

    @Override // com.bumptech.glide.load.d
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // com.bumptech.glide.load.d
    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.b.equals(((q) obj).b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.d
    public final int hashCode() {
        return this.b.hashCode();
    }
}
