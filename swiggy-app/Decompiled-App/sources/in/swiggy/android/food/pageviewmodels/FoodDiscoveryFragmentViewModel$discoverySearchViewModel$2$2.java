package in.swiggy.android.food.pageviewmodels;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragmentViewModel$discoverySearchViewModel$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m301invoke() {
        y yVar = (y) this.receiver;
        yVar.q6 = true;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), null, null, new FoodDiscoveryFragmentViewModel$collapseAppBarLayout$1(yVar, null), 3);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        m301invoke();
        return Unit.f87273a;
    }
}
