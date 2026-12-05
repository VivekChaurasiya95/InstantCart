package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.discovery.models.ApiSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DiscoveryListingUseCase$populateViewModels$3$4$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        o0 o0Var = (o0) this.receiver;
        ObservableBoolean observableBoolean = o0Var.p3;
        observableBoolean.f(false);
        observableBoolean.b();
        o0Var.m5(ApiSource.Filters);
        return Unit.f87273a;
    }
}
