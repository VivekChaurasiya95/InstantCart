package in.swiggy.android.compose.instamart.print.composable;

import in.swiggy.android.analytics.utils.EventType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartPrintPreviewScreenKt$PreviewBody$1$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        in.swiggy.android.compose.instamart.print.viewmodel.k kVar = (in.swiggy.android.compose.instamart.print.viewmodel.k) this.receiver;
        kVar.getClass();
        in.swiggy.android.compose.instamart.print.viewmodel.k.j4(kVar, EventType.CLICK, "click-delete", androidx.compose.ui.unit.a.q("docID", str), 8);
        kVar.f4(str);
        return Unit.f87273a;
    }
}
