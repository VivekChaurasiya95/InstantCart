package com.bumptech.glide.signature;

import com.bumptech.glide.util.n;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class a implements com.bumptech.glide.load.d {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.d f15600c;

    public a(int i2, com.bumptech.glide.load.d dVar) {
        this.b = i2;
        this.f15600c = dVar;
    }

    @Override // com.bumptech.glide.load.d
    public final void b(MessageDigest messageDigest) {
        this.f15600c.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // com.bumptech.glide.load.d
    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.b == aVar.b && this.f15600c.equals(aVar.f15600c);
    }

    @Override // com.bumptech.glide.load.d
    public final int hashCode() {
        return n.h(this.b, this.f15600c);
    }
}
