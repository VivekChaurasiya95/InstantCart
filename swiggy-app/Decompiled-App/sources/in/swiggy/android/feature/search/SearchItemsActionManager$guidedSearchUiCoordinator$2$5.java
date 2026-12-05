package in.swiggy.android.feature.search;

import androidx.databinding.ObservableField;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$guidedSearchUiCoordinator$2$5 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.feature.search.facets.f fVar;
        in.swiggy.android.feature.search.facets.f fVar2;
        e0 e0Var = (e0) this.receiver;
        e0Var.d0();
        e0Var.A2.f(false);
        e0Var.s0(false);
        ObservableField observableField = e0Var.x2;
        if (observableField != null && (fVar2 = (in.swiggy.android.feature.search.facets.f) observableField.b) != null) {
            fVar2.A1(false);
        }
        if (observableField != null && (fVar = (in.swiggy.android.feature.search.facets.f) observableField.b) != null) {
            fVar.J1();
        }
        return Unit.f87273a;
    }
}
