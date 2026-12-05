package in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory;

import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DefaultHorizontalMenuItemV2ChildSlotFactory$create$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        f fVar = (f) this.receiver;
        if (!fVar.n) {
            fVar.n = true;
            LambdaSubscriber lambdaSubscriber = fVar.f73276l;
            if (lambdaSubscriber != null) {
                SubscriptionHelper.cancel(lambdaSubscriber);
            }
            fVar.f73276l = null;
            LambdaSubscriber lambdaSubscriber2 = fVar.f73277m;
            if (lambdaSubscriber2 != null) {
                SubscriptionHelper.cancel(lambdaSubscriber2);
            }
            fVar.f73277m = null;
        }
        return Unit.f87273a;
    }
}
