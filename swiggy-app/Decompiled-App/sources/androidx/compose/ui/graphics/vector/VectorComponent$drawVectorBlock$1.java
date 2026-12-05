package androidx.compose.ui.graphics.vector;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/d;", "", "invoke", "(Landroidx/compose/ui/graphics/drawscope/d;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class VectorComponent$drawVectorBlock$1 extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.d, Unit> {
    public final /* synthetic */ d0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VectorComponent$drawVectorBlock$1(d0 d0Var) {
        super(1);
        this.b = d0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
        d0 d0Var = this.b;
        c cVar = d0Var.b;
        float f2 = d0Var.f7294k;
        float f3 = d0Var.f7295l;
        androidx.work.impl.model.z zVarX0 = dVar.x0();
        long jY = zVarX0.y();
        zVarX0.k().save();
        try {
            ((androidx.appcompat.app.v) zVarX0.b).x(f2, f3, 0L);
            cVar.a(dVar);
            return Unit.f87273a;
        } finally {
            defpackage.w.C(zVarX0, jY);
        }
    }
}
