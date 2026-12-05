package in.swiggy.android.compose.instamart.print.composable;

import in.swiggy.android.analytics.utils.EventType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$3$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.compose.instamart.print.viewmodel.k kVar = (in.swiggy.android.compose.instamart.print.viewmodel.k) this.receiver;
        q0 q0Var = kVar.C;
        List list = (List) q0Var.getValue();
        if (list != null) {
            q0Var.k(null);
            kVar.l4(EventType.CLICK, "click-reupload", list);
            kVar.E.a(Unit.f87273a);
        }
        return Unit.f87273a;
    }
}
