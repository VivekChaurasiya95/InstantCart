package in.swiggy.android.mxn.instamart;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.listeners.k;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mvvm.h;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.feature.listing.marker.model.MarkerInfo;
import java.util.HashMap;
import java.util.Set;
import kotlin.collections.a0;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f59747a;
    public dagger.b b;

    public a(k kVar, in.swiggy.android.listingkit.interfaces.k kVar2) {
        kVar.getClass();
        this.f59747a = x0.b(q.a(in.swiggy.android.tejas.feature.listing.marker.model.a.class));
    }

    public final in.swiggy.android.mxn.instamart.grid.viewModel.section.a a(GridWidgetItem gridWidgetItem, AnalyticsData analyticsData, GridLayout gridLayout, d dVar, String str, int i2, String str2, e eVar, h hVar, BusinessLine businessLine, HashMap map, Function0 function0, HashMap map2) {
        gridWidgetItem.getClass();
        gridLayout.getClass();
        str.getClass();
        str2.getClass();
        eVar.getClass();
        businessLine.getClass();
        if (!(gridWidgetItem instanceof in.swiggy.android.tejas.feature.listing.marker.model.a)) {
            return null;
        }
        in.swiggy.android.tejas.feature.listing.marker.model.a aVar = (in.swiggy.android.tejas.feature.listing.marker.model.a) gridWidgetItem;
        in.swiggy.android.mxn.instamart.grid.viewModel.section.a aVar2 = new in.swiggy.android.mxn.instamart.grid.viewModel.section.a(aVar, analyticsData, map, gridLayout, dVar, function0, i2, eVar, map2);
        dagger.b bVar = this.b;
        if (bVar == null) {
            Intrinsics.l("gridMarkerCollectionSectionViewModel");
            throw null;
        }
        bVar.injectMembers(aVar2);
        ItemStyle style = aVar.getStyle();
        if (style != null) {
            in.swiggy.swiggy.mxn_kit.common.d dVar2 = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, style.getWidth(), style.getHeight(), ((Boolean) aVar2.f59873i.getF87262a()).booleanValue() ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 32.0f, 8);
            eVar.g(dVar2);
            aVar2.f59871g = dVar2.e();
            aVar2.f59872h = dVar2.d();
        }
        int size = aVar.getItems().size();
        int i3 = 0;
        for (Object obj : aVar.getItems()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.mxn.instamart.grid.viewModel.marker.d dVar3 = new in.swiggy.android.mxn.instamart.grid.viewModel.marker.d((MarkerInfo) obj, aVar2.b, aVar2.f59868d, aVar2.f59871g, i3, aVar2.f59869e, i3 == size + (-1), new ObservableInt(), null, new in.swiggy.address.formV2.ui.buildingPhoto.e(aVar2, 13), new in.swiggy.android.mxn.feature.reels.analytics.a(9), false);
            aVar2.f59875k.add(dVar3);
            dagger.b bVar2 = aVar2.f59874j;
            if (bVar2 == null) {
                Intrinsics.l("gridMarkerViewModelInjector");
                throw null;
            }
            bVar2.injectMembers(dVar3);
            i3 = i4;
        }
        return aVar2;
    }
}
