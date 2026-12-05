package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.widget.rig.compose.kit.l1;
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
final /* synthetic */ class RigComposeWidgetFactory$createOptimisedSlot$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.widget.compose.kit.h0 h0Var;
        in.swiggy.android.widget.compose.kit.h0 h0Var2;
        u uVar = (u) this.receiver;
        if (!uVar.E) {
            uVar.E = true;
            Iterator it = uVar.y.iterator();
            while (it.hasNext()) {
                ((r) it.next()).b.w.invoke();
            }
            l1 l1Var = uVar.A;
            if (l1Var != null && (h0Var2 = l1Var.b) != null) {
                h0Var2.w.invoke();
            }
            l1 l1Var2 = uVar.B;
            if (l1Var2 != null && (h0Var = l1Var2.b) != null) {
                h0Var.w.invoke();
            }
            LambdaSubscriber lambdaSubscriber = uVar.F;
            if (lambdaSubscriber != null) {
                SubscriptionHelper.cancel(lambdaSubscriber);
            }
            uVar.F = null;
        }
        return Unit.f87273a;
    }
}
