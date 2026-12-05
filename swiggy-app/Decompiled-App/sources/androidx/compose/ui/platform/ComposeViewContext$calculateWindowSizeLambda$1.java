package androidx.compose.ui.platform;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/k1;", "invoke", "()Landroidx/compose/ui/platform/k1;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class ComposeViewContext$calculateWindowSizeLambda$1 extends Lambda implements Function0<k1> {
    public final /* synthetic */ g1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeViewContext$calculateWindowSizeLambda$1(g1 g1Var) {
        super(0);
        this.b = g1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zB = androidx.compose.ui.unit.m.b(0L, 0L);
        View view = this.b.f8041a;
        return zB ? com.google.android.play.core.splitinstall.o.w(view) : h2.a(com.bumptech.glide.e.a(view.getContext()));
    }
}
