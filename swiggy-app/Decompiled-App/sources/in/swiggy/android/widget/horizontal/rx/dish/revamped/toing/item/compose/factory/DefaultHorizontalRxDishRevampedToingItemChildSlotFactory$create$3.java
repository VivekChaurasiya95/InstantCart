package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory;

import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DefaultHorizontalRxDishRevampedToingItemChildSlotFactory$create$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object failure;
        f fVar = (f) this.receiver;
        if (!fVar.f73404l) {
            try {
                k kVar = Result.b;
                failure = fVar.f73396d.g(fVar.f73394a);
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Object obj = fVar.f73405m;
            if (failure instanceof Result.Failure) {
                failure = obj;
            }
            fVar.f73405m = (String) failure;
            fVar.f73404l = true;
            LambdaSubscriber lambdaSubscriber = fVar.f73402j;
            if (lambdaSubscriber != null) {
                SubscriptionHelper.cancel(lambdaSubscriber);
            }
            fVar.f73402j = null;
            LambdaSubscriber lambdaSubscriber2 = fVar.f73403k;
            if (lambdaSubscriber2 != null) {
                SubscriptionHelper.cancel(lambdaSubscriber2);
            }
            fVar.f73403k = null;
        }
        return Unit.f87273a;
    }
}
