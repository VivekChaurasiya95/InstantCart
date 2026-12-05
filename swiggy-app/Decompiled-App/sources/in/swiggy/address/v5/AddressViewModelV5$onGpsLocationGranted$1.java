package in.swiggy.address.v5;

import in.swiggy.address.v5.ui.errorDialog.data.g;
import in.swiggy.address.v5.ui.errorDialog.data.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AddressViewModelV5$onGpsLocationGranted$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        q0 q0Var = ((in.swiggy.address.v5.ui.errorDialog.c) this.receiver).b;
        i iVar = new i("Oops, we are unable to identify current location", "Search Manually", "Retry", true, g.f29040a, in.swiggy.address.v5.ui.errorDialog.data.d.f29037a);
        q0Var.getClass();
        q0Var.l(null, iVar);
        return Unit.f87273a;
    }
}
