package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16714a;
    public final Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f16714a = i2;
        this.b = obj;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f16714a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new com.facebook.applinks.c(13, (Context) ((d) obj).b, new com.google.android.material.shape.e(22), new com.moengage.pushbase.a(21));
            default:
                return obj;
        }
    }
}
