package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GenericInstamartItemViewModelFactory$createThemedOpenCollectionV4PriceFirst$2 extends FunctionReferenceImpl implements kotlin.jvm.functions.d {
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
        List list = (List) obj3;
        int iIntValue = ((Number) obj4).intValue();
        iMProductWithAnalytics.getClass();
        list.getClass();
        ((f0) this.receiver).o(iMProductWithAnalytics, (ArrayList) obj2, list, iIntValue);
        return Unit.f87273a;
    }
}
