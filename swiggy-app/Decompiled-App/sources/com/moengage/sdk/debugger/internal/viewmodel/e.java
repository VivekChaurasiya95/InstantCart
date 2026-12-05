package com.moengage.sdk.debugger.internal.viewmodel;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.moengage.core.internal.g;
import com.moengage.core.internal.model.t;
import com.moengage.richnotification.internal.builder.i;
import com.moengage.sdk.debugger.MoEDebuggerActivity;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements ViewModelProvider.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24888a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MoEDebuggerActivity f24889c;

    public e(int i2, t tVar, MoEDebuggerActivity moEDebuggerActivity) {
        tVar.getClass();
        this.f24888a = i2;
        this.b = tVar;
        this.f24889c = moEDebuggerActivity;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel create(Class cls) {
        t tVar = this.b;
        cls.getClass();
        try {
            if (cls.isAssignableFrom(d.class)) {
                int i2 = this.f24888a;
                com.google.android.play.core.integrity.d dVar = com.moengage.sdk.debugger.internal.a.f24862a;
                Context applicationContext = this.f24889c.getApplicationContext();
                applicationContext.getClass();
                tVar.getClass();
                return new d(i2, tVar, (com.moengage.sdk.debugger.internal.repository.a) com.moengage.sdk.debugger.internal.a.f24862a.f(tVar.f24462a.f24344a, new g(applicationContext, tVar, 3)));
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new i(this, 24), 4);
        }
        return super.create(cls);
    }
}
