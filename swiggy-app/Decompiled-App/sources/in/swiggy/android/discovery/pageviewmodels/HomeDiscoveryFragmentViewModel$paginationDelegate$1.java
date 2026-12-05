package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.discovery.models.ApiSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HomeDiscoveryFragmentViewModel$paginationDelegate$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.koordinates.core.e eVar;
        c0 c0Var = (c0) this.receiver;
        if (!c0Var.e3 && (eVar = c0Var.d3) != null) {
            c0Var.m3 = false;
            c0Var.O4(eVar, ApiSource.Others);
        }
        return Unit.f87273a;
    }
}
