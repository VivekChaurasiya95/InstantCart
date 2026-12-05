package in.swiggy.android.feature.landing.viewmodel;

import in.swiggy.android.mndutils.navigation.w1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionFragmentViewModel$observeMatchState$2 extends FunctionReferenceImpl implements Function1<in.swiggy.matchhours_kit.state.f, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
        u uVar = (u) this.receiver;
        if (fVar != null) {
            uVar.c4.setValue(new in.swiggy.android.commons.utils.l(new w1(fVar)));
        } else {
            uVar.getClass();
        }
        return Unit.f87273a;
    }
}
