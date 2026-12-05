package io.reactivex.internal.operators.maybe;

import io.reactivex.g;
import io.reactivex.h;
import io.reactivex.t;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f86663a;
    public final io.reactivex.functions.d b;

    public c(t tVar, io.reactivex.functions.d dVar) {
        this.f86663a = tVar;
        this.b = dVar;
    }

    @Override // io.reactivex.g
    public final void b(h hVar) {
        this.f86663a.c(new a(hVar, this.b, 1));
    }
}
