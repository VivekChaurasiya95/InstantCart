package in.swiggy.android.mxn.gifting.grid.viewmodel;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GenericGiftingItemViewModelFactory$createGenericGiftingWidget$2 extends FunctionReferenceImpl implements Function1<IMProductWithAnalytics, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
        iMProductWithAnalytics.getClass();
        b bVar = (b) this.receiver;
        bVar.getClass();
        bVar.f59315e.invoke("OPEN_GIFTING_VARIANT_SELECTION", null, p0.e(new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics)), null);
        return Unit.f87273a;
    }
}
