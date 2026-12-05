package in.swiggy.android.widget.quick.item.compose.factory;

import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.d1;
import androidx.fragment.app.FragmentManager;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.compose.screen.host.ud;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dagger.p9;
import in.swiggy.android.discovery.reorder.p;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MenuItemsWithSectionTitle;
import in.swiggy.android.tejas.commons.feature.freedel.DiscountCalloutInfo;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.grid.dish.first.compose.factory.j;
import in.swiggy.android.widget.quick.item.compose.kit.QuickDishDietaryType;
import in.swiggy.android.widget.quick.item.compose.kit.QuickOneBadge;
import in.swiggy.android.widget.quick.item.compose.kit.QuickRestaurantCommsKind;
import in.swiggy.android.widget.quick.item.compose.kit.m;
import in.swiggy.dls.componentkit.l;
import io.reactivex.internal.operators.flowable.a0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IndexedValue;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.o0;
import kotlin.collections.x;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ItemCollectionModel f76499a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f76503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f76504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f76505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f76506i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f76507j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ud f76508k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Restaurant f76509l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ICartService f76510m;
    public final in.swiggy.android.itemcollection.quicks.analytics.a n;
    public final ListBuilder o;
    public final LinkedHashMap p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public final int u;
    public final int v;
    public final q0 w;
    public final e0 x;

    public c(ItemCollectionModel itemCollectionModel, int i2, String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, boolean z, float f2, String str2, Map map, in.swiggy.android.analytics.attribution.b bVar, String str3, ud udVar) {
        int iMin;
        itemCollectionModel.getClass();
        str3.getClass();
        this.f76499a = itemCollectionModel;
        this.b = i2;
        this.f76500c = str;
        this.f76501d = aVar;
        this.f76502e = aVar2;
        this.f76503f = z;
        this.f76504g = f2;
        this.f76505h = str2;
        this.f76506i = map;
        this.f76507j = bVar;
        this.f76508k = udVar;
        Restaurant restaurant = itemCollectionModel.getRestaurant();
        this.f76509l = restaurant;
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) udVar.b;
        String str4 = restaurant.mId;
        this.f76510m = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str4 == null ? "" : str4);
        this.n = new in.swiggy.android.itemcollection.quicks.analytics.a(str3, (dagger.a) udVar.f35722a, z ? "Food" : "-");
        ListBuilder listBuilderB = z.b();
        Iterator<T> it = itemCollectionModel.getMenuItems().iterator();
        while (it.hasNext()) {
            listBuilderB.add(new b((MenuItem) it.next(), true));
        }
        MenuItemsWithSectionTitle menuItemsWithSectionTitle = this.f76499a.getMenuItemsWithSectionTitle();
        List<MenuItem> menuItems = menuItemsWithSectionTitle != null ? menuItemsWithSectionTitle.getMenuItems() : null;
        Iterator<T> it2 = (menuItems == null ? EmptyList.f87280a : menuItems).iterator();
        while (it2.hasNext()) {
            listBuilderB.add(new b((MenuItem) it2.next(), false));
        }
        ListBuilder<b> listBuilderA = z.a(listBuilderB);
        this.o = listBuilderA;
        int iA = o0.a(b0.q(listBuilderA, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (b bVar2 : listBuilderA) {
            String str5 = bVar2.f76498a.mId;
            if (str5 == null) {
                str5 = "";
            }
            ICartServiceProvider iCartServiceProvider2 = (ICartServiceProvider) this.f76508k.b;
            String str6 = this.f76509l.mId;
            str6.getClass();
            linkedHashMap.put(str5, Integer.valueOf(iCartServiceProvider2.getCartService(new CartServiceProviderContext(str6, null, 2, null)).getCart().c0(bVar2.f76498a)));
        }
        this.p = new LinkedHashMap(linkedHashMap);
        boolean areAllItemsVisible = this.f76499a.getAreAllItemsVisible();
        this.r = areAllItemsVisible;
        this.s = this.f76509l.isFavourite;
        if (areAllItemsVisible) {
            iMin = this.o.size();
        } else {
            Integer collapseThreshold = this.f76499a.getCollapseThreshold();
            iMin = Math.min(collapseThreshold != null ? collapseThreshold.intValue() : Integer.MAX_VALUE, this.o.size());
        }
        this.u = iMin;
        this.v = this.o.size() - iMin;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(h());
        this.w = q0VarA;
        this.x = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    public static String s(AggregatedDiscountInfoV3 aggregatedDiscountInfoV3) {
        String strValueOf;
        String message;
        if (aggregatedDiscountInfoV3 == null) {
            return "";
        }
        String header = aggregatedDiscountInfoV3.getHeader();
        if (header == null || StringsKt.T(header)) {
            header = null;
        }
        String subHeader = aggregatedDiscountInfoV3.getSubHeader();
        if (subHeader == null || StringsKt.T(subHeader)) {
            subHeader = null;
        }
        String secondaryDiscountCallout = aggregatedDiscountInfoV3.getSecondaryDiscountCallout();
        if (secondaryDiscountCallout == null || StringsKt.T(secondaryDiscountCallout)) {
            secondaryDiscountCallout = null;
        }
        ArrayList arrayList = new ArrayList(x.v(new String[]{header, subHeader, secondaryDiscountCallout}));
        DiscountCalloutInfo discountCalloutInfo = aggregatedDiscountInfoV3.getDiscountCalloutInfo();
        if (discountCalloutInfo != null && (message = discountCalloutInfo.getMessage()) != null) {
            String str = StringsKt.T(message) ? null : message;
            if (str != null) {
                arrayList.add(str);
            }
        }
        String strO = o6.o(CollectionsKt.b0(arrayList, " ", null, null, null, 62));
        if (strO.length() <= 0) {
            return strO;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = strO.charAt(0);
        if (Character.isLowerCase(cCharAt)) {
            Locale locale = Locale.getDefault();
            locale.getClass();
            strValueOf = CharsKt.d(cCharAt, locale);
        } else {
            strValueOf = String.valueOf(cCharAt);
        }
        sb.append((Object) strValueOf);
        sb.append(strO.substring(1));
        return sb.toString();
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.x;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        Object next;
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.quick.item.compose.kit.h.f76539a);
        String str = this.f76505h;
        String str2 = this.f76500c;
        Restaurant restaurant = this.f76509l;
        ItemCollectionModel itemCollectionModel = this.f76499a;
        if (zEquals) {
            this.n.g(this.b, this.f76499a, (String) p().f87263a, itemCollectionModel.getMarkerComms().getText(), this.f76500c, str, this.s);
            this.n.b(restaurant, this.b, itemCollectionModel.getWidgetId(), str2);
            i();
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.quick.item.compose.kit.g.f76538a)) {
            o();
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.quick.item.compose.kit.i.f76540a)) {
            this.n.h(this.v, this.f76509l, this.f76499a, this.f76500c, str);
            if (this.f76503f) {
                i();
                return;
            }
            this.r = true;
            itemCollectionModel.setAreAllItemsVisible(true);
            m mVarH = h();
            q0 q0Var = this.w;
            q0Var.getClass();
            q0Var.l(null, mVarH);
            return;
        }
        boolean z = bVar instanceof in.swiggy.android.widget.quick.item.compose.kit.e;
        ud udVar = this.f76508k;
        if (!z) {
            if (bVar instanceof in.swiggy.android.widget.quick.item.compose.kit.c) {
                g(((in.swiggy.android.widget.quick.item.compose.kit.c) bVar).f76534a, true);
                return;
            }
            if (bVar instanceof in.swiggy.android.widget.quick.item.compose.kit.b) {
                g(((in.swiggy.android.widget.quick.item.compose.kit.b) bVar).f76533a, false);
                return;
            } else {
                if (bVar instanceof in.swiggy.android.widget.quick.item.compose.kit.d) {
                    ((b2) udVar.f35729i).f69854a.a(new h1("web_cart", null, kotlin.collections.p0.e(new Pair("cartSource", "Quicks"), new Pair("cartEntry", "Quicks")), null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT));
                    return;
                }
                return;
            }
        }
        String str3 = ((in.swiggy.android.widget.quick.item.compose.kit.e) bVar).f76536a;
        Iterator it = CollectionsKt.L0(this.o).iterator();
        do {
            d1 d1Var = (d1) it;
            if (!((Iterator) d1Var.f2116c).hasNext()) {
                next = null;
                break;
            }
            next = d1Var.next();
        } while (!Intrinsics.e(((b) ((IndexedValue) next).b).f76498a.mId, str3));
        IndexedValue indexedValue = (IndexedValue) next;
        if (indexedValue == null) {
            return;
        }
        b bVar2 = (b) indexedValue.b;
        if (bVar2.b) {
            String str4 = restaurant.mId;
            String str5 = str4 == null ? "" : str4;
            int i2 = indexedValue.f87283a;
            String widgetId = itemCollectionModel.getWidgetId();
            String str6 = widgetId == null ? "" : widgetId;
            if (str2 == null) {
                str2 = "";
            }
            this.n.c(this.b, i2, str5, str3, str6, str2, str);
            p9 p9Var = (p9) udVar.f35730j;
            MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(new ListingMenuItem(bVar2.f76498a, this.f76509l, null, null, null, 28, null), null, true, null, null, null, null, 96, null);
            AppCompatActivity appCompatActivity = p9Var.f40155a;
            in.swiggy.android.cartkit.interfaces.a aVar = p9Var.b;
            j9 j9Var = p9Var.f40156c;
            k kVar = p9Var.f40157d;
            Optional optional = p9Var.f40158e;
            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity) && supportFragmentManager.findFragmentByTag("MenuItemDetailsBottomSheetV4Fragment") == null) {
                int i3 = MenuItemDetailsBottomSheetV4Fragment.j2;
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4FragmentM = in.swiggy.android.commonapp.navigator.a.m(menuItemV2Entity.getData().getMenuItem(), menuItemV2Entity.getData().getRestaurant(), menuItemV2Entity.getAnalyticsData(), aVar, menuItemV2Entity.getShowRestaurantInfo(), null, null, null, null, null, null, null, false, j9Var, kVar, 98272);
                in.swiggy.android.dish.impl.c cVar = (in.swiggy.android.dish.impl.c) optional.orElse(null);
                if (cVar != null) {
                    menuItemDetailsBottomSheetV4FragmentM.i2 = cVar;
                }
                menuItemDetailsBottomSheetV4FragmentM.y1 = j9Var;
                in.swiggy.android.dodineoutwidgets.di.a.M(menuItemDetailsBottomSheetV4FragmentM, supportFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", true);
            }
        }
    }

    public final void g(String str, boolean z) {
        Object next;
        in.swiggy.android.cartkit.interfaces.a aVar = (in.swiggy.android.cartkit.interfaces.a) this.f76508k.f35723c;
        Iterator it = CollectionsKt.L0(this.o).iterator();
        while (true) {
            d1 d1Var = (d1) it;
            if (!((Iterator) d1Var.f2116c).hasNext()) {
                next = null;
                break;
            }
            next = d1Var.next();
            IndexedValue indexedValue = (IndexedValue) next;
            if (Intrinsics.e(((b) indexedValue.b).f76498a.mId, str) && ((b) indexedValue.b).b) {
                break;
            }
        }
        IndexedValue indexedValue2 = (IndexedValue) next;
        if (indexedValue2 == null) {
            return;
        }
        MenuItem menuItem = ((b) indexedValue2.b).f76498a;
        Integer num = (Integer) this.p.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        String str2 = this.f76505h;
        Restaurant restaurant = this.f76509l;
        ItemCollectionModel itemCollectionModel = this.f76499a;
        in.swiggy.android.itemcollection.quicks.analytics.a aVar2 = this.n;
        if (z) {
            aVar2.e(this.b, iIntValue, indexedValue2.f87283a, menuItem, this.f76509l, this.f76500c, itemCollectionModel.getWidgetId(), str2);
            aVar.j(menuItem, restaurant, MenuItem.NON_VEG);
        } else {
            aVar2.d(iIntValue, indexedValue2.f87283a, this.b, menuItem, this.f76509l, this.f76500c, itemCollectionModel.getWidgetId(), str2);
            aVar.e(menuItem, restaurant, MenuItem.NON_VEG);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0168  */
    /* JADX WARN: Code duplicated, block: B:104:0x0173  */
    /* JADX WARN: Code duplicated, block: B:105:0x0176  */
    /* JADX WARN: Code duplicated, block: B:108:0x017c  */
    /* JADX WARN: Code duplicated, block: B:109:0x017f  */
    /* JADX WARN: Code duplicated, block: B:112:0x018b  */
    /* JADX WARN: Code duplicated, block: B:113:0x018e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0198  */
    /* JADX WARN: Code duplicated, block: B:118:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:131:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:139:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:142:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:145:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:146:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:149:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:153:0x022f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0236  */
    /* JADX WARN: Code duplicated, block: B:158:0x023f  */
    /* JADX WARN: Code duplicated, block: B:160:0x0242  */
    /* JADX WARN: Code duplicated, block: B:161:0x0257  */
    /* JADX WARN: Code duplicated, block: B:164:0x0267  */
    /* JADX WARN: Code duplicated, block: B:165:0x026a  */
    /* JADX WARN: Code duplicated, block: B:168:0x027a  */
    /* JADX WARN: Code duplicated, block: B:169:0x027d  */
    /* JADX WARN: Code duplicated, block: B:172:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:174:0x02af  */
    /* JADX WARN: Code duplicated, block: B:177:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:180:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:185:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:188:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:193:0x02f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:198:0x02fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x0300  */
    /* JADX WARN: Code duplicated, block: B:205:0x030f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0312  */
    /* JADX WARN: Code duplicated, block: B:208:0x0327  */
    /* JADX WARN: Code duplicated, block: B:213:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:92:0x0135  */
    /* JADX WARN: Code duplicated, block: B:94:0x0143  */
    /* JADX WARN: Code duplicated, block: B:96:0x014c  */
    /* JADX WARN: Code duplicated, block: B:99:0x015f  */
    public final m h() {
        boolean z;
        QuickOneBadge quickOneBadge;
        String str;
        ArrayList arrayList;
        Iterator it;
        int i2;
        MenuItemsWithSectionTitle menuItemsWithSectionTitle;
        String title;
        Integer numValueOf;
        String strD;
        String text;
        String str2;
        String iconImageId;
        String str3;
        String str4;
        String strO;
        String strConcat;
        String strD2;
        boolean z2;
        String str5;
        String strConcat2;
        Integer numValueOf2;
        String strD3;
        String str6;
        String strO2;
        MenuItem menuItem;
        String strH;
        String string;
        String str7;
        String str8;
        String str9;
        String str10;
        String strH2;
        String str11;
        String strR;
        ItemCollectionModel itemCollectionModel;
        QuickDishDietaryType quickDishDietaryType;
        String str12;
        Integer num;
        int iIntValue;
        int i3;
        String str13;
        int iHashCode;
        Integer badgeType;
        TextMessage message;
        SwiggyOneLogo logoCtx;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) this.f76508k.f35727g;
        Pair pairP = p();
        Object obj = pairP.f87263a;
        Restaurant restaurant = this.f76509l;
        SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
        String logo = (swiggyOneInfo == null || (logoCtx = swiggyOneInfo.getLogoCtx()) == null) ? null : logoCtx.getLogo();
        if (logo == null || logo.length() == 0) {
            z = false;
        } else {
            OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
            String text2 = (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null) ? null : message.getText();
            if (text2 == null || text2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean z3 = this.r;
        ListBuilder listBuilder = this.o;
        List listW0 = z3 ? listBuilder : CollectionsKt.w0(listBuilder, this.u);
        int size = listBuilder.size() - listW0.size();
        String str14 = restaurant.mId;
        ItemCollectionModel itemCollectionModel2 = this.f76499a;
        String widgetId = itemCollectionModel2.getWidgetId();
        if (widgetId == null) {
            widgetId = "";
        }
        StringBuilder sbW = w.w("quick_", str14, "_", widgetId, "_");
        sbW.append(this.b);
        String string2 = sbW.toString();
        String str15 = restaurant.mId;
        String str16 = str15 == null ? "" : str15;
        String str17 = restaurant.mName;
        String str18 = str17 == null ? "" : str17;
        String str19 = restaurant.mImagePath;
        String str20 = str19 == null ? "" : str19;
        String strO3 = restaurant.o();
        String str21 = strO3 == null ? "" : strO3;
        String str22 = (String) obj;
        QuickRestaurantCommsKind quickRestaurantCommsKind = (QuickRestaurantCommsKind) pairP.b;
        boolean zQ = restaurant.q();
        boolean z4 = restaurant.isPromoted;
        boolean z5 = this.s;
        boolean z6 = this.f76503f;
        boolean z7 = !z6;
        RestaurantSla restaurantSla = restaurant.sla;
        boolean z8 = (restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS;
        boolean zT = restaurant.t();
        if (z) {
            SwiggyOneInfo swiggyOneInfo2 = restaurant.swiggyOneInfo;
            Integer badgeType2 = swiggyOneInfo2 != null ? swiggyOneInfo2.getBadgeType() : null;
            if (badgeType2 != null && badgeType2.intValue() == 2) {
                quickOneBadge = QuickOneBadge.ONE_LITE;
            } else {
                int badgeType3 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                if (badgeType2 != null && badgeType2.intValue() == badgeType3) {
                    quickOneBadge = QuickOneBadge.ONE_BLACK;
                } else {
                    quickOneBadge = badgeType2 == null ? QuickOneBadge.NONE : QuickOneBadge.ONE;
                }
            }
        } else {
            quickOneBadge = QuickOneBadge.NONE;
        }
        QuickOneBadge quickOneBadge2 = quickOneBadge;
        if (z) {
            SwiggyOneInfo swiggyOneInfo3 = restaurant.swiggyOneInfo;
            if (swiggyOneInfo3 != null && (badgeType = swiggyOneInfo3.getBadgeType()) != null) {
                if (badgeType.intValue() == 2) {
                }
                List list = listW0;
                arrayList = new ArrayList(b0.q(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    b bVar = (b) it.next();
                    menuItem = bVar.f76498a;
                    if (menuItem.u()) {
                        strH = menuItem.f();
                    } else {
                        strH = menuItem.h();
                    }
                    String str23 = strH;
                    boolean z9 = z4;
                    Iterator it2 = it;
                    if (Intrinsics.e(menuItem.r(), MenuItem.VEG)) {
                        string = kVar.getString(in.swiggy.android.itemcollection.d.veg);
                    } else {
                        string = kVar.getString(in.swiggy.android.itemcollection.d.non_veg);
                    }
                    int i4 = size;
                    str7 = menuItem.mId;
                    if (str7 == null) {
                        str8 = "";
                    } else {
                        str8 = str7;
                    }
                    str9 = menuItem.mName;
                    if (str9 == null) {
                        str10 = "";
                    } else {
                        str10 = str9;
                    }
                    strH2 = menuItem.h();
                    if (menuItem.u()) {
                        str11 = strH2;
                    } else {
                        str11 = null;
                    }
                    strR = menuItem.r();
                    boolean z10 = z5;
                    if (strR != null) {
                        iHashCode = strR.hashCode();
                        itemCollectionModel = itemCollectionModel2;
                        if (iHashCode != -1986526805) {
                            if (iHashCode != 68581) {
                                if (iHashCode != 84856 && strR.equals(MenuItem.VEG)) {
                                    quickDishDietaryType = QuickDishDietaryType.VEG;
                                }
                            } else if (strR.equals(MenuItem.EGG)) {
                                quickDishDietaryType = QuickDishDietaryType.EGG;
                            }
                        } else if (strR.equals(MenuItem.NON_VEG)) {
                            quickDishDietaryType = QuickDishDietaryType.NON_VEG;
                        }
                        QuickDishDietaryType quickDishDietaryType2 = quickDishDietaryType;
                        boolean z11 = bVar.b;
                        str12 = menuItem.mId;
                        if (str12 == null) {
                            str12 = "";
                        }
                        num = (Integer) this.p.get(str12);
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (z6) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        int i5 = in.swiggy.android.itemcollection.d.dish_a11y;
                        str13 = menuItem.mName;
                        if (str13 == null) {
                            str13 = "";
                        }
                        arrayList.add(new in.swiggy.android.widget.quick.item.compose.kit.a(str8, str10, str23, str11, quickDishDietaryType2, z11, iIntValue, i3, kVar.d(i5, str13, string, str23)));
                        z4 = z9;
                        it = it2;
                        size = i4;
                        z5 = z10;
                        itemCollectionModel2 = itemCollectionModel;
                    } else {
                        itemCollectionModel = itemCollectionModel2;
                    }
                    quickDishDietaryType = QuickDishDietaryType.NONE;
                    QuickDishDietaryType quickDishDietaryType3 = quickDishDietaryType;
                    boolean z12 = bVar.b;
                    str12 = menuItem.mId;
                    if (str12 == null) {
                        str12 = "";
                    }
                    num = (Integer) this.p.get(str12);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (z6) {
                        i3 = 1;
                    } else {
                        i3 = 2;
                    }
                    int i6 = in.swiggy.android.itemcollection.d.dish_a11y;
                    str13 = menuItem.mName;
                    if (str13 == null) {
                        str13 = "";
                    }
                    arrayList.add(new in.swiggy.android.widget.quick.item.compose.kit.a(str8, str10, str23, str11, quickDishDietaryType3, z12, iIntValue, i3, kVar.d(i6, str13, string, str23)));
                    z4 = z9;
                    it = it2;
                    size = i4;
                    z5 = z10;
                    itemCollectionModel2 = itemCollectionModel;
                }
                boolean z13 = z4;
                i2 = size;
                boolean z14 = z5;
                ItemCollectionModel itemCollectionModel3 = itemCollectionModel2;
                menuItemsWithSectionTitle = itemCollectionModel3.getMenuItemsWithSectionTitle();
                if (menuItemsWithSectionTitle != null) {
                    title = menuItemsWithSectionTitle.getTitle();
                } else {
                    title = null;
                }
                numValueOf = Integer.valueOf(i2);
                if (i2 <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    strD = kVar.d(l.dls_ck_additional_count_info, Integer.valueOf(numValueOf.intValue()));
                } else {
                    strD = null;
                }
                text = itemCollectionModel3.getMarkerComms().getText();
                if (StringsKt.T(text)) {
                    str2 = null;
                } else {
                    str2 = text;
                }
                iconImageId = itemCollectionModel3.getMarkerComms().getIconImageId();
                if (StringsKt.T(iconImageId)) {
                    str3 = null;
                } else {
                    str3 = iconImageId;
                }
                String textColor = itemCollectionModel3.getMarkerComms().getTextColor();
                TextColor textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                TextColor textColorG = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(textColor, "button_background_primary"), textColor2);
                TextColor textColorG2 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(itemCollectionModel3.getMarkerComms().getIconTintColor(), "button_background_primary"), textColor2);
                if (StringsKt.T(str22)) {
                    int i7 = in.swiggy.android.itemcollection.d.quicks_header_description_a11y_no_offers;
                    str6 = restaurant.mName;
                    if (str6 == null) {
                        str6 = "";
                    }
                    strO2 = restaurant.o();
                    if (strO2 == null) {
                        strO2 = "";
                    }
                    strD2 = kVar.d(i7, str6, strO2);
                } else {
                    int i8 = in.swiggy.android.itemcollection.d.quicks_header_description_a11y;
                    str4 = restaurant.mName;
                    if (str4 == null) {
                        str4 = "";
                    }
                    strO = restaurant.o();
                    if (strO == null) {
                        strO = "";
                    }
                    if (kotlin.text.x.p(str22, " +", false)) {
                        strConcat = str22.concat(" one benefits");
                    } else {
                        strConcat = str22;
                    }
                    strD2 = kVar.d(i8, str4, strO, strConcat);
                }
                String str24 = strD2;
                z2 = this.s;
                str5 = restaurant.mName;
                if (z2) {
                    strConcat2 = "Marked as favourite ".concat(str5 != null ? str5 : "");
                } else {
                    strConcat2 = "Mark as favourite ".concat(str5 != null ? str5 : "");
                }
                String str25 = strConcat2;
                numValueOf2 = Integer.valueOf(i2);
                if (i2 <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    strD3 = kVar.d(in.swiggy.android.itemcollection.d.show_more_text, Integer.valueOf(numValueOf2.intValue()));
                } else {
                    strD3 = null;
                }
                return new m(string2, this.f76501d, this.f76502e, new in.swiggy.android.widget.quick.item.compose.kit.l(this.f76504g, str16, str18, str20, str21, str22, quickRestaurantCommsKind, zQ, z13, z14, z7, z8, zT, quickOneBadge2, str, arrayList, title, strD, str2, str3, textColorG, textColorG2, str24, str25, strD3));
            }
            str = "benefits";
            List list2 = listW0;
            arrayList = new ArrayList(b0.q(list2, 10));
            it = list2.iterator();
            while (it.hasNext()) {
                b bVar2 = (b) it.next();
                menuItem = bVar2.f76498a;
                if (menuItem.u()) {
                    strH = menuItem.f();
                } else {
                    strH = menuItem.h();
                }
                String str26 = strH;
                boolean z15 = z4;
                Iterator it3 = it;
                if (Intrinsics.e(menuItem.r(), MenuItem.VEG)) {
                    string = kVar.getString(in.swiggy.android.itemcollection.d.veg);
                } else {
                    string = kVar.getString(in.swiggy.android.itemcollection.d.non_veg);
                }
                int i9 = size;
                str7 = menuItem.mId;
                if (str7 == null) {
                    str8 = "";
                } else {
                    str8 = str7;
                }
                str9 = menuItem.mName;
                if (str9 == null) {
                    str10 = "";
                } else {
                    str10 = str9;
                }
                strH2 = menuItem.h();
                if (menuItem.u()) {
                    str11 = strH2;
                } else {
                    str11 = null;
                }
                strR = menuItem.r();
                boolean z16 = z5;
                if (strR != null) {
                    iHashCode = strR.hashCode();
                    itemCollectionModel = itemCollectionModel2;
                    if (iHashCode != -1986526805) {
                        if (iHashCode != 68581) {
                            if (iHashCode != 84856) {
                                quickDishDietaryType = QuickDishDietaryType.VEG;
                            }
                        } else if (strR.equals(MenuItem.EGG)) {
                            quickDishDietaryType = QuickDishDietaryType.EGG;
                        }
                    } else if (strR.equals(MenuItem.NON_VEG)) {
                        quickDishDietaryType = QuickDishDietaryType.NON_VEG;
                    }
                    QuickDishDietaryType quickDishDietaryType4 = quickDishDietaryType;
                    boolean z17 = bVar2.b;
                    str12 = menuItem.mId;
                    if (str12 == null) {
                        str12 = "";
                    }
                    num = (Integer) this.p.get(str12);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (z6) {
                        i3 = 1;
                    } else {
                        i3 = 2;
                    }
                    int i10 = in.swiggy.android.itemcollection.d.dish_a11y;
                    str13 = menuItem.mName;
                    if (str13 == null) {
                        str13 = "";
                    }
                    arrayList.add(new in.swiggy.android.widget.quick.item.compose.kit.a(str8, str10, str26, str11, quickDishDietaryType4, z17, iIntValue, i3, kVar.d(i10, str13, string, str26)));
                    z4 = z15;
                    it = it3;
                    size = i9;
                    z5 = z16;
                    itemCollectionModel2 = itemCollectionModel;
                } else {
                    itemCollectionModel = itemCollectionModel2;
                }
                quickDishDietaryType = QuickDishDietaryType.NONE;
                QuickDishDietaryType quickDishDietaryType5 = quickDishDietaryType;
                boolean z18 = bVar2.b;
                str12 = menuItem.mId;
                if (str12 == null) {
                    str12 = "";
                }
                num = (Integer) this.p.get(str12);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (z6) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                int i11 = in.swiggy.android.itemcollection.d.dish_a11y;
                str13 = menuItem.mName;
                if (str13 == null) {
                    str13 = "";
                }
                arrayList.add(new in.swiggy.android.widget.quick.item.compose.kit.a(str8, str10, str26, str11, quickDishDietaryType5, z18, iIntValue, i3, kVar.d(i11, str13, string, str26)));
                z4 = z15;
                it = it3;
                size = i9;
                z5 = z16;
                itemCollectionModel2 = itemCollectionModel;
            }
            boolean z19 = z4;
            i2 = size;
            boolean z110 = z5;
            ItemCollectionModel itemCollectionModel4 = itemCollectionModel2;
            menuItemsWithSectionTitle = itemCollectionModel4.getMenuItemsWithSectionTitle();
            if (menuItemsWithSectionTitle != null) {
                title = menuItemsWithSectionTitle.getTitle();
            } else {
                title = null;
            }
            numValueOf = Integer.valueOf(i2);
            if (i2 <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                strD = kVar.d(l.dls_ck_additional_count_info, Integer.valueOf(numValueOf.intValue()));
            } else {
                strD = null;
            }
            text = itemCollectionModel4.getMarkerComms().getText();
            if (StringsKt.T(text)) {
                str2 = text;
            } else {
                str2 = null;
            }
            iconImageId = itemCollectionModel4.getMarkerComms().getIconImageId();
            if (StringsKt.T(iconImageId)) {
                str3 = iconImageId;
            } else {
                str3 = null;
            }
            String textColor3 = itemCollectionModel4.getMarkerComms().getTextColor();
            TextColor textColor4 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            TextColor textColorG3 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(textColor3, "button_background_primary"), textColor4);
            TextColor textColorG4 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(itemCollectionModel4.getMarkerComms().getIconTintColor(), "button_background_primary"), textColor4);
            if (StringsKt.T(str22)) {
                int i12 = in.swiggy.android.itemcollection.d.quicks_header_description_a11y_no_offers;
                str6 = restaurant.mName;
                if (str6 == null) {
                    str6 = "";
                }
                strO2 = restaurant.o();
                if (strO2 == null) {
                    strO2 = "";
                }
                strD2 = kVar.d(i12, str6, strO2);
            } else {
                int i13 = in.swiggy.android.itemcollection.d.quicks_header_description_a11y;
                str4 = restaurant.mName;
                if (str4 == null) {
                    str4 = "";
                }
                strO = restaurant.o();
                if (strO == null) {
                    strO = "";
                }
                if (kotlin.text.x.p(str22, " +", false)) {
                    strConcat = str22.concat(" one benefits");
                } else {
                    strConcat = str22;
                }
                strD2 = kVar.d(i13, str4, strO, strConcat);
            }
            String str27 = strD2;
            z2 = this.s;
            str5 = restaurant.mName;
            if (z2) {
                strConcat2 = "Marked as favourite ".concat(str5 != null ? str5 : "");
            } else {
                strConcat2 = "Mark as favourite ".concat(str5 != null ? str5 : "");
            }
            String str28 = strConcat2;
            numValueOf2 = Integer.valueOf(i2);
            if (i2 <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                strD3 = kVar.d(in.swiggy.android.itemcollection.d.show_more_text, Integer.valueOf(numValueOf2.intValue()));
            } else {
                strD3 = null;
            }
            return new m(string2, this.f76501d, this.f76502e, new in.swiggy.android.widget.quick.item.compose.kit.l(this.f76504g, str16, str18, str20, str21, str22, quickRestaurantCommsKind, zQ, z19, z110, z7, z8, zT, quickOneBadge2, str, arrayList, title, strD, str2, str3, textColorG3, textColorG4, str27, str28, strD3));
        }
        str = "";
        List list3 = listW0;
        arrayList = new ArrayList(b0.q(list3, 10));
        it = list3.iterator();
        while (it.hasNext()) {
            b bVar3 = (b) it.next();
            menuItem = bVar3.f76498a;
            if (menuItem.u()) {
                strH = menuItem.f();
            } else {
                strH = menuItem.h();
            }
            String str29 = strH;
            boolean z111 = z4;
            Iterator it4 = it;
            if (Intrinsics.e(menuItem.r(), MenuItem.VEG)) {
                string = kVar.getString(in.swiggy.android.itemcollection.d.veg);
            } else {
                string = kVar.getString(in.swiggy.android.itemcollection.d.non_veg);
            }
            int i14 = size;
            str7 = menuItem.mId;
            if (str7 == null) {
                str8 = "";
            } else {
                str8 = str7;
            }
            str9 = menuItem.mName;
            if (str9 == null) {
                str10 = "";
            } else {
                str10 = str9;
            }
            strH2 = menuItem.h();
            if (menuItem.u()) {
                str11 = strH2;
            } else {
                str11 = null;
            }
            strR = menuItem.r();
            boolean z112 = z5;
            if (strR != null) {
                iHashCode = strR.hashCode();
                itemCollectionModel = itemCollectionModel2;
                if (iHashCode != -1986526805) {
                    if (iHashCode != 68581) {
                        if (iHashCode != 84856) {
                            quickDishDietaryType = QuickDishDietaryType.VEG;
                        }
                    } else if (strR.equals(MenuItem.EGG)) {
                        quickDishDietaryType = QuickDishDietaryType.EGG;
                    }
                } else if (strR.equals(MenuItem.NON_VEG)) {
                    quickDishDietaryType = QuickDishDietaryType.NON_VEG;
                }
                QuickDishDietaryType quickDishDietaryType6 = quickDishDietaryType;
                boolean z113 = bVar3.b;
                str12 = menuItem.mId;
                if (str12 == null) {
                    str12 = "";
                }
                num = (Integer) this.p.get(str12);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (z6) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                int i15 = in.swiggy.android.itemcollection.d.dish_a11y;
                str13 = menuItem.mName;
                if (str13 == null) {
                    str13 = "";
                }
                arrayList.add(new in.swiggy.android.widget.quick.item.compose.kit.a(str8, str10, str29, str11, quickDishDietaryType6, z113, iIntValue, i3, kVar.d(i15, str13, string, str29)));
                z4 = z111;
                it = it4;
                size = i14;
                z5 = z112;
                itemCollectionModel2 = itemCollectionModel;
            } else {
                itemCollectionModel = itemCollectionModel2;
            }
            quickDishDietaryType = QuickDishDietaryType.NONE;
            QuickDishDietaryType quickDishDietaryType7 = quickDishDietaryType;
            boolean z114 = bVar3.b;
            str12 = menuItem.mId;
            if (str12 == null) {
                str12 = "";
            }
            num = (Integer) this.p.get(str12);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (z6) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            int i16 = in.swiggy.android.itemcollection.d.dish_a11y;
            str13 = menuItem.mName;
            if (str13 == null) {
                str13 = "";
            }
            arrayList.add(new in.swiggy.android.widget.quick.item.compose.kit.a(str8, str10, str29, str11, quickDishDietaryType7, z114, iIntValue, i3, kVar.d(i16, str13, string, str29)));
            z4 = z111;
            it = it4;
            size = i14;
            z5 = z112;
            itemCollectionModel2 = itemCollectionModel;
        }
        boolean z115 = z4;
        i2 = size;
        boolean z116 = z5;
        ItemCollectionModel itemCollectionModel5 = itemCollectionModel2;
        menuItemsWithSectionTitle = itemCollectionModel5.getMenuItemsWithSectionTitle();
        if (menuItemsWithSectionTitle != null) {
            title = menuItemsWithSectionTitle.getTitle();
        } else {
            title = null;
        }
        numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            strD = kVar.d(l.dls_ck_additional_count_info, Integer.valueOf(numValueOf.intValue()));
        } else {
            strD = null;
        }
        text = itemCollectionModel5.getMarkerComms().getText();
        if (StringsKt.T(text)) {
            str2 = text;
        } else {
            str2 = null;
        }
        iconImageId = itemCollectionModel5.getMarkerComms().getIconImageId();
        if (StringsKt.T(iconImageId)) {
            str3 = iconImageId;
        } else {
            str3 = null;
        }
        String textColor5 = itemCollectionModel5.getMarkerComms().getTextColor();
        TextColor textColor6 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        TextColor textColorG5 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(textColor5, "button_background_primary"), textColor6);
        TextColor textColorG6 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(itemCollectionModel5.getMarkerComms().getIconTintColor(), "button_background_primary"), textColor6);
        if (StringsKt.T(str22)) {
            int i17 = in.swiggy.android.itemcollection.d.quicks_header_description_a11y_no_offers;
            str6 = restaurant.mName;
            if (str6 == null) {
                str6 = "";
            }
            strO2 = restaurant.o();
            if (strO2 == null) {
                strO2 = "";
            }
            strD2 = kVar.d(i17, str6, strO2);
        } else {
            int i18 = in.swiggy.android.itemcollection.d.quicks_header_description_a11y;
            str4 = restaurant.mName;
            if (str4 == null) {
                str4 = "";
            }
            strO = restaurant.o();
            if (strO == null) {
                strO = "";
            }
            if (kotlin.text.x.p(str22, " +", false)) {
                strConcat = str22.concat(" one benefits");
            } else {
                strConcat = str22;
            }
            strD2 = kVar.d(i18, str4, strO, strConcat);
        }
        String str210 = strD2;
        z2 = this.s;
        str5 = restaurant.mName;
        if (z2) {
            strConcat2 = "Marked as favourite ".concat(str5 != null ? str5 : "");
        } else {
            strConcat2 = "Mark as favourite ".concat(str5 != null ? str5 : "");
        }
        String str211 = strConcat2;
        numValueOf2 = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            strD3 = kVar.d(in.swiggy.android.itemcollection.d.show_more_text, Integer.valueOf(numValueOf2.intValue()));
        } else {
            strD3 = null;
        }
        return new m(string2, this.f76501d, this.f76502e, new in.swiggy.android.widget.quick.item.compose.kit.l(this.f76504g, str16, str18, str20, str21, str22, quickRestaurantCommsKind, zQ, z115, z116, z7, z8, zT, quickOneBadge2, str, arrayList, title, strD, str2, str3, textColorG5, textColorG6, str210, str211, strD3));
    }

    public final void i() {
        Restaurant restaurant = this.f76509l;
        Object obj = restaurant.requestContexts;
        if (obj == null) {
            obj = EmptyList.f87280a;
        }
        HashMap mapE = kotlin.collections.p0.e(new Pair("restaurant_request_context", obj));
        Map map = this.f76506i;
        if (!map.isEmpty()) {
            mapE.put("nav_search_meta_map", map);
        }
        b2 b2Var = (b2) this.f76508k.f35729i;
        String str = restaurant.mId;
        if (str == null) {
            str = "";
        }
        b2Var.f69854a.a(new h1("menu", str, mapE, null, null, null, null, null, 248));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        ud udVar = this.f76508k;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = (in.swiggy.android.widget.restaurant.commons.services.i) udVar.f35725e;
        io.reactivex.internal.disposables.a aVar = (io.reactivex.internal.disposables.a) udVar.f35728h;
        if (this.q) {
            return;
        }
        final int i2 = 1;
        this.q = true;
        final int i3 = 0;
        ListIterator listIterator = this.o.listIterator(0);
        while (true) {
            kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
            if (!dVar.hasNext()) {
                io.reactivex.subjects.b bVar = iVar.f77250j;
                final QuickItemComposeViewModel$subscribeToFavouriteChanges$1 quickItemComposeViewModel$subscribeToFavouriteChanges$1 = new QuickItemComposeViewModel$subscribeToFavouriteChanges$1(1, this, c.class, "onLoggedInStatusChanged", "onLoggedInStatusChanged(Z)V", 0);
                aVar.b(bVar.subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.quick.item.compose.factory.a
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj) {
                        int i4 = i3;
                        Function1 function1 = quickItemComposeViewModel$subscribeToFavouriteChanges$1;
                        switch (i4) {
                            case 0:
                                ((QuickItemComposeViewModel$subscribeToFavouriteChanges$1) function1).invoke(obj);
                                break;
                            case 1:
                                ((QuickItemComposeViewModel$subscribeToFavouriteChanges$3) function1).invoke(obj);
                                break;
                            default:
                                ((j) function1).invoke(obj);
                                break;
                        }
                    }
                }, new in.swiggy.android.widget.dish.compose.factory.d(11, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(7))));
                io.reactivex.subjects.c cVar = iVar.f77246f;
                final QuickItemComposeViewModel$subscribeToFavouriteChanges$3 quickItemComposeViewModel$subscribeToFavouriteChanges$3 = new QuickItemComposeViewModel$subscribeToFavouriteChanges$3(1, this, c.class, "onFavouriteResponse", "onFavouriteResponse(Lin/swiggy/android/tejas/Response;)V", 0);
                aVar.b(cVar.subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.quick.item.compose.factory.a
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj) {
                        int i4 = i2;
                        Function1 function1 = quickItemComposeViewModel$subscribeToFavouriteChanges$3;
                        switch (i4) {
                            case 0:
                                ((QuickItemComposeViewModel$subscribeToFavouriteChanges$1) function1).invoke(obj);
                                break;
                            case 1:
                                ((QuickItemComposeViewModel$subscribeToFavouriteChanges$3) function1).invoke(obj);
                                break;
                            default:
                                ((j) function1).invoke(obj);
                                break;
                        }
                    }
                }, new in.swiggy.android.widget.dish.compose.factory.d(12, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(8))));
                iVar.c();
                return;
            }
            MenuItem menuItem = ((b) dVar.next()).f76498a;
            String str = menuItem.mId;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) udVar.b;
            String str3 = this.f76509l.mId;
            str3.getClass();
            final int i4 = 2;
            ICartService cartService = iCartServiceProvider.getCartService(new CartServiceProviderContext(str3, null, 2, null));
            a0 a0VarI = cartService.subscribeMenuItemChanged(str2).i(io.reactivex.android.schedulers.b.a());
            final j jVar = new j(cartService, menuItem, this, str2, 5);
            aVar.b(a0VarI.l(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.quick.item.compose.factory.a
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i5 = i4;
                    Function1 function1 = jVar;
                    switch (i5) {
                        case 0:
                            ((QuickItemComposeViewModel$subscribeToFavouriteChanges$1) function1).invoke(obj);
                            break;
                        case 1:
                            ((QuickItemComposeViewModel$subscribeToFavouriteChanges$3) function1).invoke(obj);
                            break;
                        default:
                            ((j) function1).invoke(obj);
                            break;
                    }
                }
            }, new in.swiggy.android.widget.dish.compose.factory.d(10, new in.swiggy.android.widget.page.section.navigator.compose.factory.a(6))));
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        if (this.t) {
            return;
        }
        this.t = true;
        String str = (String) p().f87263a;
        String text = this.f76499a.getMarkerComms().getText();
        boolean z = this.s;
        this.n.f(this.b, this.f76499a, str, text, this.f76500c, this.f76505h, z);
    }

    public final void o() {
        ud udVar = this.f76508k;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = (in.swiggy.android.widget.restaurant.commons.services.i) udVar.f35725e;
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) udVar.f35724d)).T();
        Restaurant restaurant = this.f76509l;
        if (!zT) {
            String str = restaurant.mId;
            str.getClass();
            iVar.getClass();
            iVar.f77252l = str;
            ((b2) udVar.f35729i).f69854a.a(new h1("login", null, null, null, null, null, null, null, 254));
            return;
        }
        t(!this.s);
        boolean z = this.s;
        in.swiggy.android.itemcollection.quicks.analytics.a aVar = this.n;
        aVar.getClass();
        restaurant.getClass();
        in.swiggy.android.analytics.gtm.c cVarI = aVar.a().i(aVar.f55332a, "click-favorite-button-item", restaurant.mId, String.valueOf(this.b + 1), JSONObjectInstrumentation.toString(new JSONObject(o0.b(new Pair("Favorite", Boolean.valueOf(z))))), androidx.compose.ui.unit.a.q("query", this.f76505h));
        if (cVarI != null) {
            aVar.a().d(cVarI);
        }
        in.swiggy.android.tejas.oldapi.network.requests.o oVar = new in.swiggy.android.tejas.oldapi.network.requests.o(this.s, restaurant.mId);
        iVar.getClass();
        iVar.f77248h.invoke(oVar);
    }

    public final Pair p() {
        ArrayList arrayList;
        String strS;
        String strValueOf;
        SwiggyOneLogo logoCtx;
        Object next;
        Object next2;
        List discountInfosList;
        TextMessage message;
        Restaurant restaurant = this.f76509l;
        OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
        String logo = null;
        String text = (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null) ? null : message.getText();
        if (text == null) {
            text = "";
        }
        if (!StringsKt.T(text)) {
            return new Pair(text, QuickRestaurantCommsKind.ORDERABILITY);
        }
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
        if (aggregatedDiscountInfoV4 == null || (discountInfosList = aggregatedDiscountInfoV4.getDiscountInfosList()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : discountInfosList) {
                if (((AggregatedDiscountInfoV3) obj).getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            strS = s(restaurant.mAggregatedDiscountInfoV3);
        } else {
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AggregatedDiscountInfoV3) next).getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREEBIE);
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) next;
            Iterator it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (((AggregatedDiscountInfoV3) next2).getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_FREEBIE);
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV5 = (AggregatedDiscountInfoV3) next2;
            if (arrayList.size() > 1 && aggregatedDiscountInfoV3 != null) {
                strS = s(aggregatedDiscountInfoV5);
            } else if (arrayList.size() == 1 && aggregatedDiscountInfoV3 == null) {
                strS = s(aggregatedDiscountInfoV5);
            } else {
                strS = (arrayList.size() != 1 || aggregatedDiscountInfoV3 == null) ? s(restaurant.mAggregatedDiscountInfoV3) : "";
            }
        }
        if (StringsKt.T(strS)) {
            return new Pair("", QuickRestaurantCommsKind.NONE);
        }
        SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
        if (swiggyOneInfo != null && (logoCtx = swiggyOneInfo.getLogoCtx()) != null) {
            logo = logoCtx.getLogo();
        }
        boolean z = logo == null || logo.length() == 0;
        if (strS.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char cCharAt = strS.charAt(0);
            if (Character.isLowerCase(cCharAt)) {
                Locale locale = Locale.getDefault();
                locale.getClass();
                strValueOf = CharsKt.d(cCharAt, locale);
            } else {
                strValueOf = String.valueOf(cCharAt);
            }
            sb.append((Object) strValueOf);
            sb.append(strS.substring(1));
            strS = sb.toString();
        }
        if (!z) {
            strS = strS.concat(" + ");
        }
        return new Pair(strS, !StringsKt.T(com.bumptech.glide.f.u(restaurant)) ? QuickRestaurantCommsKind.FLASH_DEAL : QuickRestaurantCommsKind.OFFER);
    }

    public final void t(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        p pVar = (p) this.f76508k.f35726f;
        String str = this.f76509l.mId;
        str.getClass();
        pVar.b(str, this.s);
        m mVarH = h();
        q0 q0Var = this.w;
        q0Var.getClass();
        q0Var.l(null, mVarH);
    }
}
