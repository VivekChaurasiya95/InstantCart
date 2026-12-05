package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import androidx.work.impl.model.o;
import androidx.work.impl.model.z;
import com.google.android.datatransport.runtime.s;
import com.google.android.datatransport.runtime.scheduling.persistence.j;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class h implements com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.inject.a f16804a;
    public final javax.inject.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f16805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final javax.inject.a f16806d;

    public h(javax.inject.a aVar, javax.inject.a aVar2, s sVar, javax.inject.a aVar3) {
        this.f16804a = aVar;
        this.b = aVar2;
        this.f16805c = sVar;
        this.f16806d = aVar3;
    }

    @Override // javax.inject.a
    public final Object get() {
        return new o((Executor) this.f16804a.get(), (j) this.b.get(), (z) this.f16805c.get(), (j) this.f16806d.get());
    }
}
