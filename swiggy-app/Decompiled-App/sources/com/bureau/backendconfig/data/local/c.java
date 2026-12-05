package com.bureau.backendconfig.data.local;

import android.content.Context;
import com.bureau.base.Environment;
import dagger.internal.e;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15641a = 0;
    public final javax.inject.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.c f15642c;

    public c(dagger.internal.c cVar, javax.inject.a aVar) {
        this.f15642c = cVar;
        this.b = aVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f15641a;
        dagger.internal.c cVar = this.f15642c;
        javax.inject.a aVar = this.b;
        switch (i2) {
            case 0:
                return new a((Context) cVar.f27364a, (Environment) aVar.get());
            default:
                return new com.bureau.backendconfig.data.remote.a((com.bureau.backendconfig.network.a) aVar.get(), (String) cVar.f27364a);
        }
    }

    public c(javax.inject.a aVar, dagger.internal.c cVar) {
        this.b = aVar;
        this.f15642c = cVar;
    }
}
