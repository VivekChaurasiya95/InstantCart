package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74172a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ c1(int i2, Function2 function2) {
        this.f74172a = i2;
        this.b = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f74172a;
        Function2 function2 = this.b;
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
        switch (i2) {
            case 0:
                iMProductWithAnalytics.getClass();
                ((GenericInstamartItemViewModelFactory$createOpenCollectionV3CrossSell$1) function2).invoke(iMProductWithAnalytics, Boolean.TRUE);
                break;
            case 1:
                iMProductWithAnalytics.getClass();
                function2.invoke(iMProductWithAnalytics, Boolean.TRUE);
                break;
            default:
                iMProductWithAnalytics.getClass();
                function2.invoke(iMProductWithAnalytics, Boolean.TRUE);
                break;
        }
        return Unit.f87273a;
    }
}
