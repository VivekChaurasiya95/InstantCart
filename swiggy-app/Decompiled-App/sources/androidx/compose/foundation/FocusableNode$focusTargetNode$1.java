package androidx.compose.foundation;

import androidx.compose.ui.focus.FocusStateImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FocusableNode$focusTargetNode$1 extends FunctionReferenceImpl implements Function2<FocusStateImpl, FocusStateImpl, Unit> {
    public final void e(FocusStateImpl focusStateImpl, FocusStateImpl focusStateImpl2) {
        boolean zIsFocused;
        androidx.compose.foundation.lazy.layout.x0 x0Var;
        s0 s0Var = (s0) this.receiver;
        if (s0Var.n && (zIsFocused = focusStateImpl2.isFocused()) != focusStateImpl.isFocused()) {
            Function1 function1 = s0Var.r;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(zIsFocused));
            }
            b bVar = t0.o;
            if (zIsFocused) {
                kotlinx.coroutines.n.w(s0Var.O0(), null, null, new FocusableNode$onFocusStateChange$1(s0Var, null), 3);
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                androidx.compose.ui.node.c0.g(s0Var, new androidx.compose.animation.core.d(2, ref$ObjectRef, s0Var));
                androidx.compose.ui.layout.q1 q1Var = (androidx.compose.ui.layout.q1) ref$ObjectRef.f87429a;
                if (q1Var != null) {
                    x0Var = (androidx.compose.foundation.lazy.layout.x0) q1Var;
                    x0Var.a();
                } else {
                    x0Var = null;
                }
                s0Var.t = x0Var;
                androidx.compose.ui.node.g1 g1Var = s0Var.u;
                if (g1Var != null && g1Var.h1().n && s0Var.n) {
                    androidx.compose.ui.node.k.e(s0Var, bVar);
                }
            } else {
                androidx.compose.foundation.lazy.layout.x0 x0Var2 = s0Var.t;
                if (x0Var2 != null) {
                    x0Var2.b();
                }
                s0Var.t = null;
                if (s0Var.n) {
                    androidx.compose.ui.node.k.e(s0Var, bVar);
                }
            }
            androidx.compose.ui.node.c0.e(s0Var);
            androidx.compose.foundation.interaction.l lVar = s0Var.q;
            if (lVar != null) {
                androidx.compose.foundation.interaction.f fVar = s0Var.s;
                if (!zIsFocused) {
                    if (fVar != null) {
                        s0Var.d1(lVar, new androidx.compose.foundation.interaction.g(fVar));
                        s0Var.s = null;
                        return;
                    }
                    return;
                }
                if (fVar != null) {
                    s0Var.d1(lVar, new androidx.compose.foundation.interaction.g(fVar));
                    s0Var.s = null;
                }
                androidx.compose.foundation.interaction.f fVar2 = new androidx.compose.foundation.interaction.f();
                s0Var.d1(lVar, fVar2);
                s0Var.s = fVar2;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        e((FocusStateImpl) obj, (FocusStateImpl) obj2);
        return Unit.f87273a;
    }
}
