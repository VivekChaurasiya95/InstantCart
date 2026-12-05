package in.swiggy.android.reels.viewmodel;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BytesViewModel$asDataModel$6 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        b bVar = (b) this.receiver;
        ObservableBoolean observableBoolean = bVar.o;
        observableBoolean.f(!observableBoolean.b);
        in.swiggy.android.mxn.feature.reels.analytics.b bVar2 = bVar.q;
        ReelListingEntity reelListingEntity = bVar.f62513i;
        String strE = reelListingEntity.getData().e();
        int i2 = bVar.f62514j;
        String strQ = reelListingEntity.getData().q();
        String str = bVar.f62516l.f59134a;
        boolean z = observableBoolean.b;
        bVar2.getClass();
        strE.getClass();
        strQ.getClass();
        str.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = bVar2.b;
        aVar.d(aVar.s(bVar2.f59124a, "reels_click_volume", strE, i2, "-", p0.g(new Pair("reel_id", strQ), new Pair("source", str), new Pair("volume", z ? "mute" : "unmute"))));
        return Unit.f87273a;
    }
}
