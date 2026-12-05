package in.swiggy.android.discovery.pageviewmodels;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HomeDiscoveryFragmentViewModel$discoverySearchViewModel$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m279invoke() {
        c0 c0Var = (c0) this.receiver;
        c0Var.B4 = true;
        c0Var.f4().e4(false);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), null, null, new HomeDiscoveryFragmentViewModel$collapseAppBarLayout$1(c0Var, null), 3);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        m279invoke();
        return Unit.f87273a;
    }
}
