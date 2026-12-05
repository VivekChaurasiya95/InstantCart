package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16814a;
    public final javax.inject.a b;

    public /* synthetic */ c(javax.inject.a aVar, int i2) {
        this.f16814a = i2;
        this.b = aVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f16814a;
        javax.inject.a aVar = this.b;
        switch (i2) {
            case 0:
                String packageName = ((Context) aVar.get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                com.google.gson.internal.c.s("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new l((Context) aVar.get(), Integer.valueOf(l.f16831d).intValue(), "com.google.android.datatransport.events");
        }
    }
}
