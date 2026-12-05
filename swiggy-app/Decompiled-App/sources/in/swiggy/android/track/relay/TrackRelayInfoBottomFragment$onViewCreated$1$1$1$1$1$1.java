package in.swiggy.android.track.relay;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TrackRelayInfoBottomFragment$onViewCreated$1$1$1$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TrackRelayInfoBottomFragment trackRelayInfoBottomFragment = (TrackRelayInfoBottomFragment) this.receiver;
        trackRelayInfoBottomFragment.Z1 = true;
        trackRelayInfoBottomFragment.dismiss();
        return Unit.f87273a;
    }
}
