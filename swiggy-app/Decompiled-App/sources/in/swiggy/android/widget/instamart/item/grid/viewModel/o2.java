package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableInt;
import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.instamart.item.component.ValuePerceptionItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class o2 extends d {
    public final in.swiggy.android.instamart_base.widgets.a D;
    public final in.swiggy.android.commonsui.utils.dls.a E;
    public final in.swiggy.android.commonsui.utils.dls.g F;
    public final in.swiggy.android.commonsui.utils.dls.g G;
    public final BusinessLine H;
    public final String I;
    public final String J;
    public final String K;
    public final in.swiggy.android.widget.instamart.item.dependencies.a L;
    public boolean M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(in.swiggy.android.instamart_base.widgets.a aVar, in.swiggy.android.commonsui.utils.dls.a aVar2, in.swiggy.android.commonsui.utils.dls.g gVar, AnalyticsData analyticsData, Function1 function1, in.swiggy.address.formV2.ui.buildingPhoto.e eVar, int i2, in.swiggy.android.imCart.listeners.k kVar, Map map, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.widget.instamart.item.kit.b bVar, in.swiggy.android.commonsui.utils.dls.g gVar2, Function0 function0, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function2, ObservableInt observableInt, boolean z, boolean z2, BusinessLine businessLine, String str, String str2, String str3, in.swiggy.android.widget.instamart.item.dependencies.a aVar4) {
        super(new IMProductWithAnalytics(aVar.f54259c, analyticsData, null, null, null, false, 60, null), analyticsData, function1, eVar, kVar, i2, (ItemCollectionCard.ViewType) null, map, aVar3, bVar, function0, kVar2, yVar, function2, observableInt, z, z2, aVar4, 32832);
        aVar.getClass();
        aVar3.getClass();
        kVar2.getClass();
        businessLine.getClass();
        this.D = aVar;
        this.E = aVar2;
        this.F = gVar;
        this.G = gVar2;
        this.H = businessLine;
        this.I = str;
        this.J = str2;
        this.K = str3;
        this.L = aVar4;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.L;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final List f1(View view) {
        view.getClass();
        ArrayList arrayList = new ArrayList();
        ValuePerceptionItem valuePerceptionItem = view instanceof ValuePerceptionItem ? (ValuePerceptionItem) view : null;
        if (valuePerceptionItem == null) {
            return arrayList;
        }
        arrayList.add(new in.swiggy.android.mndutils.model.j(valuePerceptionItem.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
        return arrayList;
    }
}
