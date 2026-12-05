package io.reactivex.processors;

import io.reactivex.f;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends io.reactivex.d implements org.reactivestreams.b, f {
    public final d r() {
        return this instanceof d ? (d) this : new d(this);
    }
}
