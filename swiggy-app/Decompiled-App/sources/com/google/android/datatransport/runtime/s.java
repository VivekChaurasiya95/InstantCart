package com.google.android.datatransport.runtime;

import android.content.Context;
import androidx.work.impl.model.z;
import com.google.android.datatransport.cct.internal.t;

/* JADX INFO: loaded from: classes.dex */
public final class s implements com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16771a;
    public final javax.inject.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final javax.inject.a f16772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.datatransport.runtime.dagger.internal.b f16773d;

    public /* synthetic */ s(javax.inject.a aVar, javax.inject.a aVar2, com.google.android.datatransport.runtime.dagger.internal.b bVar, int i2) {
        this.f16771a = i2;
        this.b = aVar;
        this.f16772c = aVar2;
        this.f16773d = bVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f16771a;
        com.google.android.datatransport.runtime.dagger.internal.b bVar = this.f16773d;
        javax.inject.a aVar = this.f16772c;
        javax.inject.a aVar2 = this.b;
        switch (i2) {
            case 0:
                return new r(new com.google.android.material.shape.e(22), new com.moengage.pushbase.a(21), (com.google.android.datatransport.runtime.scheduling.a) ((com.google.android.datatransport.runtime.scheduling.b) aVar2).get(), (t) ((com.google.android.datatransport.runtime.scheduling.jobscheduling.g) aVar).get(), (androidx.work.impl.model.o) ((com.google.android.datatransport.runtime.scheduling.jobscheduling.h) bVar).get());
            default:
                return new z((Context) aVar2.get(), (com.google.android.datatransport.runtime.scheduling.persistence.j) aVar.get(), (com.google.android.datatransport.runtime.scheduling.jobscheduling.a) ((com.google.android.datatransport.runtime.scheduling.c) bVar).get());
        }
    }
}
