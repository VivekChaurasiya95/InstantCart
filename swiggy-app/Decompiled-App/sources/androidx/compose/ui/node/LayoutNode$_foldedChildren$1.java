package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LayoutNode$_foldedChildren$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ f0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutNode$_foldedChildren$1(f0 f0Var) {
        super(0);
        this.b = f0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        j0 j0Var = this.b.H;
        j0Var.p.A = true;
        q0 q0Var = j0Var.q;
        if (q0Var != null) {
            q0Var.c1();
        }
        return Unit.f87273a;
    }
}
