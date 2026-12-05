package androidx.compose.ui.viewinterop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u00022\u001c\u0010\u0004\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/geometry/c;", "", "Landroidx/compose/ui/viewinterop/BringIntoViewRequester;", "it", "invoke", "(Lkotlin/jvm/functions/Function1;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class AndroidViewHolder$layoutNode$1$coreModifier$4 extends Lambda implements Function1<Function1<? super androidx.compose.ui.geometry.c, ? extends Unit>, Unit> {
    public final /* synthetic */ c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder$layoutNode$1$coreModifier$4(c cVar) {
        super(1);
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.b.q = (Function1) obj;
        return Unit.f87273a;
    }
}
