package in.swiggy.android.widget.instamart.grid.viewModel.section;

import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TopPicksSectionViewModel$createChildViewModels$1$item$1 extends FunctionReferenceImpl implements Function1<IMProductWithAnalytics, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PrebookInfo prebookInfo;
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
        iMProductWithAnalytics.getClass();
        m mVar = (m) this.receiver;
        mVar.getClass();
        Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
        boolean z = false;
        boolean showHalfCard = (variation == null || (prebookInfo = variation.getPrebookInfo()) == null) ? false : prebookInfo.getShowHalfCard();
        Pair pair = new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics);
        if (((Boolean) mVar.q.getF87262a()).booleanValue() && !showHalfCard) {
            z = true;
        }
        mVar.f73717f.invoke("OPEN_VARIANT_SELECTION", null, p0.e(pair, new Pair("INSTAMART_SHOW_MULTI_VARIANT_HC", Boolean.valueOf(z))), null);
        return Unit.f87273a;
    }
}
