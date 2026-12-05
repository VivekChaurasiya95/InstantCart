package in.swiggy.android.mxn.grid.viewmodels.itemcollection;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MenuItemsWithSectionTitle;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59629a;
    public final /* synthetic */ Serializable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f59630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f59631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Serializable f59632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f59633f;

    public /* synthetic */ d(Ref$IntRef ref$IntRef, h hVar, MenuItem menuItem, int i2, String str) {
        this.f59629a = 1;
        this.b = ref$IntRef;
        this.f59631d = hVar;
        this.f59632e = menuItem;
        this.f59630c = i2;
        this.f59633f = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        d dVar = this;
        int i2 = dVar.f59629a;
        boolean z = true;
        Object obj2 = dVar.f59633f;
        Serializable serializable = dVar.b;
        Serializable serializable2 = dVar.f59632e;
        Object obj3 = dVar.f59631d;
        switch (i2) {
            case 0:
                ArrayList arrayList = (ArrayList) serializable2;
                Ref$IntRef ref$IntRef = (Ref$IntRef) serializable;
                f fVar = (f) obj2;
                String str2 = (String) obj;
                str2.getClass();
                List<MenuItem> menuItems = ((MenuItemsWithSectionTitle) obj3).getMenuItems();
                if (!menuItems.isEmpty()) {
                    if (!StringsKt.T(str2)) {
                        arrayList.add(new in.swiggy.android.itemcollection.quicks.viewmodel.e(str2));
                    }
                    for (MenuItem menuItem : menuItems) {
                        if (ref$IntRef.f87427a < dVar.f59630c) {
                            Restaurant restaurantM0 = fVar.M0();
                            int i3 = ref$IntRef.f87427a;
                            String str3 = fVar.f59636c;
                            int i4 = fVar.b;
                            String widgetId = fVar.f59635a.getWidgetId();
                            in.swiggy.android.itemcollection.quicks.analytics.a aVarF0 = fVar.F0();
                            io.reactivex.internal.disposables.a aVar = fVar.f59646m;
                            if (aVar == null) {
                                Intrinsics.l("subscriptions");
                                throw null;
                            }
                            arrayList.add(new in.swiggy.android.itemcollection.quicks.viewmodel.d(restaurantM0, menuItem, i3, i4, str3, widgetId, aVarF0, aVar, fVar.v, fVar.f59639f, false, fVar.x, fVar.f59641h));
                            ref$IntRef.f87427a++;
                        }
                        dVar = this;
                        z = z;
                    }
                }
                return Unit.f87273a;
            case 1:
                Ref$IntRef ref$IntRef2 = (Ref$IntRef) serializable;
                h hVar = (h) obj3;
                MenuItem menuItem2 = (MenuItem) serializable2;
                String str4 = (String) obj2;
                int iIntValue = ((Integer) obj).intValue();
                int i5 = ref$IntRef2.f87427a;
                boolean z2 = i5 == 0 && iIntValue == 1;
                z = i5 == 1 && iIntValue == 0;
                if (z2 || z) {
                    Function1 function1 = hVar.p;
                    String str5 = menuItem2.mId;
                    String str6 = str5 == null ? "" : str5;
                    String str7 = str5 != null ? str5 : "";
                    StringBuilder sb = new StringBuilder("menu_vertical_item_");
                    sb.append(str7);
                    sb.append("_");
                    int i6 = dVar.f59630c;
                    sb.append(i6);
                    function1.invoke(new in.swiggy.android.widget.dish.compose.kit.d(str6, sb.toString(), ref$IntRef2.f87427a, iIntValue, str4, i6, 0, 0, false, menuItem2.mName, false, 1152));
                }
                ref$IntRef2.f87427a = iIntValue;
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.menu.vertical.item.compose.factory.a aVar2 = (in.swiggy.android.widget.menu.vertical.item.compose.factory.a) obj3;
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) serializable2;
                String str8 = (String) serializable;
                h hVar2 = (h) obj2;
                in.swiggy.android.widget.menu.vertical.item.compose.kit.d dVar2 = (in.swiggy.android.widget.menu.vertical.item.compose.kit.d) obj;
                dVar2.getClass();
                String str9 = menuItemV2Entity.getData().getMenuItem().mId;
                String str10 = str9 == null ? "" : str9;
                boolean zEquals = dVar2.equals(in.swiggy.android.widget.menu.vertical.item.compose.kit.b.f75852a);
                in.swiggy.android.widget.menu.vertical.item.compose.kit.a aVar3 = in.swiggy.android.widget.menu.vertical.item.compose.kit.a.f75851a;
                if (zEquals) {
                    str = "click-item";
                } else if (dVar2.equals(in.swiggy.android.widget.menu.vertical.item.compose.kit.c.f75853a)) {
                    str = "click-item-image";
                } else {
                    if (!dVar2.equals(aVar3)) {
                        p.j();
                        return null;
                    }
                    str = "click-item-add";
                }
                String str11 = str;
                in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.f75849a;
                String str12 = hVar2.f69878c;
                if (StringsKt.T(str12)) {
                    str12 = null;
                }
                if (str12 == null) {
                    str12 = aVar2.f75850c;
                }
                String str13 = str12;
                AnalyticsData analyticsData = menuItemV2Entity.getAnalyticsData();
                String context = analyticsData != null ? analyticsData.getContext() : null;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = menuItemV2Entity.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId2 = menuItemV2Entity.getWidgetId();
                aVar5.getClass();
                aVar4.d(aVar4.s(str13, str11, str10, dVar.f59630c, context, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId2)));
                if (dVar2.equals(aVar3)) {
                    aVar2.b.f69854a.a(new h1("compose_menu_dish_add_tap", null, p0.e(new Pair("item_id", str10), new Pair("container_id", str8)), (ArrayList) hVar2.f69882g.invoke(), hVar2.f69881f, null, null, null, 226));
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ d(Object obj, Serializable serializable, Serializable serializable2, int i2, Object obj2, int i3) {
        this.f59629a = i3;
        this.f59631d = obj;
        this.f59632e = serializable;
        this.b = serializable2;
        this.f59630c = i2;
        this.f59633f = obj2;
    }
}
