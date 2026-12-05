package com.bumptech.glide.load.engine;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class f implements com.bumptech.glide.load.d {
    public final com.bumptech.glide.load.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.d f15232c;

    public f(com.bumptech.glide.load.d dVar, com.bumptech.glide.load.d dVar2) {
        this.b = dVar;
        this.f15232c = dVar2;
    }

    @Override // com.bumptech.glide.load.d
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
        this.f15232c.b(messageDigest);
    }

    @Override // com.bumptech.glide.load.d
    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.b.equals(fVar.b) && this.f15232c.equals(fVar.f15232c)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.d
    public final int hashCode() {
        return this.f15232c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.f15232c + '}';
    }
}
