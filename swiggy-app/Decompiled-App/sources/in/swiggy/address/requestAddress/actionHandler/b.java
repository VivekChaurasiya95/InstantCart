package in.swiggy.address.requestAddress.actionHandler;

import androidx.appcompat.view.f;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.address.requestAddress.b f28372a;

    public b(in.swiggy.address.requestAddress.b bVar) {
        bVar.getClass();
        this.f28372a = bVar;
    }

    @Override // in.swiggy.address.requestAddress.actionHandler.a
    public final void m() {
        this.f28372a.K3(in.swiggy.address.requestAddress.navigation.b.f28401a);
    }

    @Override // in.swiggy.address.requestAddress.actionHandler.a
    public final void n() {
        in.swiggy.address.requestAddress.b bVar = this.f28372a;
        f fVar = bVar.f28375d;
        f.b0(fVar, "click-add-address", fVar.C(), null, 12);
        bVar.K3(in.swiggy.address.requestAddress.navigation.a.f28400a);
    }

    @Override // in.swiggy.address.requestAddress.actionHandler.a
    public final void o() {
        in.swiggy.address.requestAddress.b bVar = this.f28372a;
        String str = (String) bVar.f28382k.getValue();
        if (str == null) {
            return;
        }
        f fVar = bVar.f28373a;
        fVar.getClass();
        Address addressN = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) fVar.b)).n(str);
        if (addressN == null) {
            return;
        }
        f fVar2 = bVar.f28375d;
        fVar2.getClass();
        f.b0(fVar2, "click-share-address", fVar2.C(), fVar2.A(str), 8);
        q0 q0Var = bVar.f28384m;
        Boolean bool = Boolean.TRUE;
        q0Var.getClass();
        q0Var.l(null, bool);
        in.swiggy.address.searchLocation.service.shareAddress.a aVar = bVar.b;
        d0 viewModelScope = ViewModelKt.getViewModelScope(bVar);
        e eVar = o0.f88175a;
        aVar.b(addressN, viewModelScope, d.f88225a);
    }

    @Override // in.swiggy.address.requestAddress.actionHandler.a
    public final void p(String str) {
        in.swiggy.address.requestAddress.b bVar = this.f28372a;
        bVar.f28382k.k(str);
        f fVar = bVar.f28375d;
        if (str != null) {
            f.b0(fVar, "click-address-select", fVar.C(), fVar.A(str), 8);
        } else {
            fVar.getClass();
        }
    }
}
