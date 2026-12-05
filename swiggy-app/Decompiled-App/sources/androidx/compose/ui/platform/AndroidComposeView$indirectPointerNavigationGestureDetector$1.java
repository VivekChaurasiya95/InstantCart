package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/e;", "it", "", "invoke-3ESFkO8", "(I)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class AndroidComposeView$indirectPointerNavigationGestureDetector$1 extends Lambda implements Function1<androidx.compose.ui.focus.e, Unit> {
    public final /* synthetic */ u b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidComposeView$indirectPointerNavigationGestureDetector$1(u uVar) {
        super(1);
        this.b = uVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((androidx.compose.ui.focus.m) this.b.getFocusOwner()).j(((androidx.compose.ui.focus.e) obj).f6955a, false);
        return Unit.f87273a;
    }
}
