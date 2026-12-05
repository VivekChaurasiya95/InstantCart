package in.swiggy.android.launchApi.consumers;

import in.swiggy.android.listingkit.interfaces.k;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FeedbackViewmodel$updateImRatingCroutonUIData$1$1$2 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws JSONException {
        String str = (String) obj;
        str.getClass();
        ((String) obj2).getClass();
        b bVar = (b) this.receiver;
        k kVar = bVar.E;
        if (kVar != null) {
            kVar.h("OPEN_PDP", null, in.swiggy.android.commonapp.navigator.a.r("store-rating-instamart"), p0.e(new Pair("INSTAMART_PRODUCT_ID", str)));
        }
        Object obj3 = bVar.f55398d.get();
        obj3.getClass();
        in.swiggy.android.overlays.imRatingCrouton.util.a.d((in.swiggy.android.analytics.interfaces.a) obj3, bVar.y, str, null);
        return Unit.f87273a;
    }
}
