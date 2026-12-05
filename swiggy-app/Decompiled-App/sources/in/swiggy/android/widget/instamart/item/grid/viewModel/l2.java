package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.logging.MessageValidator;
import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.instamart.item.component.ThreeColumnCardItemComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class l2 extends d {
    public final IMProductWithAnalytics D;
    public final BusinessLine E;
    public final Function0 F;
    public final in.swiggy.android.widget.instamart.item.dependencies.a G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function1 function1, kotlin.jvm.functions.d dVar, in.swiggy.android.imCart.listeners.k kVar, int i2, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function2, ObservableInt observableInt, boolean z, boolean z2, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        super(iMProductWithAnalytics, analyticsData, function1, dVar, kVar, i2, ItemCollectionCard.ViewType.VIEW_TYPE_THREE_COLUMN_CARD.INSTANCE, map, aVar, bVar, function0, kVar2, yVar, function2, observableInt, z, z2, aVar2, MessageValidator.MAX_MESSAGE_LEN);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        kVar2.getClass();
        observableInt.getClass();
        aVar2.getClass();
        this.D = iMProductWithAnalytics;
        this.E = businessLine;
        this.F = function0;
        this.G = aVar2;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.G;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final List f1(View view) {
        view.getClass();
        ArrayList arrayList = new ArrayList();
        ThreeColumnCardItemComponent threeColumnCardItemComponent = view instanceof ThreeColumnCardItemComponent ? (ThreeColumnCardItemComponent) view : null;
        if (threeColumnCardItemComponent == null) {
            return arrayList;
        }
        arrayList.add(new in.swiggy.android.mndutils.model.j(threeColumnCardItemComponent.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
        return arrayList;
    }
}
