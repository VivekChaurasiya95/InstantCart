package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import androidx.work.impl.model.z;
import com.google.android.datatransport.cct.internal.t;
import com.google.android.datatransport.runtime.s;
import com.google.android.datatransport.runtime.scheduling.persistence.j;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class g implements com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.inject.a f16798a;
    public final javax.inject.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final javax.inject.a f16799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f16800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final javax.inject.a f16801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final javax.inject.a f16802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final javax.inject.a f16803g;

    public g(javax.inject.a aVar, javax.inject.a aVar2, javax.inject.a aVar3, s sVar, javax.inject.a aVar4, javax.inject.a aVar5, javax.inject.a aVar6) {
        this.f16798a = aVar;
        this.b = aVar2;
        this.f16799c = aVar3;
        this.f16800d = sVar;
        this.f16801e = aVar4;
        this.f16802f = aVar5;
        this.f16803g = aVar6;
    }

    @Override // javax.inject.a
    public final Object get() {
        Context context = (Context) this.f16798a.get();
        com.google.android.datatransport.runtime.backends.e eVar = (com.google.android.datatransport.runtime.backends.e) this.b.get();
        j jVar = (j) this.f16799c.get();
        z zVar = (z) this.f16800d.get();
        Executor executor = (Executor) this.f16801e.get();
        j jVar2 = (j) this.f16802f.get();
        com.google.android.material.shape.e eVar2 = new com.google.android.material.shape.e(22);
        com.moengage.pushbase.a aVar = new com.moengage.pushbase.a(21);
        j jVar3 = (j) this.f16803g.get();
        t tVar = new t();
        tVar.f16681a = context;
        tVar.b = eVar;
        tVar.f16682c = jVar;
        tVar.f16683d = zVar;
        tVar.f16684e = executor;
        tVar.f16685f = jVar2;
        tVar.f16686g = eVar2;
        tVar.f16687h = aVar;
        tVar.f16688i = jVar3;
        return tVar;
    }
}
