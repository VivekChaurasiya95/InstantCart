package in.swiggy.address.searchLocation.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28842a;
    public final /* synthetic */ in.swiggy.address.searchLocation.actionHandler.a b;

    public /* synthetic */ j(in.swiggy.address.searchLocation.actionHandler.a aVar, int i2) {
        this.f28842a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f28842a;
        in.swiggy.address.searchLocation.actionHandler.a aVar = this.b;
        switch (i2) {
            case 0:
                aVar.f28472a.N3(false);
                break;
            case 1:
                in.swiggy.address.searchLocation.c cVar = aVar.f28472a;
                cVar.N3(false);
                cVar.Z3(in.swiggy.address.searchLocation.service.navigation.f.f28518a);
                break;
            default:
                in.swiggy.address.searchLocation.c cVar2 = aVar.f28472a;
                androidx.appcompat.view.f fVar = cVar2.f28486m;
                in.swiggy.address.ui.addAddress.b bVar = (in.swiggy.address.ui.addAddress.b) cVar2.o.f87960a.getValue();
                in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) cVar2.K.getValue();
                fVar.getClass();
                bVar.getClass();
                androidx.appcompat.view.f.c0(fVar, "click-login-button", fVar.D(bVar, eVar), null, 12);
                cVar2.Z3(in.swiggy.address.searchLocation.service.navigation.e.f28517a);
                break;
        }
        return Unit.f87273a;
    }
}
