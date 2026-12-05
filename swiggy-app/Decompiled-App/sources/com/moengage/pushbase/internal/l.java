package com.moengage.pushbase.internal;

import android.content.Context;
import com.moengage.core.internal.model.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f24692a = new com.google.android.play.core.integrity.d(2);
    public static final com.google.android.play.core.integrity.d b = new com.google.android.play.core.integrity.d(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f24693c = new com.google.android.play.core.integrity.d(2);

    public static com.moengage.pushbase.internal.repository.b a(t tVar) {
        tVar.getClass();
        return (com.moengage.pushbase.internal.repository.b) b.f(tVar.f24462a.f24344a, new com.moengage.pushamp.internal.e(8));
    }

    public static k b(t tVar) {
        return (k) f24693c.f(tVar.f24462a.f24344a, new com.moengage.core.internal.data.reports.n(tVar, 1));
    }

    public static com.moengage.pushbase.internal.repository.d c(Context context, t tVar) {
        context.getClass();
        tVar.getClass();
        return (com.moengage.pushbase.internal.repository.d) f24692a.f(tVar.f24462a.f24344a, new com.moengage.core.internal.g(context, tVar, 2));
    }
}
