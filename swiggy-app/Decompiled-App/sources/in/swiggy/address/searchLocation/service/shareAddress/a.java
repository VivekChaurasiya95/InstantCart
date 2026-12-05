package in.swiggy.address.searchLocation.service.shareAddress;

import android.graphics.drawable.Drawable;
import in.swiggy.android.dls.g;
import in.swiggy.android.foodcartcommons.services.c;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.dls.componentkit.snackbar.datamodels.b;
import in.swiggy.dls.componentkit.snackbar.datamodels.e;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f28552a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f28553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j0 f28554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f28555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u1 f28556f;

    public a(dagger.a aVar, dagger.a aVar2, k kVar) {
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        this.f28552a = aVar;
        this.b = aVar2;
        this.f28553c = kVar;
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f28554d = j0VarB;
        this.f28555e = i.c(j0VarB);
    }

    public static final Object a(a aVar, String str, c cVar, d dVar) {
        k kVar = aVar.f28553c;
        Drawable drawableMutate = kVar.f(in.swiggy.android.dls.i.dls_generic_circular_warning_filled_24dp).mutate();
        drawableMutate.getClass();
        drawableMutate.setTint(kVar.a(g.errorRed1));
        Object objEmit = aVar.f28554d.emit(new in.swiggy.address.searchLocation.service.shareAddress.state.d(new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (e) new b(drawableMutate, new com.swiggy.sand.badges.v1.a(20)), (e) null, 2500L, false, (in.swiggy.android.dls.a) null, 84), cVar), dVar);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
    }

    public final void b(Address address, kotlinx.coroutines.d0 d0Var, z zVar) {
        String id;
        d0Var.getClass();
        zVar.getClass();
        if (((f) ((in.swiggy.android.repositories.interfaces.a) this.f28552a.get())).T() && (id = address.getId()) != null) {
            u1 u1Var = this.f28556f;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.f28556f = n.w(d0Var, zVar, null, new ShareAddressService$shareAddress$1(this, id, null), 2);
        }
    }
}
