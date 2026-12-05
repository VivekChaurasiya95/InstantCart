package in.swiggy.android.feature.search;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchResultFlashViewModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        e0 e0Var = (e0) this.receiver;
        e0Var.Y2.f64086d = true;
        com.bumptech.glide.manager.a aVar = e0Var.X2;
        aVar.b = true;
        ((SearchItemsActionManager$cartAnimationManager$1) ((Function2) aVar.f15497c)).invoke(Boolean.FALSE, Boolean.TRUE);
        return Unit.f87273a;
    }
}
