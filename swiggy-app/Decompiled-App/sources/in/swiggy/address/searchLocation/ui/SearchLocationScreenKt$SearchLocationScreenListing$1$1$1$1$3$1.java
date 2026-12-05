package in.swiggy.address.searchLocation.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$3$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.address.searchLocation.c cVar = ((in.swiggy.address.searchLocation.actionHandler.a) this.receiver).f28472a;
        androidx.appcompat.view.f fVar = cVar.f28486m;
        in.swiggy.address.ui.addAddress.b bVar = (in.swiggy.address.ui.addAddress.b) cVar.o.f87960a.getValue();
        in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) cVar.K.getValue();
        fVar.getClass();
        bVar.getClass();
        androidx.appcompat.view.f.c0(fVar, "click-request-address", fVar.D(bVar, eVar), null, 12);
        cVar.X3(in.swiggy.address.searchLocation.service.navigation.j.f28524a);
        return Unit.f87273a;
    }
}
