package in.swiggy.android.widget.horizontal.menu.item.compose.factory;

import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DefaultHorizontalMenuItemChildSlotFactory$create$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        e eVar = (e) this.receiver;
        if (!eVar.f73145m) {
            eVar.f73145m = true;
            q0 q0Var = eVar.f73139g;
            Boolean bool = Boolean.FALSE;
            q0Var.getClass();
            q0Var.l(null, bool);
            LambdaSubscriber lambdaSubscriber = eVar.f73144l;
            if (lambdaSubscriber != null) {
                SubscriptionHelper.cancel(lambdaSubscriber);
            }
            eVar.f73144l = null;
        }
        return Unit.f87273a;
    }
}
