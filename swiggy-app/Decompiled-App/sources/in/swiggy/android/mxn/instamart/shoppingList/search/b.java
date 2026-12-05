package in.swiggy.android.mxn.instamart.shoppingList.search;

import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mxn.instamart.shoppingList.d;
import in.swiggy.android.mxn.instamart.shoppingList.g;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59978a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f59978a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f59978a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                ArrayList arrayListF0 = cVar.F0();
                Variation variation = cVar.b;
                boolean zContains = arrayListF0.contains(variation.getSpinId());
                IMProductWithAnalytics iMProductWithAnalytics = cVar.f59979a;
                ((in.swiggy.android.mxn.instamart.shoppingList.state.a) cVar.f59983f.get()).c(zContains ? new g(iMProductWithAnalytics.getItem().getProductId(), variation.getSpinId()) : new d(iMProductWithAnalytics, variation.getSpinId()));
                return Unit.f87273a;
            default:
                return new com.bureau.base.extensions.b(i.c(((in.swiggy.android.mxn.instamart.shoppingList.state.a) cVar.f59983f.get()).f59993c), cVar, 5);
        }
    }
}
