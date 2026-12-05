package androidx.compose.ui.viewinterop;

import androidx.compose.ui.node.f0;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/f0;", "Landroidx/lifecycle/LifecycleOwner;", "it", "", "invoke", "(Landroidx/compose/ui/node/f0;Landroidx/lifecycle/LifecycleOwner;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class AndroidView_androidKt$updateViewHolderParams$3 extends Lambda implements Function2<f0, LifecycleOwner, Unit> {
    public static final AndroidView_androidKt$updateViewHolderParams$3 b = new AndroidView_androidKt$updateViewHolderParams$3(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        g.c((f0) obj).setLifecycleOwner((LifecycleOwner) obj2);
        return Unit.f87273a;
    }
}
