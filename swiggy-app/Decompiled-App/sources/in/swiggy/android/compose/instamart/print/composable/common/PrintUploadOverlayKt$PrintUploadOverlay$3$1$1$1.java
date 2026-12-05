package in.swiggy.android.compose.instamart.print.composable.common;

import in.swiggy.android.compose.instamart.print.viewmodel.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PrintUploadOverlayKt$PrintUploadOverlay$3$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        y yVar = (y) this.receiver;
        Pair pair = yVar.F;
        if (pair != null) {
            List list = (List) pair.f87263a;
            List list2 = (List) pair.b;
            yVar.F = null;
            yVar.W3(list, list2);
        }
        return Unit.f87273a;
    }
}
