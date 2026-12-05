package com.bumptech.glide.load.engine.cache;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class i implements com.bumptech.glide.util.pool.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessageDigest f15196a;
    public final com.bumptech.glide.util.pool.e b = new com.bumptech.glide.util.pool.e();

    public i(MessageDigest messageDigest) {
        this.f15196a = messageDigest;
    }

    @Override // com.bumptech.glide.util.pool.b
    public final com.bumptech.glide.util.pool.e b() {
        return this.b;
    }
}
