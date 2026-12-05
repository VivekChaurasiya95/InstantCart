package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.j;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class c implements j {
    public final j b;

    public c(j jVar) {
        com.bumptech.glide.e.h(jVar, "Argument must not be null");
        this.b = jVar;
    }

    @Override // com.bumptech.glide.load.j
    public final c0 a(Context context, c0 c0Var, int i2, int i3) {
        b bVar = (b) c0Var.get();
        com.bumptech.glide.load.resource.bitmap.d dVar = new com.bumptech.glide.load.resource.bitmap.d(((e) bVar.f15461a.b).c(), com.bumptech.glide.c.a(context).f14980a);
        j jVar = this.b;
        c0 c0VarA = jVar.a(context, dVar, i2, i3);
        if (dVar != c0VarA) {
            dVar.c();
        }
        ((e) bVar.f15461a.b).i(jVar, (Bitmap) c0VarA.get());
        return c0Var;
    }

    @Override // com.bumptech.glide.load.d
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // com.bumptech.glide.load.d
    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.b.equals(((c) obj).b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.d
    public final int hashCode() {
        return this.b.hashCode();
    }
}
