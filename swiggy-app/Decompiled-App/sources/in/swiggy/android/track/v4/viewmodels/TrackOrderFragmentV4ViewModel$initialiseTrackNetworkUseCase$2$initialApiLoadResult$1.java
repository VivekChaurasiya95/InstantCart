package in.swiggy.android.track.v4.viewmodels;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TrackOrderFragmentV4ViewModel$initialiseTrackNetworkUseCase$2$initialApiLoadResult$1 extends FunctionReferenceImpl implements Function0<in.swiggy.android.track.v4.performance.e> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.track.v4.repository.e eVar = ((p) this.receiver).f67600e;
        return new in.swiggy.android.track.v4.performance.e(eVar.f66964a, eVar.b, eVar.f66965c, eVar.f66966d);
    }
}
