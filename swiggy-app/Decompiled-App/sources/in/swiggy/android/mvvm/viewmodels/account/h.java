package in.swiggy.android.mvvm.viewmodels.account;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f58011a;

    public h(i iVar) {
        this.f58011a = iVar;
    }

    public final void a(Address address) {
        address.getClass();
        String id = address.getId();
        if (id == null) {
            id = "";
        }
        i iVar = this.f58011a;
        iVar.r4();
        iVar.u4("yes-delete-address-click", id, address.z());
        in.swiggy.android.tejas.oldapi.network.requests.h hVar = new in.swiggy.android.tejas.oldapi.network.requests.h();
        hVar.mAddressId = address.getId();
        in.swiggy.android.tejas.feature.address.v2.usecase.b bVar = iVar.G;
        if (bVar != null) {
            kotlinx.coroutines.flow.i.o(new q(bVar.b(hVar), new AddressFragmentViewModel$deleteAddressDialogActions$2$1$onDeleteAddress$1(iVar, address, null), 3), ViewModelKt.getViewModelScope(iVar));
        } else {
            Intrinsics.l("deleteAddressUseCase");
            throw null;
        }
    }
}
