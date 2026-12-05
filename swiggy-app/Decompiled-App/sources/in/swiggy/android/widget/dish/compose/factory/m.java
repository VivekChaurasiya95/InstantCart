package in.swiggy.android.widget.dish.compose.factory;

import android.content.SharedPreferences;
import androidx.work.impl.model.p;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.presentation.food.v2.CategoryType;
import com.swiggy.presentation.food.v2.DishCollectionType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.dagger.r6;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.referral.y;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.CategoryStyle;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Style;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.header.model.CreativeType;
import in.swiggy.android.tejas.feature.menu.header.model.HeaderDescriptionSuffix;
import in.swiggy.android.track.v4.service.a0;
import in.swiggy.android.widget.compose.kit.b0;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.dish.compose.kit.MenuCategoryHeaderKind;
import in.swiggy.android.widget.dish.compose.kit.e0;
import in.swiggy.android.widget.dish.compose.kit.f0;
import in.swiggy.android.widget.dish.compose.kit.g0;
import in.swiggy.android.widget.dish.compose.kit.i0;
import in.swiggy.android.widget.dish.compose.kit.j0;
import in.swiggy.android.widget.dish.compose.kit.k0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p0;
import kotlin.collections.w;
import kotlin.collections.x;
import kotlin.collections.x0;
import kotlin.collections.y0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.q;
import kotlin.sequences.s;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements in.swiggy.android.widget.compose.kit.f {
    public static final Padding s = new Padding(16.0f, 16.0f, 16.0f, 16.0f);
    public static final Padding t = new Padding(16.0f, 16.0f, 16.0f, 16.0f);
    public static final SeparatorStyle u = new SeparatorStyle("#0D02060C", 16.0f, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null), null, 8, null);
    public static final SeparatorStyle v = new SeparatorStyle("#0D02060C", 1.0f, new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10, null), null, 8, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f70796a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r6 f70797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f70798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f70799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f70800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.menu.category.footer.compose.factory.a f70801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f70802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f70803i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SharedPreferences f70804j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h1 f70805k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f70806l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f70807m;
    public final ICartServiceProvider n;
    public final in.swiggy.android.repositories.interfaces.a o;
    public final in.swiggy.android.widget.dynamic.widget.compose.factory.c p;
    public final Optional q;
    public final b2 r;

    public m(in.swiggy.android.analytics.interfaces.a aVar, String str, r6 r6Var, io.reactivex.internal.disposables.a aVar2, dagger.a aVar3, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.widget.menu.category.footer.compose.factory.a aVar4, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.b bVar, SharedPreferences sharedPreferences, h1 h1Var, in.swiggy.android.differentialapps.b bVar2, in.swiggy.android.mvvm.services.k kVar, ICartServiceProvider iCartServiceProvider, in.swiggy.android.repositories.interfaces.a aVar5, in.swiggy.android.widget.dynamic.widget.compose.factory.c cVar2, Optional optional, b2 b2Var) {
        aVar.getClass();
        str.getClass();
        r6Var.getClass();
        aVar2.getClass();
        aVar3.getClass();
        cVar.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        h1Var.getClass();
        bVar2.getClass();
        kVar.getClass();
        iCartServiceProvider.getClass();
        aVar5.getClass();
        optional.getClass();
        b2Var.getClass();
        this.f70796a = aVar;
        this.b = str;
        this.f70797c = r6Var;
        this.f70798d = aVar2;
        this.f70799e = aVar3;
        this.f70800f = cVar;
        this.f70801g = aVar4;
        this.f70802h = iFeatureFlags;
        this.f70803i = bVar;
        this.f70804j = sharedPreferences;
        this.f70805k = h1Var;
        this.f70806l = bVar2;
        this.f70807m = kVar;
        this.n = iCartServiceProvider;
        this.o = aVar5;
        this.p = cVar2;
        this.q = optional;
        this.r = b2Var;
    }

    public static String g(int i2, String str, String str2, String str3, String str4, String str5) {
        String strL = l(str2);
        String strL2 = l(str3);
        String strL3 = l(str4);
        String strK = k(str5);
        if (StringsKt.T(strK)) {
            strK = null;
        }
        return CollectionsKt.b0(x.v(new String[]{str, strL, strL2, strL3, strK, String.valueOf(i2)}), "_", null, null, null, 62);
    }

    public static String h(String str, String str2, ListingMenuItem listingMenuItem) {
        String strB0;
        Restaurant restaurant;
        MenuItem menuItem;
        in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
        Pair pair = new Pair("section", str);
        Pair pair2 = new Pair("Subcollection", str2);
        String str3 = null;
        if (listingMenuItem == null || (menuItem = listingMenuItem.getMenuItem()) == null) {
            strB0 = null;
        } else {
            Iterable iterable = menuItem.itemLevelOfferTag;
            if (iterable == null) {
                iterable = EmptyList.f87280a;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String id = ((ItemLevelOfferTags) it.next()).getId();
                if (id != null) {
                    arrayList.add(id);
                }
            }
            Iterable iterable2 = menuItem.specialCategoryTags;
            if (iterable2 == null) {
                iterable2 = EmptyList.f87280a;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = iterable2.iterator();
            while (it2.hasNext()) {
                String id2 = ((MenuSpecialItemCategoryTags) it2.next()).getId();
                if (id2 != null) {
                    arrayList2.add(id2);
                }
            }
            strB0 = CollectionsKt.b0(CollectionsKt.j0(arrayList2, arrayList), null, null, null, null, 63);
        }
        Pair pair3 = new Pair("Badge_id", strB0);
        if (listingMenuItem != null && (restaurant = listingMenuItem.getRestaurant()) != null) {
            str3 = restaurant.mId;
        }
        String strC = cVarT.c(p0.g(pair, pair2, pair3, new Pair("Restaurant_id", str3)));
        strC.getClass();
        return strC;
    }

    public static String k(String str) {
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        ArrayList arrayList = new ArrayList(lowerCase.length());
        int i2 = 0;
        while (true) {
            char c2 = '_';
            if (i2 >= lowerCase.length()) {
                return StringsKt.v0(CollectionsKt.b0(arrayList, "", null, null, null, 62), '_');
            }
            char cCharAt = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt)) {
                c2 = cCharAt;
            }
            arrayList.add(Character.valueOf(c2));
            i2++;
        }
    }

    public static String l(String str) {
        if (str == null || StringsKt.T(str) || str.equals("null")) {
            str = null;
        }
        if (str != null) {
            return k(str);
        }
        return null;
    }

    public static h0 o(k0 k0Var, Function1 function1, Set set, y yVar, Function0 function0) {
        n nVar = new n(k0Var, function1, yVar);
        String str = k0Var.f70920f.z;
        String str2 = (str == null || StringsKt.T(str)) ? null : str;
        DishComposeWidgetFactory$toItemSlot$4 dishComposeWidgetFactory$toItemSlot$4 = new DishComposeWidgetFactory$toItemSlot$4(1, nVar, n.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
        Function0 a0Var = function0 == null ? new a0(27) : function0;
        ListBuilder listBuilderB = z.b();
        listBuilderB.add(new b0(k0Var.f70917c, 6, (Set) null));
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (!StringsKt.T((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            listBuilderB.add(new b0((String) it.next(), 6, (Set) null));
        }
        if (str2 != null) {
            listBuilderB.add(new b0((String) null, 5, x0.b(str2)));
        }
        return new h0(nVar.f70810d, dishComposeWidgetFactory$toItemSlot$4, a0Var, null, null, null, false, null, null, null, null, z.a(listBuilderB), null, null, null, null, 63480);
    }

    public static TextStyleV2 p(LabelFont labelFont, LabelFont labelFont2) {
        if (labelFont == null) {
            labelFont = labelFont2;
        }
        DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, null);
        return dlsFontZ != DlsFont.NOT_FOUND ? com.facebook.appevents.c.I0(in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ)) : androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null));
    }

    public static f0 r(SeparatorStyle separatorStyle, SeparatorStyle separatorStyle2) {
        if (separatorStyle == null) {
            separatorStyle = separatorStyle2;
        }
        float height = separatorStyle.getHeight();
        float left = separatorStyle.getPadding().getLeft();
        float top = separatorStyle.getPadding().getTop();
        float right = separatorStyle.getPadding().getRight();
        float bottom = separatorStyle.getPadding().getBottom();
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(separatorStyle.getColor(), "divider_color");
        String color = separatorStyle.getColor();
        if (!kotlin.text.x.x(color, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
            color = null;
        }
        return new f0(height, left, top, right, bottom, textColorC, color, separatorStyle.getStyle() == Style.DASHED);
    }

    public static String s(String str, int i2, CategoryStyle categoryStyle) {
        if (i2 <= 0) {
            return str;
        }
        if ((categoryStyle != null ? categoryStyle.getWidgetType() : null) != WidgetType.WIDGET_TYPE_DISH_FIRST_REVAMPED_V2) {
            return str + " (" + i2 + ")";
        }
        return str + " • " + i2 + " " + (i2 == 1 ? "item" : FirebaseAnalytics.Param.ITEMS);
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(MenuItemV2Entity.class), q.a(in.swiggy.android.tejas.feature.menu.itemcategory.models.d.class), q.a(in.swiggy.android.tejas.feature.menu.nestedCategory.model.a.class)});
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        listingCardEntity.getClass();
        MenuItemV2Entity menuItemV2Entity = listingCardEntity instanceof MenuItemV2Entity ? (MenuItemV2Entity) listingCardEntity : null;
        if (menuItemV2Entity == null) {
            return null;
        }
        return n(menuItemV2Entity, hVar, hVar.s, EmptySet.f87282a, hVar.b == 1, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:127:0x0214  */
    /* JADX WARN: Code duplicated, block: B:129:0x0217  */
    /* JADX WARN: Code duplicated, block: B:134:0x022a  */
    /* JADX WARN: Code duplicated, block: B:136:0x022d  */
    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:192:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:232:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:235:0x0607  */
    /* JADX WARN: Code duplicated, block: B:241:0x061c  */
    /* JADX WARN: Code duplicated, block: B:244:0x0639  */
    /* JADX WARN: Code duplicated, block: B:247:0x0644  */
    /* JADX WARN: Code duplicated, block: B:250:0x064c  */
    /* JADX WARN: Code duplicated, block: B:251:0x0651  */
    /* JADX WARN: Code duplicated, block: B:254:0x0666  */
    /* JADX WARN: Code duplicated, block: B:255:0x0669  */
    /* JADX WARN: Code duplicated, block: B:257:0x066d  */
    /* JADX WARN: Code duplicated, block: B:259:0x0682  */
    /* JADX WARN: Code duplicated, block: B:295:0x0725  */
    /* JADX WARN: Code duplicated, block: B:298:0x072d  */
    /* JADX WARN: Code duplicated, block: B:299:0x0730  */
    /* JADX WARN: Code duplicated, block: B:97:0x01af  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [in.swiggy.android.instamart.discovery.landing.compose.screen.g1] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17, types: [in.swiggy.android.widget.compose.kit.h0] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r17v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r63v0, types: [in.swiggy.android.widget.dish.compose.factory.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.util.List] */
    @Override // in.swiggy.android.widget.compose.kit.f
    public final List d(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        int iIntValue;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG;
        String strJ;
        AnalyticsData analyticsData;
        g1 g1Var;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA2;
        h0 h0VarA;
        boolean z;
        String str;
        List list;
        int i2;
        ?? r9;
        List listW0;
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG2;
        String widgetId;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA3;
        int i3;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA4;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA5;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA6;
        Restaurant data;
        WidgetType widgetType;
        ?? h0Var;
        int i4;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA7;
        int iB;
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG3;
        boolean z2;
        int i5;
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG4;
        boolean zE;
        int i6;
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG5;
        String strJ2;
        AnalyticsData analyticsDataB;
        Object g1Var2;
        ?? r13;
        boolean zF;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA8;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA9;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA10;
        Boolean bool = hVar.q;
        listingCardEntity.getClass();
        int i7 = 1;
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d)) {
            int i8 = 0;
            if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a)) {
                return kotlin.collections.a0.k(c(listingCardEntity, hVar));
            }
            in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity;
            in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVarB = aVar.b();
            String widgetId2 = aVar.getWidgetId();
            RequestContextMetadata contextMetadata = aVar.getContextMetadata();
            in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVarB2 = aVar.b();
            int size = 0;
            for (ListingCardEntity listingCardEntity2 : cVarB2.h()) {
                size += listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e ? ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity2).b().f().size() : listingCardEntity2 instanceof MenuItemV2Entity ? 1 : 0;
            }
            Integer numValueOf = Integer.valueOf(size);
            if (size <= 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                in.swiggy.android.tejas.feature.menu.header.model.d dVarG6 = cVarB2.g();
                Integer numValueOf2 = (dVarG6 == null || (cVarA = dVarG6.a()) == null) ? null : Integer.valueOf(cVarA.b());
                if (numValueOf2 != null) {
                    iIntValue = numValueOf2.intValue();
                }
                dVarG = aVar.b().g();
                if (dVarG != null || (cVarA2 = dVarG.a()) == null) {
                    strJ = null;
                } else {
                    strJ = cVarA2.j();
                }
                analyticsData = aVar.getAnalyticsData();
                if (analyticsData == null) {
                    g1Var = null;
                } else {
                    g1Var = new g1(new Ref$BooleanRef(), strJ, this, analyticsData, 11);
                }
                return m(cVarB, hVar, widgetId2, contextMetadata, i8, false, true, null, null, g1Var, null, null, false, Intrinsics.e(bool, Boolean.TRUE));
            }
            iIntValue = numValueOf.intValue();
            i8 = iIntValue;
            dVarG = aVar.b().g();
            if (dVarG != null) {
                strJ = null;
            } else {
                strJ = null;
            }
            analyticsData = aVar.getAnalyticsData();
            if (analyticsData == null) {
                g1Var = null;
            } else {
                g1Var = new g1(new Ref$BooleanRef(), strJ, this, analyticsData, 11);
            }
            return m(cVarB, hVar, widgetId2, contextMetadata, i8, false, true, null, null, g1Var, null, null, false, Intrinsics.e(bool, Boolean.TRUE));
        }
        in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity;
        FooterEntity footerEntityF = dVar.c().f();
        if (footerEntityF != null) {
            int size2 = dVar.c().h().size();
            Integer numK = dVar.c().k();
            if (size2 <= (numK != null ? numK.intValue() : 0)) {
                footerEntityF = null;
            }
            if (footerEntityF != null) {
                h0VarA = this.f70801g.a(footerEntityF, dVar.e(), dVar.getWidgetId(), hVar);
            } else {
                h0VarA = null;
            }
        } else {
            h0VarA = null;
        }
        boolean z3 = h0VarA != null;
        List listH = dVar.c().h();
        ArrayList<MenuItemV2Entity> arrayList = new ArrayList();
        for (Object obj : listH) {
            if (obj instanceof MenuItemV2Entity) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() != dVar.c().h().size()) {
            i2 = 0;
            r9 = 0;
            str = null;
        } else {
            CategoryStyle categoryStyleC = dVar.c().c();
            boolean z4 = categoryStyleC != null && ((widgetType = categoryStyleC.getWidgetType()) == WidgetType.WIDGET_TYPE_DISH_FIRST || widgetType == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2 || widgetType == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2) && categoryStyleC.getLayout().getColumns() > 0;
            for (MenuItemV2Entity menuItemV2Entity : arrayList) {
                in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVarC = dVar.c();
                RequestContextMetadata contextMetadata2 = dVar.getContextMetadata();
                RestaurantEntity restaurantEntityI = cVarC.i();
                if (restaurantEntityI != null && (data = restaurantEntityI.getData()) != null) {
                    menuItemV2Entity.getData().setRestaurant(data);
                }
                if (menuItemV2Entity.getContextMetadata() == null) {
                    menuItemV2Entity.setContextMetadata(contextMetadata2);
                }
            }
            CategoryStyle categoryStyleC2 = dVar.c().c();
            if (categoryStyleC2 == null) {
                z = z4;
                str = null;
                list = EmptyList.f87280a;
            } else {
                WidgetType widgetType2 = categoryStyleC2.getWidgetType();
                if (widgetType2 != WidgetType.WIDGET_TYPE_DISH_FIRST && widgetType2 != WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2 && widgetType2 != WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2) {
                    categoryStyleC2 = null;
                }
                if (categoryStyleC2 != null) {
                    List listH2 = dVar.c().h();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listH2) {
                        if (obj2 instanceof MenuItemV2Entity) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (arrayList2.isEmpty() || arrayList2.size() != dVar.c().h().size()) {
                        z = z4;
                        str = null;
                        list = EmptyList.f87280a;
                    } else {
                        int columns = categoryStyleC2.getLayout().getColumns();
                        Integer numValueOf3 = Integer.valueOf(columns);
                        if (columns <= 0) {
                            numValueOf3 = null;
                        }
                        if (numValueOf3 != null) {
                            int iIntValue2 = numValueOf3.intValue();
                            ArrayList arrayListM = CollectionsKt.M(arrayList2, iIntValue2);
                            if (categoryStyleC2.getSupportsEvenItemsOnly()) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj3 : arrayListM) {
                                    if (((List) obj3).size() == iIntValue2) {
                                        arrayList3.add(obj3);
                                    }
                                }
                                arrayListM = arrayList3;
                            }
                            Integer numK2 = dVar.c().k();
                            if (numK2 == null) {
                                listW0 = arrayListM;
                            } else {
                                if (numK2.intValue() <= 0) {
                                    numK2 = null;
                                }
                                if (numK2 == null || (listW0 = CollectionsKt.w0(arrayListM, numK2.intValue())) == null) {
                                    listW0 = arrayListM;
                                }
                            }
                            if (listW0.isEmpty()) {
                                list = EmptyList.f87280a;
                                z = z4;
                                str = null;
                            } else {
                                DishCollectionType dishCollectionType = Intrinsics.e(dVar.c().d(), CategoryType.CATEGORY_TYPE_RECOMMENDED.INSTANCE) ? DishCollectionType.DISH_COLLECTION_TYPE_RECOMMENDED.INSTANCE : DishCollectionType.DISH_COLLECTION_TYPE_INVALID.INSTANCE;
                                in.swiggy.android.tejas.feature.menu.header.model.d dVarG7 = dVar.c().g();
                                if (dVarG7 == null || (cVarA6 = dVarG7.a()) == null || (widgetId = cVarA6.d()) == null) {
                                    dVarG2 = dVar.c().g();
                                    if (dVarG2 != null || (cVarA3 = dVarG2.a()) == null || (widgetId = cVarA3.j()) == null || StringsKt.T(widgetId)) {
                                        widgetId = null;
                                    }
                                    if (widgetId == null) {
                                        widgetId = dVar.getWidgetId();
                                        if (StringsKt.T(widgetId) || widgetId.equals("null")) {
                                            widgetId = null;
                                        }
                                        if (widgetId == null) {
                                            widgetId = "-";
                                        }
                                    }
                                } else {
                                    if (StringsKt.T(widgetId)) {
                                        widgetId = null;
                                    }
                                    if (widgetId == null) {
                                        dVarG2 = dVar.c().g();
                                        if (dVarG2 != null) {
                                            widgetId = null;
                                        } else {
                                            widgetId = null;
                                        }
                                        if (widgetId == null) {
                                            widgetId = dVar.getWidgetId();
                                            if (StringsKt.T(widgetId)) {
                                                widgetId = null;
                                            } else {
                                                widgetId = null;
                                            }
                                            if (widgetId == null) {
                                                widgetId = "-";
                                            }
                                        }
                                    }
                                }
                                List list2 = listW0;
                                str = null;
                                ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                                int i9 = 0;
                                int i10 = 0;
                                for (Object obj4 : list2) {
                                    int i11 = i9 + 1;
                                    if (i9 < 0) {
                                        kotlin.collections.a0.p();
                                        throw null;
                                    }
                                    List list3 = (List) obj4;
                                    int size3 = listW0.size();
                                    GridLayout gridLayoutCopy$default = i9 == 0 ? GridLayout.copy$default(categoryStyleC2.getLayout(), 0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, ContainerStyle.copy$default(categoryStyleC2.getLayout().getContainerStyle(), Padding.copy$default(categoryStyleC2.getLayout().getContainerStyle().getContainerPadding(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (z3 || size3 != i7) ? categoryStyleC2.getLayout().getContainerStyle().getContainerPadding().getBottom() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5, null), null, null, null, null, null, null, null, null, 510, null), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16774911, null) : i9 == size3 + (-1) ? GridLayout.copy$default(categoryStyleC2.getLayout(), 0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, ContainerStyle.copy$default(categoryStyleC2.getLayout().getContainerStyle(), Padding.copy$default(categoryStyleC2.getLayout().getContainerStyle().getContainerPadding(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 7, null), null, null, null, null, null, null, null, null, 510, null), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16774911, null) : categoryStyleC2.getLayout();
                                    List list4 = list3;
                                    ArrayList arrayList5 = arrayList4;
                                    boolean z5 = z3;
                                    ArrayList arrayList6 = new ArrayList(kotlin.collections.b0.q(list4, 10));
                                    Iterator it = list4.iterator();
                                    while (true) {
                                        i3 = i10;
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        MenuItemV2Entity menuItemV2Entity2 = (MenuItemV2Entity) it.next();
                                        i10 = i3 + 1;
                                        arrayList6.add(new in.swiggy.android.tejas.commons.feature.dishfirst.a(menuItemV2Entity2.getData(), menuItemV2Entity2.getCta(), menuItemV2Entity2.getData().getRestaurant().redirectionCta, menuItemV2Entity2.getRestaurantAnalyticsData(), true, Integer.valueOf(i3), false, 7936));
                                        it = it;
                                    }
                                    WidgetType widgetType3 = categoryStyleC2.getWidgetType();
                                    in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE.getClass();
                                    boolean zC = in.swiggy.android.tejas.feature.dishfirst.c.c(list3);
                                    FavouriteItemStyle style = categoryStyleC2.getStyle();
                                    in.swiggy.android.tejas.feature.menu.header.model.d dVarG8 = dVar.c().g();
                                    String strJ3 = (dVarG8 == null || (cVarA5 = dVarG8.a()) == null) ? null : cVarA5.j();
                                    in.swiggy.android.tejas.feature.menu.header.model.d dVarG9 = dVar.c().g();
                                    String strD = (dVarG9 == null || (cVarA4 = dVarG9.a()) == null) ? null : cVarA4.d();
                                    boolean z6 = i9 == 0;
                                    Iterator it2 = arrayListM.iterator();
                                    int size4 = 0;
                                    while (it2.hasNext()) {
                                        size4 = ((List) it2.next()).size() + size4;
                                    }
                                    in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE.getClass();
                                    int i12 = i9;
                                    GridDishFirstSection gridDishFirstSection = new GridDishFirstSection(arrayList6, widgetType3, zC, "", "", style, dishCollectionType, strJ3, z6, size4, strD, in.swiggy.android.tejas.feature.dishfirst.c.a(list3), GridDishFirstSection.Source.CATEGORY);
                                    List list5 = list3;
                                    boolean z7 = z4;
                                    CategoryStyle categoryStyle = categoryStyleC2;
                                    ArrayList arrayList7 = new ArrayList(kotlin.collections.b0.q(list5, 10));
                                    Iterator it3 = list5.iterator();
                                    while (it3.hasNext()) {
                                        String str2 = ((MenuItemV2Entity) it3.next()).getData().getMenuItem().mId;
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        arrayList7.add(str2);
                                    }
                                    String strB0 = CollectionsKt.b0(arrayList7, ",", null, null, null, 62);
                                    StringBuilder sbR = androidx.activity.a.r(i12, "menu-dish-first-row:", widgetId, ":", ":");
                                    sbR.append(strB0);
                                    GridEntity gridEntity = new GridEntity(new CardGrid(null, gridLayoutCopy$default, gridDishFirstSection, sbR.toString(), null, null, false, dVar.b(), null, true, false, null, null, null, 15728, null), dVar.getWidgetId(), null, null, null, false, null, null, null, 508, null);
                                    gridEntity.setContextMetadata(dVar.getContextMetadata());
                                    arrayList5.add(gridEntity);
                                    categoryStyleC2 = categoryStyle;
                                    arrayList4 = arrayList5;
                                    z4 = z7;
                                    i10 = i3;
                                    i9 = i11;
                                    z3 = z5;
                                    i7 = 1;
                                }
                                z = z4;
                                list = arrayList4;
                            }
                        } else {
                            z = z4;
                            str = null;
                            list = EmptyList.f87280a;
                        }
                    }
                } else {
                    z = z4;
                    str = null;
                    list = EmptyList.f87280a;
                }
            }
            if (list.isEmpty()) {
                i2 = 0;
                r9 = z ? EmptyList.f87280a : str;
            } else {
                Object obj5 = this.f70799e.get();
                obj5.getClass();
                i2 = 0;
                List list6 = (List) s.h(s.m(s.f(new w((Iterable) obj5, 1), new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(14)), new j(0, list, hVar, dVar)));
                r9 = list6 == null ? str : list6;
            }
        }
        if (r9 != 0 && r9.isEmpty() && h0VarA == null) {
            return EmptyList.f87280a;
        }
        if (h0VarA != null) {
            h0Var = h0VarA;
        } else if (r9 != 0) {
            String widgetId3 = dVar.getWidgetId();
            widgetId3.getClass();
            h0Var = new h0(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.menu.category.footer.compose.kit.a("menu_category_divider_" + widgetId3 + "_" + hVar.f69877a)), null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65534);
        } else {
            h0Var = str;
        }
        in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVarC2 = dVar.c();
        String widgetId4 = dVar.getWidgetId();
        RequestContextMetadata contextMetadata3 = dVar.getContextMetadata();
        in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVarC3 = dVar.c();
        if (cVarC3.h().isEmpty()) {
            in.swiggy.android.tejas.feature.menu.header.model.d dVarG10 = cVarC3.g();
            if (dVarG10 == null || (cVarA7 = dVarG10.a()) == null) {
                i4 = i2;
            } else {
                iB = cVarA7.b();
            }
            dVarG3 = dVar.c().g();
            if (dVarG3 == null && (cVarA10 = dVarG3.a()) != null) {
                z2 = true;
                if (f(cVarA10.e())) {
                    i5 = 1;
                }
                ?? r17 = i5 ^ 1;
                dVarG4 = dVar.c().g();
                if (dVarG4 == null && (cVarA9 = dVarG4.a()) != null && f(cVarA9.e()) == z2) {
                    zE = z2;
                } else {
                    zE = e(dVar);
                }
                i6 = i2;
                SeparatorStyle separatorStyleE = dVar.e();
                CategoryStyle categoryStyleC3 = dVar.c().c();
                dVarG5 = dVar.c().g();
                if (dVarG5 != null || (cVarA8 = dVarG5.a()) == null) {
                    strJ2 = str;
                } else {
                    strJ2 = cVarA8.j();
                }
                analyticsDataB = dVar.b();
                if (analyticsDataB == null) {
                    g1Var2 = str;
                } else {
                    g1Var2 = new g1(new Ref$BooleanRef(), strJ2, this, analyticsDataB, 11);
                }
                if (h0VarA != null) {
                    r13 = z2;
                } else {
                    r13 = i6;
                }
                if (bool != null) {
                    zF = bool.booleanValue();
                } else {
                    zF = dVar.f();
                }
                return m(cVarC2, hVar, widgetId4, contextMetadata3, i4, r17, zE, separatorStyleE, categoryStyleC3, g1Var2, r9, h0Var, r13, zF);
            }
            z2 = true;
            i5 = i2;
            ?? r18 = i5 ^ 1;
            dVarG4 = dVar.c().g();
            if (dVarG4 == null) {
                zE = e(dVar);
            } else {
                zE = e(dVar);
            }
            i6 = i2;
            SeparatorStyle separatorStyleE2 = dVar.e();
            CategoryStyle categoryStyleC4 = dVar.c().c();
            dVarG5 = dVar.c().g();
            if (dVarG5 != null) {
                strJ2 = str;
            } else {
                strJ2 = str;
            }
            analyticsDataB = dVar.b();
            if (analyticsDataB == null) {
                g1Var2 = str;
            } else {
                g1Var2 = new g1(new Ref$BooleanRef(), strJ2, this, analyticsDataB, 11);
            }
            if (h0VarA != null) {
                r13 = z2;
            } else {
                r13 = i6;
            }
            if (bool != null) {
                zF = bool.booleanValue();
            } else {
                zF = dVar.f();
            }
            return m(cVarC2, hVar, widgetId4, contextMetadata3, i4, r18, zE, separatorStyleE2, categoryStyleC4, g1Var2, r9, h0Var, r13, zF);
        }
        iB = cVarC3.h().size();
        i4 = iB;
        dVarG3 = dVar.c().g();
        if (dVarG3 == null) {
            z2 = true;
            i5 = i2;
        } else {
            z2 = true;
            i5 = i2;
        }
        ?? r19 = i5 ^ 1;
        dVarG4 = dVar.c().g();
        if (dVarG4 == null) {
            zE = e(dVar);
        } else {
            zE = e(dVar);
        }
        i6 = i2;
        SeparatorStyle separatorStyleE3 = dVar.e();
        CategoryStyle categoryStyleC5 = dVar.c().c();
        dVarG5 = dVar.c().g();
        if (dVarG5 != null) {
            strJ2 = str;
        } else {
            strJ2 = str;
        }
        analyticsDataB = dVar.b();
        if (analyticsDataB == null) {
            g1Var2 = str;
        } else {
            g1Var2 = new g1(new Ref$BooleanRef(), strJ2, this, analyticsDataB, 11);
        }
        if (h0VarA != null) {
            r13 = z2;
        } else {
            r13 = i6;
        }
        if (bool != null) {
            zF = bool.booleanValue();
        } else {
            zF = dVar.f();
        }
        return m(cVarC2, hVar, widgetId4, contextMetadata3, i4, r19, zE, separatorStyleE3, categoryStyleC5, g1Var2, r9, h0Var, r13, zF);
    }

    public final boolean e(ListingCardEntity listingCardEntity) {
        boolean zB;
        if (!((in.swiggy.android.commons.utils.contextservice.b) this.f70800f).H()) {
            if (!com.facebook.appevents.j.O(this.f70802h.getValue("menu_expanded_dish_category"), false)) {
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
                    zB = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity).c().b();
                } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
                    zB = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity).b().b();
                }
                if (zB) {
                    Restaurant restaurantA = this.f70805k.a();
                    if (restaurantA != null && restaurantA.q()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean f(boolean z) {
        return z && !((in.swiggy.android.commons.utils.contextservice.b) this.f70800f).H() && StringsKt.K(((in.swiggy.android.repositories.saveablecontexts.h) this.f70803i).b("browsability_xp", "old_ui"), "new_ui", false);
    }

    public final Pair i(Dimension dimension) {
        int i2 = l.f70795a[dimension.getType().ordinal()];
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f70800f;
        if (i2 != 1) {
            return i2 != 2 ? new Pair(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(32.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a)), Float.valueOf(32.0f)) : new Pair(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(dimension.getValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a)), Float.valueOf(dimension.getValue()));
        }
        int iB = kotlin.math.c.b(dimension.getValue() * ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c());
        return new Pair(Integer.valueOf(iB), Float.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).N(iB)));
    }

    public final k j(in.swiggy.android.tejas.feature.menu.header.model.b bVar) {
        FavouriteItemStyle favouriteItemStyleD = bVar.d();
        if (favouriteItemStyleD == null) {
            return null;
        }
        Pair pairI = i(favouriteItemStyleD.getWidth());
        Pair pairI2 = i(favouriteItemStyleD.getHeight());
        return new k(((Number) pairI.f87263a).intValue(), ((Number) pairI.b).floatValue(), ((Number) pairI2.b).floatValue(), ((Number) pairI2.f87263a).intValue());
    }

    /* JADX WARN: Code duplicated, block: B:195:0x0380  */
    /* JADX WARN: Code duplicated, block: B:298:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:33:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c0  */
    public final ArrayList m(in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVar, in.swiggy.android.widget.compose.kit.h hVar, String str, RequestContextMetadata requestContextMetadata, int i2, boolean z, boolean z2, SeparatorStyle separatorStyle, CategoryStyle categoryStyle, g1 g1Var, List list, h0 h0Var, boolean z3, boolean z4) {
        SeparatorStyle separatorStyle2;
        String strH;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVarA;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVarA2;
        k0 k0Var;
        Padding padding;
        int iIntValue;
        LabelFont titleTypography;
        Integer subtitleTopPadding;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA2;
        k0 k0Var2;
        y yVar;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA3;
        HeaderDescriptionSuffix headerDescriptionSuffixI;
        List offerIds;
        Padding padding2;
        Padding padding3;
        i0 i0Var;
        e0 e0Var;
        LabelFont titleTypography2;
        String displayText;
        String displayText2;
        List offerIds2;
        k kVarJ;
        k kVarJ2;
        i0 g0Var;
        MenuItemV2Entity menuItemV2Entity;
        Iterable iterableC;
        m mVar = this;
        in.swiggy.android.widget.compose.kit.h hVar2 = hVar;
        Function1 function1 = hVar2.p;
        List<ListingCardEntity> listH = cVar.h();
        ArrayList arrayList = new ArrayList();
        for (ListingCardEntity listingCardEntity : listH) {
            if (listingCardEntity instanceof MenuItemV2Entity) {
                iterableC = z.c(listingCardEntity);
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
                List listF = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity).b().f();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listF) {
                    if (obj instanceof MenuItemV2Entity) {
                        arrayList2.add(obj);
                    }
                }
                iterableC = arrayList2;
            } else {
                iterableC = EmptyList.f87280a;
            }
            kotlin.collections.f0.u(iterableC, arrayList);
        }
        if (z3 && (menuItemV2Entity = (MenuItemV2Entity) CollectionsKt.d0(arrayList)) != null) {
            menuItemV2Entity.setLastItem(true);
        }
        ArrayList arrayList3 = new ArrayList();
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG = cVar.g();
        if (dVarG != null) {
            int i3 = hVar2.f69877a;
            String strJ = dVarG.a().j();
            if (strJ == null) {
                separatorStyle2 = separatorStyle;
                k0Var2 = null;
            } else {
                String str2 = !StringsKt.T(strJ) ? strJ : null;
                if (str2 == null) {
                    separatorStyle2 = separatorStyle;
                    k0Var2 = null;
                } else {
                    boolean zF = mVar.f(dVarG.a().e());
                    HeaderStyling headerStylingC = dVarG.a().c();
                    if (headerStylingC == null) {
                        padding2 = s;
                    } else {
                        padding2 = headerStylingC.getPadding();
                        if (padding2 == null) {
                            padding2 = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null);
                        }
                    }
                    separatorStyle2 = separatorStyle;
                    f0 f0VarR = r(separatorStyle2, u);
                    in.swiggy.android.tejas.feature.menu.header.model.b bVarK = dVarG.a().k();
                    if (bVarK == null) {
                        padding3 = padding2;
                        i0Var = null;
                    } else {
                        if (StringsKt.T(bVarK.a()) || bVarK.d() == null) {
                            bVarK = null;
                        }
                        if (bVarK == null || (kVarJ2 = mVar.j(bVarK)) == null) {
                            padding3 = padding2;
                            i0Var = null;
                        } else {
                            float f2 = kVarJ2.f70794d;
                            String strL = in.swiggy.android.commons.utils.contextservice.c.l(mVar.f70800f, kVarJ2.f70793c, kVarJ2.f70792a, bVarK.a(), null, 56);
                            CreativeType creativeTypeB = bVarK.b();
                            CreativeType creativeType = CreativeType.CREATIVE_TYPE_LOTTIE;
                            float f3 = kVarJ2.b;
                            if (creativeTypeB == creativeType) {
                                List listC = bVarK.c();
                                if (listC == null) {
                                    listC = EmptyList.f87280a;
                                }
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it = listC.iterator();
                                while (it.hasNext()) {
                                    DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) it.next();
                                    DynamicValue dynamicValue = dynamicInfoV2 != null ? dynamicInfoV2.getDynamicValue() : null;
                                    Padding padding4 = padding2;
                                    DynamicValue.Value value = dynamicValue instanceof DynamicValue.Value ? (DynamicValue.Value) dynamicValue : null;
                                    Pair pair = value == null ? null : new Pair(dynamicInfoV2.getKey(), value.getValue());
                                    if (pair != null) {
                                        arrayList4.add(pair);
                                    }
                                    it = it;
                                    padding2 = padding4;
                                }
                                padding3 = padding2;
                                g0Var = new in.swiggy.android.widget.dish.compose.kit.h0(strL, f3, f2, p0.n(arrayList4));
                            } else {
                                padding3 = padding2;
                                g0Var = new g0(strL, f3, f2);
                            }
                            i0Var = g0Var;
                        }
                    }
                    in.swiggy.android.tejas.feature.menu.header.model.b bVarH = dVarG.a().h();
                    if (bVarH == null) {
                        e0Var = null;
                    } else {
                        if (StringsKt.T(bVarH.a()) || bVarH.d() == null) {
                            bVarH = null;
                        }
                        if (bVarH == null || (kVarJ = mVar.j(bVarH)) == null) {
                            e0Var = null;
                        } else {
                            e0Var = new e0(in.swiggy.android.commons.utils.contextservice.c.l(mVar.f70800f, kVarJ.f70793c, kVarJ.f70792a, bVarH.a(), null, 56), kVarJ.b, kVarJ.f70794d);
                        }
                    }
                    HeaderDescriptionSuffix headerDescriptionSuffixI2 = dVarG.a().i();
                    if (headerDescriptionSuffixI2 == null || (displayText2 = headerDescriptionSuffixI2.getDisplayText()) == null || StringsKt.T(displayText2) || (offerIds2 = headerDescriptionSuffixI2.getOfferIds()) == null || offerIds2.isEmpty()) {
                        headerDescriptionSuffixI2 = null;
                    }
                    String strG = g(i3, "menu_category_header", dVarG.getWidgetId(), str, dVarG.a().d(), str2);
                    String str3 = str2;
                    String strS = s(str3, i2, categoryStyle);
                    String strF = dVarG.a().f();
                    String str4 = (strF == null || StringsKt.T(strF) || e0Var != null) ? null : strF;
                    String str5 = (headerDescriptionSuffixI2 == null || (displayText = headerDescriptionSuffixI2.getDisplayText()) == null || e0Var != null) ? null : displayText;
                    MenuCategoryHeaderKind menuCategoryHeaderKind = MenuCategoryHeaderKind.CATEGORY;
                    float top = padding3.getTop();
                    float bottom = padding3.getBottom();
                    Padding padding5 = padding3;
                    float left = padding5.getLeft();
                    float left2 = padding5.getLeft();
                    float right = padding5.getRight();
                    float f4 = e0Var != null ? 8.0f : 2.0f;
                    if (zF) {
                        titleTypography2 = LabelFont.DlsHeader5Black;
                    } else {
                        HeaderStyling headerStylingC2 = dVarG.a().c();
                        titleTypography2 = headerStylingC2 != null ? headerStylingC2.getTitleTypography() : null;
                    }
                    TextStyleV2 textStyleV2P = p(titleTypography2, LabelFont.DlsSubHeader1Bold);
                    HeaderStyling headerStylingC3 = dVarG.a().c();
                    TextColor textColorC = in.swiggy.android.dlsutils.e.c(headerStylingC3 != null ? headerStylingC3.getTitleColor() : null, "text_color_highest_emphasis");
                    HeaderStyling headerStylingC4 = dVarG.a().c();
                    TextStyleV2 textStyleV2P2 = p(headerStylingC4 != null ? headerStylingC4.getSubtitleTypography() : null, LabelFont.DlsBody2Medium);
                    String strG2 = dVarG.a().g();
                    if (strG2 == null) {
                        HeaderStyling headerStylingC5 = dVarG.a().c();
                        strG2 = headerStylingC5 != null ? headerStylingC5.getSubtitleColor() : null;
                    }
                    TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(strG2, "text_color_low_emphasis");
                    WidgetType widgetType = categoryStyle != null ? categoryStyle.getWidgetType() : null;
                    WidgetType widgetType2 = WidgetType.WIDGET_TYPE_DISH_FIRST_REVAMPED_V2;
                    float f5 = widgetType == widgetType2 ? 12.0f : 16.0f;
                    IconColor iconColor = (categoryStyle != null ? categoryStyle.getWidgetType() : null) == widgetType2 ? IconColor.TEXT_COLOR_HIGH_EMPHASIS : IconColor.TEXT_COLOR_LOW_EMPHASIS;
                    String strD = dVarG.a().d();
                    k0Var2 = new k0(strG, new j0(strS, str4, str5, menuCategoryHeaderKind, top, bottom, left, left2, right, f4, z4, z, z, z2, textStyleV2P, textColorC, textStyleV2P2, textColorC2, f5, iconColor, f0VarR, i0Var, e0Var, str3, i2, (strD == null || StringsKt.T(strD)) ? null : strD, z4 ? f0VarR.f70888a : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                }
            }
            if (k0Var2 != null) {
                Set setB = x0.b(str);
                in.swiggy.android.tejas.feature.menu.header.model.d dVarG2 = cVar.g();
                if (dVarG2 == null || (cVarA3 = dVarG2.a()) == null || (headerDescriptionSuffixI = cVarA3.i()) == null) {
                    yVar = null;
                } else {
                    String displayText3 = headerDescriptionSuffixI.getDisplayText();
                    if (displayText3 == null || StringsKt.T(displayText3) || (offerIds = headerDescriptionSuffixI.getOfferIds()) == null || offerIds.isEmpty()) {
                        headerDescriptionSuffixI = null;
                    }
                    if (headerDescriptionSuffixI == null) {
                        yVar = null;
                    } else {
                        List offerIds3 = headerDescriptionSuffixI.getOfferIds();
                        if (offerIds3 == null) {
                            offerIds3 = EmptyList.f87280a;
                        }
                        yVar = new y(22, function1, offerIds3, mVar);
                    }
                }
                arrayList3.add(o(k0Var2, function1, setB, yVar, g1Var));
            }
        } else {
            separatorStyle2 = separatorStyle;
        }
        if (list != null) {
            arrayList3.addAll(list);
            if (h0Var != null) {
                arrayList3.add(h0Var);
                return arrayList3;
            }
        } else {
            List listH2 = cVar.h();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : listH2) {
                if (obj2 instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
                    arrayList5.add(obj2);
                }
            }
            in.swiggy.android.tejas.feature.menu.nestedCategory.model.e eVar = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) CollectionsKt.d0(arrayList5);
            int i4 = 0;
            int i5 = 0;
            for (Object obj3 : cVar.h()) {
                int i6 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                ListingCardEntity listingCardEntity2 = (ListingCardEntity) obj3;
                if (listingCardEntity2 instanceof MenuItemV2Entity) {
                    MenuItemV2Entity menuItemV2Entity2 = (MenuItemV2Entity) listingCardEntity2;
                    in.swiggy.android.tejas.feature.menu.header.model.d dVarG3 = cVar.g();
                    arrayList3.add(mVar.q(menuItemV2Entity2, cVar, requestContextMetadata, null, null, (dVarG3 == null || (cVarA2 = dVarG3.a()) == null) ? null : cVarA2.j(), null, i5, hVar2, separatorStyle2));
                    i5++;
                } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
                    in.swiggy.android.tejas.feature.menu.nestedCategory.model.e eVar2 = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity2;
                    in.swiggy.android.tejas.feature.menu.nestedCategory.model.c cVarE = eVar2.b().e();
                    if (cVarE != null) {
                        int i7 = hVar2.f69877a + i4;
                        boolean z5 = listingCardEntity2 == eVar;
                        String strF2 = cVarE.a().f();
                        if (strF2 == null) {
                            k0Var = null;
                        } else {
                            String str6 = !StringsKt.T(strF2) ? strF2 : null;
                            if (str6 == null) {
                                k0Var = null;
                            } else {
                                boolean zF2 = mVar.f(cVarE.a().d());
                                HeaderStyling headerStylingA = cVarE.a().a();
                                if (headerStylingA == null) {
                                    padding = t;
                                } else {
                                    padding = headerStylingA.getPadding();
                                    if (padding == null) {
                                        padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null);
                                    }
                                }
                                if (eVar2.b().f().isEmpty()) {
                                    Integer numB = cVarE.a().b();
                                    iIntValue = numB != null ? numB.intValue() : 0;
                                } else {
                                    iIntValue = eVar2.b().f().size();
                                }
                                String str7 = str6;
                                String strG3 = g(i7, "menu_subcategory_header", cVarE.getWidgetId(), eVar2.getWidgetId(), cVarE.a().c(), str7);
                                String strS2 = s(str7, iIntValue, null);
                                String strE = cVarE.a().e();
                                String str8 = (strE == null || StringsKt.T(strE)) ? null : strE;
                                MenuCategoryHeaderKind menuCategoryHeaderKind2 = MenuCategoryHeaderKind.SUBCATEGORY;
                                float top2 = padding.getTop();
                                float bottom2 = padding.getBottom();
                                float left3 = padding.getLeft();
                                float left4 = padding.getLeft();
                                float right2 = padding.getRight();
                                HeaderStyling headerStylingA2 = cVarE.a().a();
                                float fIntValue = (headerStylingA2 == null || (subtitleTopPadding = headerStylingA2.getSubtitleTopPadding()) == null) ? 4.0f : subtitleTopPadding.intValue();
                                boolean z6 = (zF2 || z5) ? false : true;
                                boolean z7 = !zF2;
                                boolean zE = zF2 ? true : mVar.e(eVar2);
                                if (zF2) {
                                    titleTypography = LabelFont.DlsHeader5Black;
                                } else {
                                    HeaderStyling headerStylingA3 = cVarE.a().a();
                                    titleTypography = headerStylingA3 != null ? headerStylingA3.getTitleTypography() : null;
                                }
                                TextStyleV2 textStyleV2P3 = p(titleTypography, LabelFont.DlsBody1Medium);
                                HeaderStyling headerStylingA4 = cVarE.a().a();
                                TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(headerStylingA4 != null ? headerStylingA4.getTitleColor() : null, "text_color_med_emphasis");
                                HeaderStyling headerStylingA5 = cVarE.a().a();
                                TextStyleV2 textStyleV2P4 = p(headerStylingA5 != null ? headerStylingA5.getSubtitleTypography() : null, LabelFont.DlsBody2Medium);
                                HeaderStyling headerStylingA6 = cVarE.a().a();
                                TextColor textColorC4 = in.swiggy.android.dlsutils.e.c(headerStylingA6 != null ? headerStylingA6.getSubtitleColor() : null, "text_color_low_emphasis");
                                f0 f0VarR2 = r(eVar2.c(), v);
                                String strC = cVarE.a().c();
                                k0Var = new k0(strG3, new j0(strS2, str8, null, menuCategoryHeaderKind2, top2, bottom2, left3, left4, right2, fIntValue, false, z6, z7, zE, textStyleV2P3, textColorC3, textStyleV2P4, textColorC4, 16.0f, IconColor.TEXT_COLOR_LOW_EMPHASIS, f0VarR2, null, null, str7, iIntValue, (strC == null || StringsKt.T(strC)) ? null : strC, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                            }
                        }
                        if (k0Var != null) {
                            arrayList3.add(o(k0Var, function1, x0.b(eVar2.getWidgetId()), null, null));
                        }
                    }
                    AnalyticsData analyticsData = eVar2.getAnalyticsData();
                    if (analyticsData == null || (strH = analyticsData.getContext()) == null) {
                        in.swiggy.android.tejas.feature.menu.header.model.d dVarG4 = cVar.g();
                        strH = h((dVarG4 == null || (cVarA = dVarG4.a()) == null) ? null : cVarA.j(), null, null);
                    }
                    String str9 = strH;
                    List listF2 = eVar2.b().f();
                    ArrayList<MenuItemV2Entity> arrayList6 = new ArrayList();
                    for (Object obj4 : listF2) {
                        if (obj4 instanceof MenuItemV2Entity) {
                            arrayList6.add(obj4);
                        }
                    }
                    for (MenuItemV2Entity menuItemV2Entity3 : arrayList6) {
                        RequestContextMetadata contextMetadata = eVar2.getContextMetadata();
                        in.swiggy.android.tejas.feature.menu.nestedCategory.model.c cVarE2 = eVar2.b().e();
                        String strC2 = (cVarE2 == null || (bVarA2 = cVarE2.a()) == null) ? null : bVarA2.c();
                        in.swiggy.android.tejas.feature.menu.nestedCategory.model.c cVarE3 = eVar2.b().e();
                        arrayList3.add(mVar.q(menuItemV2Entity3, cVar, requestContextMetadata, contextMetadata, strC2, str9, (cVarE3 == null || (bVarA = cVarE3.a()) == null) ? null : bVarA.f(), i5, hVar2, separatorStyle));
                        i5++;
                        mVar = this;
                        hVar2 = hVar;
                        eVar2 = eVar2;
                    }
                }
                mVar = this;
                hVar2 = hVar;
                separatorStyle2 = separatorStyle;
                i4 = i6;
            }
            if (h0Var != null) {
                arrayList3.add(h0Var);
            }
        }
        return arrayList3;
    }

    public final h0 n(MenuItemV2Entity menuItemV2Entity, in.swiggy.android.widget.compose.kit.h hVar, String str, Set set, boolean z, SeparatorStyle separatorStyle, String str2) {
        String clickObjectName;
        String requestId;
        ThemeType themeType;
        Integer position;
        String context;
        int iIdentityHashCode = System.identityHashCode(menuItemV2Entity);
        int i2 = hVar.f69877a;
        int i3 = hVar.b;
        StringBuilder sbU = defpackage.w.u("menu_dish_", "_", iIdentityHashCode, i2, "_");
        sbU.append(i3);
        String string = sbU.toString();
        if (menuItemV2Entity.getData().getMenuItem().B() && menuItemV2Entity.getRestaurantAnalyticsData() == null) {
            String strM = defpackage.w.m(menuItemV2Entity.getData().getRestaurant().mId, "~", menuItemV2Entity.getData().getMenuItem().mId);
            String str3 = menuItemV2Entity.getData().getRestaurant().mId;
            str3.getClass();
            String strK = androidx.camera.core.impl.utils.executor.i.k("{}", "rest_id", str3);
            String str4 = menuItemV2Entity.getData().getMenuItem().mId;
            str4.getClass();
            menuItemV2Entity.setRestaurantAnalyticsData(new AnalyticsData("affordable-meals", strM, androidx.camera.core.impl.utils.executor.i.l(i2, androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.m(strK, "item_id", str4), "shown_price", String.valueOf(menuItemV2Entity.getData().getMenuItem().e())), "actual_price", String.valueOf(menuItemV2Entity.getData().getMenuItem().n())), "verticalTiles"), "impression-more-dishes", null, Integer.valueOf(i2 + 1), null, null, 192, null));
        }
        String screenName = hVar.f69878c;
        if (StringsKt.T(screenName)) {
            screenName = null;
        }
        if (screenName == null) {
            AnalyticsData analyticsData = menuItemV2Entity.getAnalyticsData();
            screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            if (screenName == null) {
                screenName = this.b;
            }
        }
        String str5 = screenName;
        AnalyticsData analyticsData2 = menuItemV2Entity.getAnalyticsData();
        String str6 = (analyticsData2 == null || (context = analyticsData2.getContext()) == null) ? str2 : context;
        AnalyticsData analyticsData3 = menuItemV2Entity.getAnalyticsData();
        int iIntValue = (analyticsData3 == null || (position = analyticsData3.getPosition()) == null) ? i3 : position.intValue();
        String str7 = menuItemV2Entity.getData().getMenuItem().mId;
        AnalyticsData analyticsData4 = menuItemV2Entity.getAnalyticsData();
        if (analyticsData4 == null || (clickObjectName = analyticsData4.getClickObjectName()) == null) {
            clickObjectName = "click-item";
        }
        String str8 = clickObjectName;
        AnalyticsData analyticsData5 = menuItemV2Entity.getAnalyticsData();
        String impressionObjectName = analyticsData5 != null ? analyticsData5.getImpressionObjectName() : null;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = menuItemV2Entity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        String widgetId = menuItemV2Entity.getWidgetId();
        AnalyticsData analyticsData6 = menuItemV2Entity.getAnalyticsData();
        Map<String, String> extraData = analyticsData6 != null ? analyticsData6.getExtraData() : null;
        aVar.getClass();
        AnalyticsData analyticsData7 = new AnalyticsData(str5, str7, str6, impressionObjectName, str8, Integer.valueOf(iIntValue), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(requestId, widgetId, extraData), 64, null);
        analyticsData7.setPosition(Integer.valueOf(i3));
        menuItemV2Entity.setAnalyticsData(analyticsData7);
        int i4 = hVar.b;
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVarA = this.f70797c.a(menuItemV2Entity.getData().getRestaurant().mId);
        Function1 function1 = hVar.p;
        this.f70806l.getClass();
        String str9 = menuItemV2Entity.getData().getRestaurant().mId;
        if (str9 == null) {
            str9 = "";
        }
        ICartService cartService = this.n.getCartService(new CartServiceProviderContext(str9, null, 2, null));
        BusinessLine businessLine = hVar.f69886k;
        List list = menuItemV2Entity.getData().getMenuItem().widgetBadges;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        List list2 = list;
        boolean z2 = hVar.f69879d;
        ThemeCategories themeCategories = hVar.r;
        BusinessLine businessLine2 = hVar.f69886k;
        themeCategories.getClass();
        businessLine2.getClass();
        if (themeCategories == ThemeCategories.THEME_GOURMET) {
            themeType = ThemeType.GOURMET_DARK;
        } else if (themeCategories == ThemeCategories.THEME_DINEOUT_DARK) {
            themeType = ThemeType.DINEOUT_DARK;
        } else if (businessLine2 == BusinessLine.Dineout) {
            themeType = z2 ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
        } else if (z2) {
            themeType = ThemeType.DARK;
        } else {
            if (z2) {
                p.j();
                return null;
            }
            themeType = ThemeType.LIGHT;
        }
        i iVar = new i(menuItemV2Entity, this.f70796a, i4, analyticsData7, aVarA, this.f70798d, this.r, str, string, function1, this.f70802h, this.f70803i, this.f70800f, this.f70805k, themeType, this.f70807m, cartService, this.o, businessLine, z, separatorStyle, list2, this.p, this.f70804j, (in.swiggy.android.dish.impl.c) this.q.orElse(null));
        DishComposeWidgetFactory$toItemSlot$1 dishComposeWidgetFactory$toItemSlot$1 = new DishComposeWidgetFactory$toItemSlot$1(1, iVar, i.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
        DishComposeWidgetFactory$toItemSlot$2 dishComposeWidgetFactory$toItemSlot$2 = new DishComposeWidgetFactory$toItemSlot$2(0, iVar, i.class, "onImpression", "onImpression()V", 0);
        String str10 = menuItemV2Entity.getData().getMenuItem().mId;
        if (str10 == null || StringsKt.T(str10)) {
            str10 = null;
        }
        return new h0(iVar.D, dishComposeWidgetFactory$toItemSlot$1, dishComposeWidgetFactory$toItemSlot$2, null, null, null, false, null, null, null, null, z.c(new b0(str10, 4, set)), null, null, null, null, 63480);
    }

    public final h0 q(MenuItemV2Entity menuItemV2Entity, in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVar, RequestContextMetadata requestContextMetadata, RequestContextMetadata requestContextMetadata2, String str, String str2, String str3, int i2, in.swiggy.android.widget.compose.kit.h hVar, SeparatorStyle separatorStyle) {
        MenuItemV2Entity menuItemV2Entity2;
        String strD;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA2;
        Restaurant data;
        RestaurantEntity restaurantEntityI = cVar.i();
        if (restaurantEntityI != null && (data = restaurantEntityI.getData()) != null) {
            menuItemV2Entity.getData().setRestaurant(data);
        }
        if (menuItemV2Entity.getContextMetadata() == null) {
            menuItemV2Entity2 = menuItemV2Entity;
            menuItemV2Entity2.setContextMetadata(requestContextMetadata2 == null ? requestContextMetadata : requestContextMetadata2);
        } else {
            menuItemV2Entity2 = menuItemV2Entity;
        }
        in.swiggy.android.widget.compose.kit.h hVarA = in.swiggy.android.widget.compose.kit.h.a(hVar, hVar.f69877a + i2, hVar.b + i2, null, false, null, null, null, null, null, null, null, null, 33554428);
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG = cVar.g();
        String str4 = null;
        String strJ = (dVarG == null || (cVarA2 = dVarG.a()) == null) ? null : cVarA2.j();
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG2 = cVar.g();
        if (dVarG2 == null || (cVarA = dVarG2.a()) == null || (strD = cVarA.d()) == null || StringsKt.T(strD)) {
            strD = null;
        }
        if (str != null && !StringsKt.T(str)) {
            str4 = str;
        }
        return n(menuItemV2Entity2, hVarA, strJ, y0.f(strD, str4), i2 == 0, separatorStyle, h(str2, str3, menuItemV2Entity2.getData()));
    }
}
