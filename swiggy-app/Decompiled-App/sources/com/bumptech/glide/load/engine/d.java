package com.bumptech.glide.load.engine;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.bumptech.glide.load.d {
    public final BucketKey$BucketKeyValue b;

    public d(BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        com.bumptech.glide.e.h(bucketKey$BucketKeyValue, "Argument must not be null");
        this.b = bucketKey$BucketKeyValue;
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
        return "BucketKey{bucket=" + this.b + '}';
    }
}
