package in.swiggy.android.widget.menu.combo.item.compose.factory;

import android.content.SharedPreferences;
import androidx.camera.core.impl.utils.executor.i;
import com.facebook.appevents.j;
import com.google.common.collect.ImmutableSet;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Style;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.x0;
import kotlin.collections.y0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f74966a;
    public final ICartServiceProvider b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f74968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f74969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f74970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f74971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h1 f74972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SharedPreferences f74973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f74974j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set f74975k;

    public g(k kVar, ICartServiceProvider iCartServiceProvider, in.swiggy.android.analytics.interfaces.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.commons.utils.a aVar3, in.swiggy.android.commons.utils.contextservice.c cVar, h1 h1Var, SharedPreferences sharedPreferences, io.reactivex.internal.disposables.a aVar4, ImmutableSet immutableSet) {
        kVar.getClass();
        iCartServiceProvider.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        aVar2.getClass();
        aVar3.getClass();
        cVar.getClass();
        h1Var.getClass();
        sharedPreferences.getClass();
        aVar4.getClass();
        immutableSet.getClass();
        this.f74966a = kVar;
        this.b = iCartServiceProvider;
        this.f74967c = aVar;
        this.f74968d = iFeatureFlags;
        this.f74969e = aVar2;
        this.f74970f = aVar3;
        this.f74971g = cVar;
        this.f74972h = h1Var;
        this.f74973i = sharedPreferences;
        this.f74974j = aVar4;
        this.f74975k = immutableSet;
    }

    public static Padding e(HeaderStyling headerStyling) {
        if (headerStyling == null) {
            return new Padding(16.0f, 16.0f, 16.0f, 16.0f);
        }
        Padding padding = headerStyling.getPadding();
        return padding == null ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null) : padding;
    }

    public static String f(String str) {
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

    public static in.swiggy.android.widget.menu.combo.item.compose.kit.c h(SeparatorStyle separatorStyle) {
        if (separatorStyle == null) {
            return new in.swiggy.android.widget.menu.combo.item.compose.kit.c(255);
        }
        float height = separatorStyle.getHeight();
        float left = separatorStyle.getPadding().getLeft();
        float top = separatorStyle.getPadding().getTop();
        float right = separatorStyle.getPadding().getRight();
        float bottom = separatorStyle.getPadding().getBottom();
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(separatorStyle.getColor(), "text_color_low_emphasis");
        String color = separatorStyle.getColor();
        if (!x.x(color, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
            color = null;
        }
        return new in.swiggy.android.widget.menu.combo.item.compose.kit.c(height, left, top, right, bottom, textColorC, color, separatorStyle.getStyle() == Style.DASHED);
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.menu.virtualcombos.model.a.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.menu.virtualcombos.model.a aVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a ? (in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) listingCardEntity : null;
        if (aVar == null) {
            return null;
        }
        return g(aVar, hVar);
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final List d(ListingCardEntity listingCardEntity, h hVar) {
        String clickObjectName;
        String requestId;
        Restaurant restaurant;
        Integer position;
        Restaurant restaurant2;
        h hVar2 = hVar;
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.menu.virtualcombos.model.a aVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a ? (in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) listingCardEntity : null;
        if (aVar == null) {
            return a0.k(c(listingCardEntity, hVar));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(g(aVar, hVar2));
        String scrollIdentifier = aVar.e().getScrollIdentifier();
        String str = (scrollIdentifier == null || StringsKt.T(scrollIdentifier)) ? null : scrollIdentifier;
        List listD = aVar.d();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listD) {
            if (obj instanceof MenuComboEntity) {
                arrayList2.add(obj);
            }
        }
        int i2 = 0;
        for (Object obj2 : arrayList2) {
            in.swiggy.android.tejas.feature.menu.virtualcombos.model.a aVar2 = aVar;
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            MenuComboEntity menuComboEntity = (MenuComboEntity) obj2;
            int i4 = i2;
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = arrayList;
            h hVarA = h.a(hVar, hVar2.f69877a + i2 + 1, i3, null, false, null, null, null, null, null, null, null, null, 33554428);
            in.swiggy.android.widget.menu.combo.item.compose.kit.c cVarH = i4 == arrayList3.size() + (-1) ? h(aVar2.f()) : new in.swiggy.android.widget.menu.combo.item.compose.kit.c(244);
            String screenName = hVarA.f69878c;
            int i5 = hVarA.b;
            if (StringsKt.T(screenName)) {
                screenName = null;
            }
            if (screenName == null) {
                AnalyticsData analyticsData = menuComboEntity.getAnalyticsData();
                if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null || StringsKt.T(screenName)) {
                    screenName = null;
                }
                if (screenName == null) {
                    screenName = "menu";
                }
            }
            String str2 = screenName;
            String section = menuComboEntity.getSection();
            section.getClass();
            String strK = i.k("{}", "section", section);
            ListingMenuItem listingMenuItem = (ListingMenuItem) CollectionsKt.firstOrNull(menuComboEntity.getData().getItems());
            String str3 = (listingMenuItem == null || (restaurant2 = listingMenuItem.getRestaurant()) == null) ? null : restaurant2.mId;
            if (str3 == null) {
                str3 = "";
            }
            String strM = i.m(strK, "restaurantid", str3);
            AnalyticsData analyticsData2 = menuComboEntity.getAnalyticsData();
            int iIntValue = (analyticsData2 == null || (position = analyticsData2.getPosition()) == null) ? i5 : position.intValue();
            in.swiggy.android.commons.utils.gson.c cVarT = m.t();
            List<ListingMenuItem> items = menuComboEntity.getData().getItems();
            ArrayList arrayList5 = new ArrayList(b0.q(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                arrayList5.add(((ListingMenuItem) it.next()).getMenuItem().mId);
            }
            String strC = cVarT.c(arrayList5);
            AnalyticsData analyticsData3 = menuComboEntity.getAnalyticsData();
            if (analyticsData3 == null || (clickObjectName = analyticsData3.getClickObjectName()) == null) {
                clickObjectName = "click-item";
            }
            String str4 = clickObjectName;
            AnalyticsData analyticsData4 = menuComboEntity.getAnalyticsData();
            String impressionObjectName = analyticsData4 != null ? analyticsData4.getImpressionObjectName() : null;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = menuComboEntity.getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "null";
            }
            AnalyticsData analyticsData5 = menuComboEntity.getAnalyticsData();
            Map<String, String> extraData = analyticsData5 != null ? analyticsData5.getExtraData() : null;
            aVar3.getClass();
            AnalyticsData analyticsData6 = new AnalyticsData(str2, strC, strM, impressionObjectName, str4, Integer.valueOf(iIntValue), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(requestId, "null", extraData), 64, null);
            analyticsData6.setPosition(Integer.valueOf(i5));
            menuComboEntity.setAnalyticsData(analyticsData6);
            int i6 = hVarA.b;
            Function1 function1 = hVarA.p;
            ListingMenuItem listingMenuItem2 = (ListingMenuItem) CollectionsKt.firstOrNull(menuComboEntity.getData().getItems());
            String str5 = (listingMenuItem2 == null || (restaurant = listingMenuItem2.getRestaurant()) == null) ? null : restaurant.mId;
            if (str5 == null) {
                str5 = "";
            }
            d dVar = new d(menuComboEntity, analyticsData6, i6, this.f74966a, function1, this.b.getCartService(new CartServiceProviderContext(str5, null, 2, null)), this.f74967c, this.f74968d, this.f74969e, this.f74970f, this.f74971g, this.f74973i, this.f74974j, this.f74975k, cVarH);
            MenuCombosHeaderComposeWidgetFactory$toItemSlot$1 menuCombosHeaderComposeWidgetFactory$toItemSlot$1 = new MenuCombosHeaderComposeWidgetFactory$toItemSlot$1(1, dVar, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
            MenuCombosHeaderComposeWidgetFactory$toItemSlot$2 menuCombosHeaderComposeWidgetFactory$toItemSlot$2 = new MenuCombosHeaderComposeWidgetFactory$toItemSlot$2(0, dVar, d.class, "onImpression", "onImpression()V", 0);
            String id = menuComboEntity.getData().getId();
            if (StringsKt.T(id)) {
                id = null;
            }
            arrayList = arrayList4;
            arrayList.add(new h0(dVar.r, menuCombosHeaderComposeWidgetFactory$toItemSlot$1, menuCombosHeaderComposeWidgetFactory$toItemSlot$2, null, null, null, false, null, null, null, null, z.c(new in.swiggy.android.widget.compose.kit.b0(id, 4, y0.e(str))), null, null, null, null, 63480));
            hVar2 = hVar;
            i2 = i3;
            aVar = aVar2;
            arrayList2 = arrayList3;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [in.swiggy.android.commonsui.view.fonts.DlsFont, in.swiggy.android.commonsui.view.fonts.DlsFontV2] */
    /* JADX WARN: Type inference failed for: r2v25 */
    public final h0 g(in.swiggy.android.tejas.feature.menu.virtualcombos.model.a aVar, h hVar) {
        Restaurant restaurantA;
        ?? r2;
        String strC;
        MenuComboItem data;
        List<ListingMenuItem> items;
        int size = !aVar.d().isEmpty() ? aVar.d().size() : aVar.c();
        String screenName = hVar.f69878c;
        int i2 = hVar.f69877a;
        if (StringsKt.T(screenName)) {
            screenName = null;
        }
        if (screenName == null) {
            AnalyticsData analyticsData = aVar.getAnalyticsData();
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null || StringsKt.T(screenName)) {
                screenName = null;
            }
            if (screenName == null) {
                screenName = "menu";
            }
        }
        String str = screenName;
        h1 h1Var = this.f74972h;
        Restaurant restaurantA2 = h1Var.a();
        String str2 = restaurantA2 != null ? restaurantA2.mId : null;
        List<ListingCardEntity> listD = aVar.d();
        ArrayList arrayList = new ArrayList();
        for (ListingCardEntity listingCardEntity : listD) {
            MenuComboEntity menuComboEntity = listingCardEntity instanceof MenuComboEntity ? (MenuComboEntity) listingCardEntity : null;
            if (menuComboEntity == null || (data = menuComboEntity.getData()) == null || (items = data.getItems()) == null) {
                strC = null;
            } else {
                List<ListingMenuItem> list = items;
                ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((ListingMenuItem) it.next()).getMenuItem().mId);
                }
                in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                cVarT.getClass();
                strC = cVarT.c(arrayList2);
            }
            if (strC != null) {
                arrayList.add(strC);
            }
        }
        AnalyticsData analyticsData2 = new AnalyticsData(str, str2, arrayList.toString(), "impression-virtual-combo", null, Integer.valueOf(i2), null, null, 208, null);
        String widgetId = aVar.getWidgetId();
        String scrollIdentifier = aVar.e().getScrollIdentifier();
        String title = aVar.e().getTitle();
        if (widgetId == null || StringsKt.T(widgetId) || widgetId.equals("null")) {
            widgetId = null;
        }
        String strF = widgetId != null ? f(widgetId) : null;
        if (scrollIdentifier == null || StringsKt.T(scrollIdentifier) || scrollIdentifier.equals("null")) {
            scrollIdentifier = null;
        }
        String strF2 = scrollIdentifier != null ? f(scrollIdentifier) : null;
        String strF3 = f(title);
        if (StringsKt.T(strF3)) {
            strF3 = null;
        }
        String strB0 = CollectionsKt.b0(kotlin.collections.x.v(new String[]{"menu_combo_header", strF, strF2, strF3, String.valueOf(i2)}), "_", null, null, null, 62);
        String title2 = aVar.e().getTitle();
        if (size > 0) {
            title2 = title2 + " (" + size + ")";
        }
        String subTitle = aVar.e().getSubTitle();
        if (subTitle == null || StringsKt.T(subTitle)) {
            subTitle = null;
        }
        boolean z = true;
        boolean z2 = !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.f74970f).a());
        Boolean bool = hVar.q;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        String title3 = aVar.e().getTitle();
        if (((in.swiggy.android.commons.utils.contextservice.b) this.f74971g).H() || (!j.O(this.f74968d.getValue("menu_expanded_dish_category"), false) && (!aVar.b() || (restaurantA = h1Var.a()) == null || !restaurantA.q()))) {
            z = false;
        }
        float top = e(aVar.e().getHeaderStyling()).getTop();
        float bottom = e(aVar.e().getHeaderStyling()).getBottom();
        float left = e(aVar.e().getHeaderStyling()).getLeft();
        float right = e(aVar.e().getHeaderStyling()).getRight();
        HeaderStyling headerStyling = aVar.e().getHeaderStyling();
        LabelFont titleTypography = headerStyling != null ? headerStyling.getTitleTypography() : null;
        LabelFont labelFont = aVar.e().getHeaderStyling() == null ? LabelFont.DlsHeader4 : LabelFont.DlsSubHeader1Bold;
        if (titleTypography == null) {
            titleTypography = labelFont;
        }
        LabelFont labelFont2 = titleTypography;
        DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont2, null);
        DlsFont dlsFont = DlsFont.NOT_FOUND;
        TextStyleV2 textStyleV2I0 = dlsFontZ != dlsFont ? com.facebook.appevents.c.I0(in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ)) : i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont2, null));
        HeaderStyling headerStyling2 = aVar.e().getHeaderStyling();
        TextStyleV2 textStyleV2 = textStyleV2I0;
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(headerStyling2 != null ? headerStyling2.getTitleColor() : null, "text_color_highest_emphasis");
        HeaderStyling headerStyling3 = aVar.e().getHeaderStyling();
        LabelFont subtitleTypography = headerStyling3 != null ? headerStyling3.getSubtitleTypography() : null;
        LabelFont labelFont3 = LabelFont.DlsBody2Regular;
        if (subtitleTypography == null) {
            subtitleTypography = labelFont3;
            r2 = 0;
        } else {
            r2 = 0;
        }
        DlsFont dlsFontZ2 = in.swiggy.android.instamart_widgets.di.b.Z(subtitleTypography, r2);
        TextStyleV2 textStyleV2I1 = dlsFontZ2 != dlsFont ? com.facebook.appevents.c.I0(in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ2)) : i.l0(in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, r2));
        HeaderStyling headerStyling4 = aVar.e().getHeaderStyling();
        a aVar2 = new a(new in.swiggy.android.widget.menu.combo.item.compose.kit.e(strB0, new k2(1.0f), l2.b, new in.swiggy.android.widget.menu.combo.item.compose.kit.d(title2, subTitle, z2, zBooleanValue, size, title3, z, top, bottom, left, right, textStyleV2, textColorC, textStyleV2I1, in.swiggy.android.dlsutils.e.c(headerStyling4 != null ? headerStyling4.getSubtitleColor() : r2, "text_color_med_emphasis"), IconColor.TEXT_COLOR_LOW_EMPHASIS, h(aVar.f()), null, "NEW", "Expanded", "Collapsed", "Expand", "Collapse")), hVar.p, analyticsData2, this.f74967c);
        String scrollIdentifier2 = aVar.e().getScrollIdentifier();
        String str3 = (scrollIdentifier2 == null || StringsKt.T(scrollIdentifier2)) ? null : scrollIdentifier2;
        MenuCombosHeaderComposeWidgetFactory$toHeaderItemSlot$1 menuCombosHeaderComposeWidgetFactory$toHeaderItemSlot$1 = new MenuCombosHeaderComposeWidgetFactory$toHeaderItemSlot$1(1, aVar2, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
        MenuCombosHeaderComposeWidgetFactory$toHeaderItemSlot$2 menuCombosHeaderComposeWidgetFactory$toHeaderItemSlot$2 = new MenuCombosHeaderComposeWidgetFactory$toHeaderItemSlot$2(0, aVar2, a.class, "onImpression", "onImpression()V", 0);
        ListBuilder listBuilderB = z.b();
        e0 e0Var = aVar2.f74936f;
        listBuilderB.add(new in.swiggy.android.widget.compose.kit.b0(((c2) e0Var.f87960a.getValue()).k(), 6, (Set) null));
        String widgetId2 = aVar.getWidgetId();
        if (StringsKt.T(widgetId2)) {
            widgetId2 = null;
        }
        if (widgetId2 != null) {
            listBuilderB.add(new in.swiggy.android.widget.compose.kit.b0(widgetId2, 6, (Set) null));
        }
        if (str3 != null) {
            listBuilderB.add(new in.swiggy.android.widget.compose.kit.b0((String) null, 5, x0.b(str3)));
        }
        return new h0(e0Var, menuCombosHeaderComposeWidgetFactory$toHeaderItemSlot$1, menuCombosHeaderComposeWidgetFactory$toHeaderItemSlot$2, null, null, null, false, null, null, null, null, z.a(listBuilderB), null, null, null, null, 63480);
    }
}
