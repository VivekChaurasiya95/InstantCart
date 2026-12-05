package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionScreenKt$LandingCollectionChrome$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        j1 j1Var = (j1) this.receiver;
        in.swiggy.android.analytics.interfaces.a aVar = j1Var.f35092i;
        aVar.d(aVar.t(j1Var.U, "click-change-location", "-", 9999));
        in.swiggy.android.dagger.f7 f7Var = j1Var.H;
        in.swiggy.android.navigation.a aVar2 = f7Var.f39613a;
        in.swiggy.android.utils.c.r(f7Var.b, null, 145, null, 506);
        return Unit.f87273a;
    }
}
