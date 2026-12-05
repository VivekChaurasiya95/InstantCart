package in.swiggy.android.mxn.instamart.shoppingList.search;

import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.mxn.instamart.shoppingList.d;
import in.swiggy.android.mxn.instamart.shoppingList.g;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ShoppingListSearchItemViewModel$setButtonDataModel$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        EventType eventType;
        a aVar = (a) this.receiver;
        IMProductWithAnalytics iMProductWithAnalytics = aVar.b;
        boolean z = iMProductWithAnalytics.getItem().getVariations().size() > 1;
        List<Variation> variations = iMProductWithAnalytics.getItem().getVariations();
        if (!(variations instanceof Collection) || !variations.isEmpty()) {
            Iterator<T> it = variations.iterator();
            while (true) {
                if (!it.hasNext()) {
                    eventType = EventType.CLICK_ADD;
                    break;
                }
                if (aVar.f1().contains(((Variation) it.next()).getSpinId())) {
                    eventType = EventType.CLICK_REMOVE;
                    break;
                }
            }
        } else {
            eventType = EventType.CLICK_ADD;
            break;
        }
        aVar.h1(eventType);
        if (z) {
            ((in.swiggy.android.mxn.instamart.shoppingList.b) aVar.T0().get()).b(iMProductWithAnalytics);
        } else {
            Variation variationD1 = aVar.d1();
            if (variationD1 != null) {
                boolean zContains = aVar.f1().contains(variationD1.getSpinId());
                dagger.a aVar2 = aVar.p;
                if (zContains) {
                    if (aVar2 == null) {
                        Intrinsics.l("searchState");
                        throw null;
                    }
                    ((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar2.get()).c(new g(iMProductWithAnalytics.getItem().getProductId(), variationD1.getSpinId()));
                } else {
                    if (aVar2 == null) {
                        Intrinsics.l("searchState");
                        throw null;
                    }
                    ((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar2.get()).c(new d(aVar.b, variationD1.getSpinId()));
                }
            }
        }
        return Unit.f87273a;
    }
}
