package in.swiggy.android.widget.compact.item.v2.compose.factory;

import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DefaultCompactItemV2ChildSlotFactory$create$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        c cVar = (c) this.receiver;
        if (!cVar.f69762m) {
            cVar.f69762m = true;
            io.reactivex.disposables.b bVar = cVar.f69760k;
            if (bVar != null) {
                bVar.dispose();
            }
            cVar.f69760k = null;
            LambdaSubscriber lambdaSubscriber = cVar.f69761l;
            if (lambdaSubscriber != null) {
                SubscriptionHelper.cancel(lambdaSubscriber);
            }
            cVar.f69761l = null;
        }
        return Unit.f87273a;
    }
}
