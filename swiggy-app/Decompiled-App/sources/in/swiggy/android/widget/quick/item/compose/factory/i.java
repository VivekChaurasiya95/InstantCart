package in.swiggy.android.widget.quick.item.compose.factory;

import in.swiggy.android.compose.screen.host.ud;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MenuItemsWithSectionTitle;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.FeaturedSection;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ud f76524a;
    public final String b;

    public i(ud udVar, String str) {
        str.getClass();
        this.f76524a = udVar;
        this.b = str;
    }

    public static int c(ItemCollectionModel itemCollectionModel) {
        List<MenuItem> menuItems;
        Integer collapseThreshold = itemCollectionModel.getCollapseThreshold();
        int iIntValue = collapseThreshold != null ? collapseThreshold.intValue() : Integer.MAX_VALUE;
        int iMin = Math.min(itemCollectionModel.getMenuItems().size(), iIntValue);
        MenuItemsWithSectionTitle menuItemsWithSectionTitle = itemCollectionModel.getMenuItemsWithSectionTitle();
        int size = (menuItemsWithSectionTitle == null || (menuItems = menuItemsWithSectionTitle.getMenuItems()) == null) ? 0 : menuItems.size();
        int iMin2 = itemCollectionModel.getMenuItems().size() >= iIntValue ? 0 : Math.min(size, iIntValue - itemCollectionModel.getMenuItems().size());
        return androidx.compose.ui.unit.a.a(iMin2, 54, (iMin * 54) + 68 + (itemCollectionModel.getMenuItems().size() + size > iIntValue ? 38 : 0) + (iMin2 > 0 ? 28 : 0), 30) + (StringsKt.T(itemCollectionModel.getMarkerComms().getText()) ? 0 : 54);
    }

    @Override // in.swiggy.android.widget.compose.kit.p
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.discovery.a.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.widget.compose.kit.p
    public final List b(GridWidgetItem gridWidgetItem, GridLayout gridLayout, m mVar) throws Throwable {
        in.swiggy.android.widget.griddishfirst.view.di.a e2Var;
        Dimension width;
        String requestId;
        gridWidgetItem.getClass();
        gridLayout.getClass();
        Throwable th = null;
        in.swiggy.android.tejas.feature.discovery.a aVar = gridWidgetItem instanceof in.swiggy.android.tejas.feature.discovery.a ? (in.swiggy.android.tejas.feature.discovery.a) gridWidgetItem : null;
        if (aVar == null) {
            return null;
        }
        if (aVar.getInfo().isEmpty()) {
            return EmptyList.f87280a;
        }
        if (aVar.getInfo().size() == 1) {
            e2Var = new f2(1.0f);
        } else {
            ItemStyle itemStyle = aVar.getItemStyle();
            e2Var = (itemStyle == null || (width = itemStyle.getWidth()) == null) ? new e2(252.0f) : in.swiggy.android.orderdetails.utils.b.n0(width);
        }
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = e2Var;
        Iterator it = aVar.getInfo().iterator();
        if (!it.hasNext()) {
            retrofit2.b.a();
            return null;
        }
        int iC = c((ItemCollectionModel) it.next());
        while (it.hasNext()) {
            int iC2 = c((ItemCollectionModel) it.next());
            if (iC < iC2) {
                iC = iC2;
            }
        }
        e2 e2Var2 = new e2(iC);
        in.swiggy.android.widget.compose.kit.h hVar = mVar.f69926a;
        Map map = mVar.f69927c;
        String str = hVar.f69878c;
        if (StringsKt.T(str)) {
            str = null;
        }
        if (str == null) {
            str = this.b;
        }
        String str2 = str;
        RequestContextMetadata contextMetadata = mVar.b.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
        }
        String str3 = requestId;
        String str4 = (String) map.get("query");
        if (str4 == null) {
            str4 = "";
        }
        Map mapC = hVar.f69881f;
        if (mapC == null) {
            mapC = p0.c();
        }
        List info = aVar.getInfo();
        ArrayList arrayList = new ArrayList(b0.q(info, 10));
        int i2 = 0;
        for (Object obj : info) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                Throwable th2 = th;
                a0.p();
                throw th2;
            }
            ItemCollectionModel itemCollectionModel = (ItemCollectionModel) obj;
            ArrayList arrayList2 = arrayList;
            int i4 = hVar.f69877a;
            Restaurant restaurant = itemCollectionModel.getRestaurant();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            Throwable th3 = th;
            String widgetId = itemCollectionModel.getWidgetId();
            aVar3.getClass();
            HashMap mapC2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str3, widgetId);
            String str5 = itemCollectionModel.getRestaurant().campaignId;
            FeaturedSection featuredSection = itemCollectionModel.getRestaurant().featuredSectionInfo;
            String str6 = str2;
            String str7 = str4;
            c cVar = new c(itemCollectionModel, i2, str3, aVar2, e2Var2, true, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str7, mapC, in.swiggy.android.listingkit.providers.a.a(restaurant, null, str2, "", Integer.valueOf(i4), mapC2, str5, featuredSection != null ? featuredSection.getSectionTitle() : th3), str6, this.f76524a);
            str2 = str6;
            arrayList2.add(cVar);
            arrayList = arrayList2;
            str4 = str7;
            i2 = i3;
            th = th3;
        }
        return arrayList;
    }
}
