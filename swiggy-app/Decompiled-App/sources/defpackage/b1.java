package defpackage;

import com.bureau.backendconfig.BureauBackendConfigInternal;
import com.bureau.base.Environment;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import dagger.internal.c;
import dagger.internal.e;
import javax.inject.a;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f12932a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f12933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f12934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k0 f12935e;

    public b1(e eVar, c cVar, e eVar2, e eVar3, k0 k0Var) {
        this.f12932a = eVar;
        this.b = cVar;
        this.f12933c = eVar2;
        this.f12934d = eVar3;
        this.f12935e = k0Var;
    }

    @Override // javax.inject.a
    public final Object get() {
        o1 o1Var = new o1((t1) this.f12932a.get(), (Environment) this.b.get());
        o1Var.f88794a = (IOCoroutineDispatcher) this.f12933c.get();
        o1Var.b = (com.bureau.base.a) this.f12934d.get();
        o1Var.f88795c = (BureauBackendConfigInternal) this.f12935e.get();
        return o1Var;
    }
}
