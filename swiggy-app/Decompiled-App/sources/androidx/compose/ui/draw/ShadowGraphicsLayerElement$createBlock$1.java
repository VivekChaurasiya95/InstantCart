package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.w0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/w0;", "", "invoke", "(Landroidx/compose/ui/graphics/w0;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class ShadowGraphicsLayerElement$createBlock$1 extends Lambda implements Function1<w0, Unit> {
    public final /* synthetic */ q b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadowGraphicsLayerElement$createBlock$1(q qVar) {
        super(1);
        this.b = qVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        w0 w0Var = (w0) obj;
        q qVar = this.b;
        w0Var.x(w0Var.s.l0() * qVar.b);
        w0Var.y(qVar.f6932c);
        w0Var.d(qVar.f6933d);
        w0Var.c(qVar.f6934e);
        w0Var.C(qVar.f6935f);
        return Unit.f87273a;
    }
}
