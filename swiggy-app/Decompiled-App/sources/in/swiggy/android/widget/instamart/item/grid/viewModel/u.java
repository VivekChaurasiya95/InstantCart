package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.instamart.item.component.FestiveYGTIComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public class u extends p2 {
    public final in.swiggy.dls.im.componentkit.items.l J;
    public final ObservableField K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function1 function1, kotlin.jvm.functions.d dVar, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function2, in.swiggy.dls.im.componentkit.items.l lVar, ObservableInt observableInt, boolean z, boolean z2, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        super(iMProductWithAnalytics, analyticsData, function1, dVar, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, yVar, kVar2, function2, observableInt, z, z2, aVar2);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        kVar2.getClass();
        observableInt.getClass();
        aVar2.getClass();
        this.J = lVar;
        this.K = new ObservableField();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q2, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void B1() {
        this.K.f(K1());
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.p2, in.swiggy.android.widget.instamart.item.grid.viewModel.q2
    public final in.swiggy.android.dls.addbutton.w J1() {
        return new in.swiggy.android.dls.addbutton.v(in.swiggy.android.dls.addbutton.u.f43985c);
    }

    public in.swiggy.dls.im.componentkit.items.m K1() {
        in.swiggy.dls.im.componentkit.items.n0 n0VarF1 = F1();
        return new in.swiggy.dls.im.componentkit.items.m(in.swiggy.dls.im.componentkit.items.n0.a(n0VarF1, null, null, null, null, null, null, n0VarF1.f83920j, 0, Q0(J1()), null, null, null, false, null, null, null, null, null, null, false, null, null, null, null, false, null, false, false, null, null, null, null, null, false, null, null, -131585, -1, 15), this.J);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q2, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public List f1(View view) {
        view.getClass();
        ArrayList arrayList = new ArrayList();
        FestiveYGTIComponent festiveYGTIComponent = view instanceof FestiveYGTIComponent ? (FestiveYGTIComponent) view : null;
        if (festiveYGTIComponent == null) {
            return arrayList;
        }
        arrayList.add(new in.swiggy.android.mndutils.model.j(festiveYGTIComponent.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
        return arrayList;
    }
}
