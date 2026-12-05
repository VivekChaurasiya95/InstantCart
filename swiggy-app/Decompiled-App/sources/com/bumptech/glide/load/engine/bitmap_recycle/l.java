package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import com.bumptech.glide.util.n;

/* JADX INFO: loaded from: classes.dex */
public final class l implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f15172a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap.Config f15173c;

    public l(g gVar) {
        this.f15172a = gVar;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.j
    public final void a() {
        this.f15172a.Y(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.b == lVar.b && n.b(this.f15173c, lVar.f15173c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.b * 31;
        Bitmap.Config config = this.f15173c;
        return i2 + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return m.c(this.b, this.f15173c);
    }
}
