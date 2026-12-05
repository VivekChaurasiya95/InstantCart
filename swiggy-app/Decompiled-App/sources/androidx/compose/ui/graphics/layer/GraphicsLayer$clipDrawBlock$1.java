package androidx.compose.ui.graphics.layer;

import androidx.appcompat.app.v;
import androidx.work.impl.model.z;
import defpackage.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/d;", "", "invoke", "(Landroidx/compose/ui/graphics/drawscope/d;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class GraphicsLayer$clipDrawBlock$1 extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.d, Unit> {
    public final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraphicsLayer$clipDrawBlock$1(b bVar) {
        super(1);
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
        b bVar = this.b;
        androidx.compose.ui.graphics.l lVar = bVar.f7142l;
        if (bVar.n && bVar.w && lVar != null) {
            z zVarX0 = dVar.x0();
            long jY = zVarX0.y();
            zVarX0.k().save();
            try {
                ((z) ((v) zVarX0.b).b).k().b(lVar);
                bVar.c(dVar);
            } finally {
                w.C(zVarX0, jY);
            }
        } else {
            bVar.c(dVar);
        }
        return Unit.f87273a;
    }
}
