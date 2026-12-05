package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/semantics/t;", "it", "", "invoke", "(Landroidx/compose/ui/semantics/t;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class AndroidComposeViewAccessibilityDelegateCompat$currentSemanticsNodes$1 extends Lambda implements Function1<androidx.compose.ui.semantics.t, Boolean> {
    public static final AndroidComposeViewAccessibilityDelegateCompat$currentSemanticsNodes$1 b = new AndroidComposeViewAccessibilityDelegateCompat$currentSemanticsNodes$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.compose.ui.semantics.n nVarK = ((androidx.compose.ui.semantics.t) obj).k();
        return Boolean.valueOf(nVarK.f8241a.c(androidx.compose.ui.semantics.w.B));
    }
}
