package com.bumptech.glide.load;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d {
    public final com.bumptech.glide.util.c b = new com.bumptech.glide.util.c(0);

    @Override // com.bumptech.glide.load.d
    public final void b(MessageDigest messageDigest) {
        int i2 = 0;
        while (true) {
            com.bumptech.glide.util.c cVar = this.b;
            if (i2 >= cVar.f2218c) {
                return;
            }
            f fVar = (f) cVar.f(i2);
            Object objK = this.b.k(i2);
            e eVar = fVar.b;
            if (fVar.f15320d == null) {
                fVar.f15320d = fVar.f15319c.getBytes(d.f15107a);
            }
            eVar.d(fVar.f15320d, objK, messageDigest);
            i2++;
        }
    }

    public final Object c(f fVar) {
        com.bumptech.glide.util.c cVar = this.b;
        return cVar.containsKey(fVar) ? cVar.get(fVar) : fVar.f15318a;
    }

    @Override // com.bumptech.glide.load.d
    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.b.equals(((g) obj).b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.d
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.b + '}';
    }
}
