package com.bumptech.glide.signature;

import androidx.camera.camera2.internal.l;
import com.bumptech.glide.e;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.bumptech.glide.load.d {
    public final Object b;

    public d(Object obj) {
        e.h(obj, "Argument must not be null");
        this.b = obj;
    }

    @Override // com.bumptech.glide.load.d
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(com.bumptech.glide.load.d.f15107a));
    }

    @Override // com.bumptech.glide.load.d
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.b.equals(((d) obj).b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.d
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return l.s(new StringBuilder("ObjectKey{object="), this.b, '}');
    }
}
