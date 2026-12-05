package in.swiggy.android.widget.rig.compose.factory;

import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RigComposeWidgetFactory$createBaseSlot$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        e eVar = (e) this.receiver;
        if (!eVar.D) {
            eVar.D = true;
            Iterator it = eVar.y.iterator();
            while (it.hasNext()) {
                ((in.swiggy.android.widget.rig.compose.kit.g) it.next()).b.w.invoke();
            }
            LambdaSubscriber lambdaSubscriber = eVar.C;
            if (lambdaSubscriber != null) {
                SubscriptionHelper.cancel(lambdaSubscriber);
            }
            eVar.C = null;
        }
        return Unit.f87273a;
    }
}
