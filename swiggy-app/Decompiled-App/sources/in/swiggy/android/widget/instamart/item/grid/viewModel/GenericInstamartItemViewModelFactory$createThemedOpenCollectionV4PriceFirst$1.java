package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GenericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$1 extends FunctionReferenceImpl implements Function2<IMProductWithAnalytics, Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        iMProductWithAnalytics.getClass();
        ((f0) this.receiver).p(iMProductWithAnalytics, zBooleanValue);
        return Unit.f87273a;
    }
}
