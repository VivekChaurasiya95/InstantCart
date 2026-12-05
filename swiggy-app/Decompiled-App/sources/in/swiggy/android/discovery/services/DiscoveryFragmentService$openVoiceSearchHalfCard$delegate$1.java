package in.swiggy.android.discovery.services;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DiscoveryFragmentService$openVoiceSearchHalfCard$delegate$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String strConcat;
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        o oVar = (o) this.receiver;
        if (Intrinsics.e(oVar.F, "store-menu-instamart")) {
            strConcat = androidx.camera.camera2.internal.l.q("swiggy://stores/instamart/search?query=", str, "&$randomTrackingId=", str2, "&submitAction=VOICE_SEARCH");
        } else {
            strConcat = androidx.camera.camera2.internal.l.q("swiggy://explore?query=", str, "&randomTrackingId=", str2, "&submitAction=VOICE_SEARCH").concat("&screenSource=".concat(Intrinsics.e(oVar.F, "ux4-home-page") ? "home" : "food"));
        }
        oVar.Q(strConcat, null, null);
        return Unit.f87273a;
    }
}
