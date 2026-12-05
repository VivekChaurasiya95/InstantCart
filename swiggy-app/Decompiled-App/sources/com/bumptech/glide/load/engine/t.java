package com.bumptech.glide.load.engine;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.request.h f15288a;
    public final Executor b;

    public t(com.bumptech.glide.request.h hVar, Executor executor) {
        this.f15288a = hVar;
        this.b = executor;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof t) && this.f15288a == ((t) obj).f15288a;
    }

    public final int hashCode() {
        return this.f15288a.hashCode();
    }
}
