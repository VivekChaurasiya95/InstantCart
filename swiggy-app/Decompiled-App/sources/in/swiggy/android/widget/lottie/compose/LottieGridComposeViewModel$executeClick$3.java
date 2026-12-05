package in.swiggy.android.widget.lottie.compose;

import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LottieGridComposeViewModel$executeClick$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        m mVar = (m) this.receiver;
        mVar.n.c(CappingMode.CLICK, mVar.p());
        return Unit.f87273a;
    }
}
