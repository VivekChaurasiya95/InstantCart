package in.swiggy.android.widget.instamart.item.grid.viewModel;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public class p2 extends q2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function1 function1, kotlin.jvm.functions.d dVar, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function2, ObservableInt observableInt, boolean z, boolean z2, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        super(iMProductWithAnalytics, analyticsData, function1, dVar, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, yVar, kVar2, function2, observableInt, z, z2, aVar2);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        kVar2.getClass();
        observableInt.getClass();
        aVar2.getClass();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q2
    public in.swiggy.android.dls.addbutton.w J1() {
        return new in.swiggy.android.dls.addbutton.v(in.swiggy.android.dls.addbutton.u.f43985c);
    }
}
