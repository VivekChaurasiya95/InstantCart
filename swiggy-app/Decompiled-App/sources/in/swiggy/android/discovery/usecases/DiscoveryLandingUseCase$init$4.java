package in.swiggy.android.discovery.usecases;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DiscoveryLandingUseCase$init$4 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        y yVar = (y) this.receiver;
        in.swiggy.android.feature.home.c cVar = yVar.X;
        if (cVar != null && cVar.h()) {
            in.swiggy.android.discovery.utils.s sVar = (in.swiggy.android.discovery.utils.s) yVar.e4().get();
            if (sVar.f43229h) {
                sVar.f43230i = true;
            } else {
                sVar.a();
            }
        }
        return Unit.f87273a;
    }
}
