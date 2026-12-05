package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.persistence.j;
import com.google.android.datatransport.runtime.scheduling.persistence.l;

/* JADX INFO: loaded from: classes.dex */
public final class f implements com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16717a;
    public final javax.inject.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final javax.inject.a f16718c;

    public /* synthetic */ f(javax.inject.a aVar, javax.inject.a aVar2, int i2) {
        this.f16717a = i2;
        this.b = aVar;
        this.f16718c = aVar2;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f16717a;
        javax.inject.a aVar = this.b;
        switch (i2) {
            case 0:
                return new e((Context) ((d) aVar).b, (com.facebook.applinks.c) ((d) this.f16718c).get());
            default:
                return new j(new com.google.android.material.shape.e(22), new com.moengage.pushbase.a(21), com.google.android.datatransport.runtime.scheduling.persistence.a.f16807f, (l) aVar.get(), this.f16718c);
        }
    }
}
