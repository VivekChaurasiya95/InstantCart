package androidx.work.impl.constraints.controllers;

import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f12535a;
    public final /* synthetic */ n b;

    public a(b bVar, n nVar) {
        this.f12535a = bVar;
        this.b = nVar;
    }

    public final void a(Object obj) {
        b bVar = this.f12535a;
        Object bVar2 = bVar.e(obj) ? new androidx.work.impl.constraints.b(bVar.d()) : androidx.work.impl.constraints.a.f12530a;
        m mVar = (m) this.b;
        mVar.getClass();
        mVar.g(bVar2);
    }
}
