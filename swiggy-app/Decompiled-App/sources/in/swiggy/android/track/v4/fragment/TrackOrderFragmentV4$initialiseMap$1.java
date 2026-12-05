package in.swiggy.android.track.v4.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TrackOrderFragmentV4$initialiseMap$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public TrackOrderFragmentV4$initialiseMap$1(TrackOrderFragmentV4 trackOrderFragmentV4) {
        super(0, trackOrderFragmentV4, TrackOrderFragmentV4.class, "onMapReady", "onMapReady()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TrackOrderFragmentV4 trackOrderFragmentV4 = (TrackOrderFragmentV4) this.receiver;
        int i2 = TrackOrderFragmentV4.i2;
        if (trackOrderFragmentV4.F1()) {
            trackOrderFragmentV4.e2 = true;
            trackOrderFragmentV4.H1();
        }
        return Unit.f87273a;
    }
}
