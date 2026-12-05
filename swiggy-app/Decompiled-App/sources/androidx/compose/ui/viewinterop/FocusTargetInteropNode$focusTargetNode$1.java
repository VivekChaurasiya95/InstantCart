package androidx.compose.ui.viewinterop;

import androidx.compose.foundation.lazy.layout.x0;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.layout.q1;
import androidx.compose.ui.node.c0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FocusTargetInteropNode$focusTargetNode$1 extends FunctionReferenceImpl implements Function2<FocusStateImpl, FocusStateImpl, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean zIsFocused;
        FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
        FocusStateImpl focusStateImpl2 = (FocusStateImpl) obj2;
        m mVar = (m) this.receiver;
        if (mVar.n && (zIsFocused = focusStateImpl2.isFocused()) != focusStateImpl.isFocused()) {
            x0 x0Var = null;
            if (zIsFocused) {
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                c0.g(mVar, new FocusTargetInteropNode$retrievePinnableContainer$1(ref$ObjectRef, mVar));
                q1 q1Var = (q1) ref$ObjectRef.f87429a;
                if (q1Var != null) {
                    x0Var = (x0) q1Var;
                    x0Var.a();
                }
                mVar.r = x0Var;
            } else {
                x0 x0Var2 = mVar.r;
                if (x0Var2 != null) {
                    x0Var2.b();
                }
                mVar.r = null;
            }
        }
        return Unit.f87273a;
    }
}
