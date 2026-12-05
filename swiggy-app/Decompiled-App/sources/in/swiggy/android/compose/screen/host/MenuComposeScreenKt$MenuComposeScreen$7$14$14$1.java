package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuComposeScreenKt$MenuComposeScreen$7$14$14$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        pb pbVar = (pb) this.receiver;
        kotlinx.coroutines.flow.q0 q0Var = pbVar.u2;
        wb wbVar = (wb) q0Var.getValue();
        if (wbVar.f35840a) {
            q0Var.l(null, wb.a(wbVar, false, true, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 253));
            pb.t4(pbVar, pbVar.a4());
        }
        return Unit.f87273a;
    }
}
