package com.swiggy.android.dw.renderer.view.ui.behaviour;

import android.view.View;
import androidx.concurrent.futures.q;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil3.disk.a f25711a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f25712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f25713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25715f;

    public a(coil3.disk.a aVar) {
        com.mixpanel.android.sessionreplay.models.a aVar2 = new com.mixpanel.android.sessionreplay.models.a(7);
        com.mixpanel.android.sessionreplay.models.a aVar3 = new com.mixpanel.android.sessionreplay.models.a(8);
        this.f25711a = aVar;
        this.b = aVar2;
        this.f25712c = aVar3;
    }

    public final void a() {
        q qVar = this.f25713d;
        if (qVar != null) {
            n.h(qVar, null);
        }
        this.f25713d = null;
        this.f25714e = false;
    }

    public final void b(View view) {
        view.getClass();
        if (!this.f25715f || this.f25714e) {
            return;
        }
        this.f25714e = true;
        w1 w1VarD = n.d();
        e eVar = o0.f88175a;
        q qVarA = n.a(g.c(w1VarD, m.f88127a.f87714d));
        this.f25713d = qVarA;
        n.w(qVarA, null, null, new AnchorEmitter$schedule$1(this, view, null), 3);
    }
}
