package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.widget.rig.compose.kit.v1;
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
final /* synthetic */ class RigComposeWidgetFactory$createToingSlot$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        q0 q0Var = (q0) this.receiver;
        if (!q0Var.x) {
            q0Var.x = true;
            Iterator it = q0Var.s.iterator();
            while (it.hasNext()) {
                ((o0) it.next()).b.b.w.invoke();
            }
            v1 v1Var = q0Var.t;
            if (v1Var != null) {
                v1Var.f77828c.w.invoke();
            }
            LambdaSubscriber lambdaSubscriber = q0Var.y;
            if (lambdaSubscriber != null) {
                SubscriptionHelper.cancel(lambdaSubscriber);
            }
            q0Var.y = null;
        }
        return Unit.f87273a;
    }
}
