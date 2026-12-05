package androidx.compose.ui.viewinterop;

import androidx.compose.ui.node.f0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/f0;", "Landroidx/compose/ui/unit/LayoutDirection;", "it", "", "invoke", "(Landroidx/compose/ui/node/f0;Landroidx/compose/ui/unit/LayoutDirection;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class AndroidView_androidKt$updateViewHolderParams$5 extends Lambda implements Function2<f0, LayoutDirection, Unit> {
    public static final AndroidView_androidKt$updateViewHolderParams$5 b = new AndroidView_androidKt$updateViewHolderParams$5(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ViewFactoryHolder viewFactoryHolderC = g.c((f0) obj);
        int i2 = f.f8789a[((LayoutDirection) obj2).ordinal()];
        int i3 = 1;
        if (i2 == 1) {
            i3 = 0;
        } else if (i2 != 2) {
            p.j();
            return null;
        }
        viewFactoryHolderC.setLayoutDirection(i3);
        return Unit.f87273a;
    }
}
