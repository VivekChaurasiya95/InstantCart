package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.node.f0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/f0;", "Lkotlin/Function1;", "", "it", "invoke", "(Landroidx/compose/ui/node/f0;Lkotlin/jvm/functions/Function1;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class AndroidView_androidKt$AndroidView$3$2 extends Lambda implements Function2<f0, Function1<View, ? extends Unit>, Unit> {
    public static final AndroidView_androidKt$AndroidView$3$2 b = new AndroidView_androidKt$AndroidView$3$2(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        g.c((f0) obj).setReleaseBlock((Function1) obj2);
        return Unit.f87273a;
    }
}
