package in.swiggy.address.searchLocation;

import androidx.appcompat.view.f;
import androidx.work.impl.model.p;
import in.swiggy.address.searchLocation.service.deleteAddress.state.g;
import in.swiggy.address.searchLocation.service.navigation.i;
import in.swiggy.address.searchLocation.service.navigation.k;
import in.swiggy.address.searchLocation.service.navigation.n;
import in.swiggy.address.searchLocation.service.navigation.o;
import in.swiggy.address.searchLocation.service.shareAddress.state.e;
import in.swiggy.address.searchLocation.sources.searchAddress.state.j;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28474a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f28474a = i2;
        this.b = cVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, d dVar) {
        int i2 = this.f28474a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                e eVar = (e) obj;
                if (eVar instanceof in.swiggy.address.searchLocation.service.shareAddress.state.c) {
                    cVar.Y3(false);
                    cVar.X3(new n(((in.swiggy.address.searchLocation.service.shareAddress.state.c) eVar).f28557a));
                } else {
                    if (!(eVar instanceof in.swiggy.address.searchLocation.service.shareAddress.state.d)) {
                        p.j();
                        return null;
                    }
                    cVar.Y3(false);
                    cVar.X3(new o(((in.swiggy.address.searchLocation.service.shareAddress.state.d) eVar).f28558a));
                }
                return Unit.f87273a;
            case 1:
                g gVar = (g) obj;
                if (Intrinsics.e(gVar, in.swiggy.address.searchLocation.service.deleteAddress.state.c.f28506a)) {
                    cVar.Y3(false);
                    cVar.X3(i.f28523a);
                } else if (Intrinsics.e(gVar, in.swiggy.address.searchLocation.service.deleteAddress.state.d.f28507a)) {
                    cVar.A.k(null);
                } else if (gVar instanceof in.swiggy.address.searchLocation.service.deleteAddress.state.e) {
                    f fVar = cVar.f28486m;
                    in.swiggy.address.ui.addAddress.b bVar = (in.swiggy.address.ui.addAddress.b) cVar.o.f87960a.getValue();
                    in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) cVar.K.getValue();
                    in.swiggy.address.searchLocation.service.deleteAddress.state.e eVar3 = (in.swiggy.address.searchLocation.service.deleteAddress.state.e) gVar;
                    Address address = eVar3.f28508a;
                    fVar.getClass();
                    bVar.getClass();
                    f.e0(fVar, "impression-delete-pop-up", fVar.D(bVar, eVar2), f.z(address), 8);
                    q0 q0Var = cVar.A;
                    in.swiggy.address.searchLocation.ui.dialog.c cVar2 = new in.swiggy.address.searchLocation.ui.dialog.c(eVar3.b, eVar3.f28509c, in.swiggy.android.listingkit.e.K(eVar3.f28510d), in.swiggy.android.listingkit.e.K(eVar3.f28511e));
                    q0Var.getClass();
                    q0Var.l(null, cVar2);
                } else {
                    if (!(gVar instanceof in.swiggy.address.searchLocation.service.deleteAddress.state.f)) {
                        p.j();
                        return null;
                    }
                    cVar.Y3(false);
                    f fVar2 = cVar.f28486m;
                    in.swiggy.address.ui.addAddress.b bVar2 = (in.swiggy.address.ui.addAddress.b) cVar.o.f87960a.getValue();
                    in.swiggy.koordinates.core.e eVar4 = (in.swiggy.koordinates.core.e) cVar.K.getValue();
                    in.swiggy.dls.componentkit.snackbar.datamodels.g gVar2 = ((in.swiggy.address.searchLocation.service.deleteAddress.state.f) gVar).f28512a;
                    String str = gVar2.f82056a;
                    fVar2.getClass();
                    bVar2.getClass();
                    str.getClass();
                    f.e0(fVar2, "impression-delete-snackbar", fVar2.D(bVar2, eVar4), f.B(str), 8);
                    cVar.X3(new o(gVar2));
                }
                return Unit.f87273a;
            case 2:
                j jVar = (j) obj;
                if (jVar instanceof in.swiggy.address.searchLocation.sources.searchAddress.state.g) {
                    in.swiggy.address.searchLocation.sources.searchAddress.state.g gVar3 = (in.swiggy.address.searchLocation.sources.searchAddress.state.g) jVar;
                    cVar.Z3(new in.swiggy.address.searchLocation.service.navigation.h(false, gVar3.f28625a, gVar3.b, gVar3.f28626c));
                } else if (jVar instanceof in.swiggy.address.searchLocation.sources.searchAddress.state.h) {
                    in.swiggy.address.searchLocation.sources.searchAddress.state.h hVar = (in.swiggy.address.searchLocation.sources.searchAddress.state.h) jVar;
                    cVar.Z3(new k(hVar.f28627a, hVar.b, hVar.f28628c, false));
                } else if (Intrinsics.e(jVar, in.swiggy.address.searchLocation.sources.searchAddress.state.f.f28624a)) {
                    cVar.W3();
                } else {
                    if (!(jVar instanceof in.swiggy.address.searchLocation.sources.searchAddress.state.i)) {
                        p.j();
                        return null;
                    }
                    cVar.X3(new o(((in.swiggy.address.searchLocation.sources.searchAddress.state.i) jVar).f28629a));
                }
                return Unit.f87273a;
            case 3:
                in.swiggy.address.searchLocation.service.nuxService.state.c cVar3 = (in.swiggy.address.searchLocation.service.nuxService.state.c) obj;
                if (cVar3 instanceof in.swiggy.address.searchLocation.service.nuxService.state.a) {
                    cVar.W3();
                } else {
                    if (!Intrinsics.e(cVar3, in.swiggy.address.searchLocation.service.nuxService.state.b.f28549a)) {
                        p.j();
                        return null;
                    }
                    if (((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) cVar.f28481h.get())).K()) {
                        cVar.Z3(in.swiggy.address.searchLocation.service.navigation.g.f28519a);
                    } else {
                        cVar.Z3(in.swiggy.address.searchLocation.service.navigation.d.f28516a);
                    }
                }
                return Unit.f87273a;
            default:
                if (((CharSequence) cVar.x.getValue()).length() == 0) {
                    cVar.Q3();
                    f fVar3 = cVar.f28486m;
                    fVar3.getClass();
                    f.e0(fVar3, "sorting-screenview", "refresh-search-location-page", "-", 8);
                }
                return Unit.f87273a;
        }
    }
}
