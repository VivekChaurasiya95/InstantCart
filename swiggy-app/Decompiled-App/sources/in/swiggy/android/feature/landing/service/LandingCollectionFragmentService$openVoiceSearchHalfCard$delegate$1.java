package in.swiggy.android.feature.landing.service;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionFragmentService$openVoiceSearchHalfCard$delegate$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        g gVar = (g) this.receiver;
        gVar.getClass();
        gVar.j("swiggy://explore?query=" + str + "&randomTrackingId=" + str2 + "&submitAction=VOICE_SEARCH", null, null);
        return Unit.f87273a;
    }
}
