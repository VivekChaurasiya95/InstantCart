package defpackage;

import com.bureau.backendconfig.b;
import com.bureau.base.Environment;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import com.google.gson.Gson;
import dagger.internal.c;
import dagger.internal.e;
import javax.inject.a;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27507a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f27508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f27509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f27510e;

    public /* synthetic */ i0(a aVar, a aVar2, a aVar3, e eVar, int i2) {
        this.f27507a = i2;
        this.b = aVar;
        this.f27508c = aVar2;
        this.f27509d = aVar3;
        this.f27510e = eVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f27507a;
        e eVar = this.f27510e;
        a aVar = this.f27509d;
        a aVar2 = this.f27508c;
        a aVar3 = this.b;
        switch (i2) {
            case 0:
                return new g0((Environment) aVar3.get(), (IOCoroutineDispatcher) aVar2.get(), (Gson) aVar.get(), ((Boolean) ((c) eVar).f27364a).booleanValue());
            default:
                return new com.bureau.backendconfig.data.repository.a((com.bureau.backendconfig.data.remote.a) aVar3.get(), (com.bureau.backendconfig.data.local.a) aVar2.get(), (Gson) aVar.get(), (b) eVar.get());
        }
    }
}
