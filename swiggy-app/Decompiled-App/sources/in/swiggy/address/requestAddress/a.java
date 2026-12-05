package in.swiggy.address.requestAddress;

import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import in.swiggy.address.requestAddress.navigation.f;
import in.swiggy.address.searchLocation.service.shareAddress.state.c;
import in.swiggy.address.searchLocation.service.shareAddress.state.e;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.dls.componentkit.snackbar.datamodels.g;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f28371a;

    public a(b bVar) {
        this.f28371a = bVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, d dVar) {
        Address addressN;
        e eVar = (e) obj;
        boolean z = eVar instanceof c;
        b bVar = this.f28371a;
        if (z) {
            q0 q0Var = bVar.f28384m;
            Boolean bool = Boolean.FALSE;
            q0Var.getClass();
            q0Var.l(null, bool);
            n.w(ViewModelKt.getViewModelScope(bVar), null, null, new RequestAddressViewModel$setActionState$1(bVar, new f(((c) eVar).f28557a), null), 3);
        } else {
            if (!(eVar instanceof in.swiggy.address.searchLocation.service.shareAddress.state.d)) {
                p.j();
                return null;
            }
            androidx.appcompat.view.f fVar = bVar.f28375d;
            String str = (String) bVar.f28382k.getValue();
            in.swiggy.address.searchLocation.service.shareAddress.state.d dVar2 = (in.swiggy.address.searchLocation.service.shareAddress.state.d) eVar;
            g gVar = dVar2.f28558a;
            String str2 = gVar.f82056a;
            fVar.getClass();
            if (str != null && (addressN = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) ((androidx.appcompat.view.f) fVar.f370d).b)).n(str)) != null) {
                in.swiggy.android.foodcartcommons.services.c cVar = dVar2.b;
                if (cVar.equals(in.swiggy.address.searchLocation.service.shareAddress.state.b.b)) {
                    String id = addressN.getId();
                    String strC = fVar.C();
                    String strA = fVar.A(id);
                    Map mapQ = androidx.compose.ui.unit.a.q("error_message", str2);
                    in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) fVar.f371e;
                    aVar.a(aVar.s("share-address-screen", "impression-internet-failure", strC, 9999, strA, mapQ));
                } else {
                    if (!cVar.equals(in.swiggy.address.searchLocation.service.shareAddress.state.a.b)) {
                        p.j();
                        return null;
                    }
                    String id2 = addressN.getId();
                    String strC2 = fVar.C();
                    String strA2 = fVar.A(id2);
                    Map mapQ2 = androidx.compose.ui.unit.a.q("error_message", str2);
                    in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) fVar.f371e;
                    aVar2.a(aVar2.s("share-address-screen", "impression-api-failure", strC2, 9999, strA2, mapQ2));
                }
            }
            q0 q0Var2 = bVar.f28384m;
            Boolean bool2 = Boolean.FALSE;
            q0Var2.getClass();
            q0Var2.l(null, bool2);
            n.w(ViewModelKt.getViewModelScope(bVar), null, null, new RequestAddressViewModel$setActionState$1(bVar, new in.swiggy.address.requestAddress.navigation.g(gVar), null), 3);
        }
        return Unit.f87273a;
    }
}
