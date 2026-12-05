package com.mixpanel.android.sessionreplay;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f23622a;
    public final /* synthetic */ b b;

    public a(d0 d0Var, b bVar) {
        this.f23622a = d0Var;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(this.f23622a, m.f88127a, null, new ForegroundAwaiter$waitForForeground$2$1$1$1(this.b, null), 2);
        return Unit.f87273a;
    }
}
