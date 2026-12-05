package in.swiggy.android.compose.instamart.print.composable;

import in.swiggy.android.compose.instamart.print.viewmodel.c0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.compose.instamart.print.viewmodel.k kVar = (in.swiggy.android.compose.instamart.print.viewmodel.k) this.receiver;
        String str = kVar.T;
        Object value = kVar.w.getValue();
        c0 c0Var = value instanceof c0 ? (c0) value : null;
        kVar.d4(str, c0Var != null ? c0Var.f33670d : null);
        return Unit.f87273a;
    }
}
