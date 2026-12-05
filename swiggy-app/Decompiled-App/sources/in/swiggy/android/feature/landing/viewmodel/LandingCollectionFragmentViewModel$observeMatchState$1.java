package in.swiggy.android.feature.landing.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionFragmentViewModel$observeMatchState$1 extends FunctionReferenceImpl implements Function1<in.swiggy.matchhours_kit.state.f, Boolean> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
        fVar.getClass();
        ((u) this.receiver).getClass();
        return Boolean.valueOf(in.swiggy.android.dodineoutwidgets.di.a.u(fVar));
    }
}
