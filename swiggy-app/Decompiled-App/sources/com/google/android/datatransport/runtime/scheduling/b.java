package com.google.android.datatransport.runtime.scheduling;

import androidx.work.impl.model.z;
import com.google.android.datatransport.runtime.backends.e;
import com.google.android.datatransport.runtime.s;
import com.google.android.datatransport.runtime.scheduling.persistence.j;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.inject.a f16779a;
    public final javax.inject.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f16780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final javax.inject.a f16781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final javax.inject.a f16782e;

    public b(javax.inject.a aVar, javax.inject.a aVar2, s sVar, javax.inject.a aVar3, javax.inject.a aVar4) {
        this.f16779a = aVar;
        this.b = aVar2;
        this.f16780c = sVar;
        this.f16781d = aVar3;
        this.f16782e = aVar4;
    }

    @Override // javax.inject.a
    public final Object get() {
        return new a((Executor) this.f16779a.get(), (e) this.b.get(), (z) this.f16780c.get(), (j) this.f16781d.get(), (j) this.f16782e.get());
    }
}
