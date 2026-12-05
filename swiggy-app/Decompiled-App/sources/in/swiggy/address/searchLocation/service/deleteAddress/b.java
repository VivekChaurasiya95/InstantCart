package in.swiggy.address.searchLocation.service.deleteAddress;

import in.swiggy.address.searchLocation.service.deleteAddress.state.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.oldapi.network.requests.h;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f28496a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f28497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f28498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f28499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.base.a f28500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f28501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f28502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u1 f28503i;

    public b(dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, k kVar, in.swiggy.android.swiggylocation.base.a aVar5) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        kVar.getClass();
        aVar5.getClass();
        this.f28496a = aVar;
        this.b = aVar2;
        this.f28497c = aVar3;
        this.f28498d = aVar4;
        this.f28499e = kVar;
        this.f28500f = aVar5;
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f28501g = j0VarB;
        this.f28502h = i.c(j0VarB);
    }

    public final void a(Address address, kotlinx.coroutines.d0 d0Var) {
        d0Var.getClass();
        h hVar = new h();
        hVar.mAddressId = address.getId();
        u1 u1Var = this.f28503i;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f28503i = i.o(new q(((in.swiggy.android.tejas.feature.address.v2.usecase.b) this.f28496a.get()).b(hVar), new DeleteAddressService$deleteAddress$1(this, address, d0Var, null), 3), d0Var);
    }

    public final void b(g gVar, kotlinx.coroutines.d0 d0Var) {
        n.w(d0Var, null, null, new DeleteAddressService$setDeleteAddressServiceState$1(this, gVar, null), 3);
    }
}
