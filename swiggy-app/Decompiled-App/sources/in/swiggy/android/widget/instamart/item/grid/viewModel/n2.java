package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.logging.MessageValidator;
import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.instamart.item.component.TopPicksComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public class n2 extends d {
    public final in.swiggy.android.tejas.im.topPicks.data.d D;
    public final BusinessLine E;
    public final Function0 F;
    public final in.swiggy.android.widget.instamart.item.dependencies.a G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(in.swiggy.android.tejas.im.topPicks.data.d dVar, AnalyticsData analyticsData, Map map, Function1 function1, kotlin.jvm.functions.d dVar2, in.swiggy.android.imCart.listeners.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function2, ObservableInt observableInt, boolean z, boolean z2, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        super(new IMProductWithAnalytics(dVar.c(), analyticsData, null, null, null, false, 60, null), analyticsData, function1, dVar2, kVar, kVar.A3(dVar.c().getProductId(), ItemType.SPIN_COLLECTION_ITEM), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE, map, aVar, bVar, function0, kVar2, yVar, function2, observableInt, z, z2, aVar2, MessageValidator.MAX_MESSAGE_LEN);
        dVar.getClass();
        function1.getClass();
        dVar2.getClass();
        kVar.getClass();
        aVar.getClass();
        str.getClass();
        businessLine.getClass();
        kVar2.getClass();
        this.D = dVar;
        this.E = businessLine;
        this.F = function0;
        this.G = aVar2;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.G;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public List f1(View view) {
        view.getClass();
        ArrayList arrayList = new ArrayList();
        TopPicksComponent topPicksComponent = view instanceof TopPicksComponent ? (TopPicksComponent) view : null;
        if (topPicksComponent == null) {
            return arrayList;
        }
        arrayList.add(new in.swiggy.android.mndutils.model.j(topPicksComponent.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
        return arrayList;
    }
}
