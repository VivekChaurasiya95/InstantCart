package in.swiggy.android.irctc.fragment;

import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class IrctcFragmentViewModel$configureHeaderViewModels$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        d dVar = (d) this.receiver;
        dVar.getClass();
        if (!StringsKt.T(str) && !str.equals(dVar.c8)) {
            ICartOperationsService iCartOperationsService = dVar.O7;
            if (iCartOperationsService == null) {
                Intrinsics.l("cartOperationsService");
                throw null;
            }
            iCartOperationsService.clearAllFoodCarts(MroCartScope.IRCTC.getScopeValue());
            k0 k0Var = dVar.N3;
            if (k0Var != null) {
                k0Var.b0(false, false);
            }
            dVar.c8 = str;
            dVar.l8 = null;
            dVar.j8 = false;
            dVar.f8().k(str);
            dVar.f8().l(null);
            dVar.f8().j(null);
            dVar.K7();
            dVar.g8(ApiSource.Manual);
        }
        return Unit.f87273a;
    }
}
