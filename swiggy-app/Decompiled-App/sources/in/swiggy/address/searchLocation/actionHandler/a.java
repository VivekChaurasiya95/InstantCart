package in.swiggy.address.searchLocation.actionHandler;

import androidx.appcompat.view.f;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import in.swiggy.address.searchLocation.c;
import in.swiggy.address.searchLocation.ui.dialog.d;
import in.swiggy.address.searchLocation.ui.dialog.e;
import in.swiggy.address.ui.addAddress.b;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f28472a;

    public a(c cVar) {
        cVar.getClass();
        this.f28472a = cVar;
    }

    public final void a(b bVar) {
        c cVar = this.f28472a;
        cVar.getClass();
        q0 q0Var = cVar.n;
        q0Var.getClass();
        q0Var.l(null, bVar);
    }

    public final void b(s sVar) {
        c cVar = this.f28472a;
        q0 q0Var = cVar.K;
        e0 e0Var = cVar.o;
        f fVar = cVar.f28486m;
        in.swiggy.address.searchLocation.service.deleteAddress.b bVar = cVar.f28478e;
        boolean z = sVar instanceof d;
        in.swiggy.address.searchLocation.service.deleteAddress.state.d dVar = in.swiggy.address.searchLocation.service.deleteAddress.state.d.f28507a;
        if (!z) {
            if (!(sVar instanceof e)) {
                p.j();
                return;
            }
            fVar.d0((b) e0Var.f87960a.getValue(), (in.swiggy.koordinates.core.e) q0Var.getValue(), ((e) sVar).f28749c, "No");
            d0 viewModelScope = ViewModelKt.getViewModelScope(cVar);
            bVar.getClass();
            viewModelScope.getClass();
            bVar.b(dVar, viewModelScope);
            return;
        }
        b bVar2 = (b) e0Var.f87960a.getValue();
        in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) q0Var.getValue();
        Address address = ((d) sVar).f28748c;
        fVar.d0(bVar2, eVar, address, "Yes");
        cVar.Y3(true);
        bVar.a(address, ViewModelKt.getViewModelScope(cVar));
        d0 viewModelScope2 = ViewModelKt.getViewModelScope(cVar);
        viewModelScope2.getClass();
        bVar.b(dVar, viewModelScope2);
    }
}
