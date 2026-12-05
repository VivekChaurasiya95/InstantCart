package com.google.android.datatransport.runtime;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public javax.inject.a f16752a;
    public com.google.android.datatransport.runtime.backends.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public javax.inject.a f16753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.datatransport.runtime.scheduling.persistence.c f16754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public javax.inject.a f16755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public javax.inject.a f16756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public javax.inject.a f16757g;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((com.google.android.datatransport.runtime.scheduling.persistence.j) this.f16756f.get()).close();
    }
}
