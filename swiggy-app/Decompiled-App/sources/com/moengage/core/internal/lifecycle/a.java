package com.moengage.core.internal.lifecycle;

import android.content.Context;
import android.content.Intent;
import com.moengage.core.internal.model.t;

/* JADX INFO: loaded from: classes.dex */
public final class a implements androidx.core.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24154a;
    public final Context b;

    public a(Context context, t tVar) {
        tVar.getClass();
        context.getClass();
        this.f24154a = tVar;
        this.b = context;
    }

    public final void a(Intent intent) {
        intent.getClass();
        t tVar = this.f24154a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.initialisation.g(this, 17), 7);
        tVar.c().e(new com.moengage.core.internal.executor.e("HANDLE_ACTIVITY_INTENT", false, new androidx.activity.d(16, intent, this)));
    }

    @Override // androidx.core.util.a
    public final void accept(Object obj) {
        Intent intent = (Intent) obj;
        t tVar = this.f24154a;
        intent.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.initialisation.g(this, 16), 7);
            a(intent);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.initialisation.g(this, 17), 4);
        }
    }
}
