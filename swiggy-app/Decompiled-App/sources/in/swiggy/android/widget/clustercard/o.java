package in.swiggy.android.widget.clustercard;

import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69470a;
    public final /* synthetic */ q b;

    public /* synthetic */ o(q qVar, int i2) {
        this.f69470a = i2;
        this.b = qVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PrebookInfo prebookInfo;
        int i2 = this.f69470a;
        q qVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                String strG = qVar.v.f74133k.g(str);
                return strG == null ? "-" : strG;
            default:
                IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
                iMProductWithAnalytics.getClass();
                Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
                boolean z = false;
                boolean showHalfCard = (variation == null || (prebookInfo = variation.getPrebookInfo()) == null) ? false : prebookInfo.getShowHalfCard();
                Pair pair = new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics);
                if (((Boolean) qVar.x.getF87262a()).booleanValue() && !showHalfCard) {
                    z = true;
                }
                qVar.f69474d.h("OPEN_VARIANT_SELECTION", null, null, p0.e(pair, new Pair("INSTAMART_SHOW_MULTI_VARIANT_HC", Boolean.valueOf(z))));
                return Unit.f87273a;
        }
    }
}
