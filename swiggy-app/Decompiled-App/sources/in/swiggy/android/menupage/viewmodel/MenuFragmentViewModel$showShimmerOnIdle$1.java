package in.swiggy.android.menupage.viewmodel;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.e0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuFragmentViewModel$showShimmerOnIdle$1 extends FunctionReferenceImpl implements Function1<e0, Unit> {
    public final void e(e0 e0Var) {
        e0Var.getClass();
        s sVar = (s) this.receiver;
        sVar.getClass();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(sVar), null, null, new MenuFragmentViewModel$showAnimationOnIdle$1(sVar, e0Var, null), 3);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e((e0) obj);
        return Unit.f87273a;
    }
}
