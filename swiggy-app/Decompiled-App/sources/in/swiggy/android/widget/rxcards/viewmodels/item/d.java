package in.swiggy.android.widget.rxcards.viewmodels.item;

import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.f0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.IconAlignment;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonHeaderStyling;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBundle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends f implements in.swiggy.android.listingkit.interfaces.o, in.swiggy.android.widget.rxcards.kit.contracts.a, in.swiggy.android.listingkit.interfaces.j, in.swiggy.android.listingkit.interfaces.n {
    public final String A1;
    public final ObservableField A2;
    public final ObservableInt B2;
    public final boolean C1;
    public final ObservableInt C2;
    public final ObservableField D2;
    public final ObservableBoolean E2;
    public final ObservableBoolean F2;
    public final ObservableBoolean G2;
    public final ObservableField H2;
    public final ObservableField I2;
    public final ObservableField J2;
    public final ObservableField K2;
    public final ObservableField L2;
    public final String M2;
    public final String N2;
    public final ObservableBoolean O2;
    public final ObservableField P2;
    public final ObservableField Q2;
    public final int R2;
    public final in.swiggy.android.dls.c S2;
    public final WidgetTheme T1;
    public final Lazy T2;
    public final in.swiggy.android.widget.grid.rxcards.dependencies.a U1;
    public final Lazy U2;
    public final in.swiggy.android.apputils.configurablerating.b V1;
    public final Lazy V2;
    public final in.swiggy.android.repositories.interfaces.a W1;
    public final b W2;
    public final in.swiggy.android.listingkit.interfaces.k X1;
    public Function0 X2;
    public final in.swiggy.android.widget.restaurant.commons.services.i Y1;
    public final io.reactivex.internal.disposables.a Z1;
    public final in.swiggy.android.commonsui.view.fonts.d a2;
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.j b2;
    public final c0 c2;
    public final in.swiggy.android.mxn.feature.floatingwidget.view.a d2;
    public final RestaurantEntity e1;
    public final in.swiggy.android.apputils.usecase.d e2;
    public final in.swiggy.android.commons.utils.a f2;
    public final IFeatureFlags g1;
    public float g2;
    public final ObservableFloat h2;
    public final ObservableBoolean i2;
    public float j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final int n2;
    public final int o2;
    public final in.swiggy.android.commonsui.utils.dls.i p1;
    public final Lazy p2;
    public final Lazy q2;
    public final Lazy r2;
    public final IconColor s2;
    public final Lazy t2;
    public final Lazy u2;
    public final Lazy v2;
    public final Lazy w2;
    public final in.swiggy.android.commonsui.utils.dls.j x1;
    public final ObservableField x2;
    public final String y1;
    public final ObservableInt y2;
    public final ObservableBoolean z2;

    /* JADX WARN: Code duplicated, block: B:15:0x010c  */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v16, types: [in.swiggy.android.widget.rxcards.viewmodels.item.b] */
    public d(RestaurantEntity restaurantEntity, Integer num, Integer num2, LayoutAlignment layoutAlignment, WidgetType widgetType, String str, int i2, in.swiggy.android.commons.utils.contextservice.c cVar, final in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, IFeatureFlags iFeatureFlags, String str2, boolean z, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, String str3, String str4, boolean z2, WidgetTheme widgetTheme, kotlin.jvm.functions.c cVar2, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2) {
        IconColor iconColor;
        ThemeInfo defaultMode;
        restaurantEntity.getClass();
        str.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        str2.getClass();
        iVar.getClass();
        jVar.getClass();
        str4.getClass();
        aVar2.getClass();
        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
        ThemeType themeType = null;
        super(restaurantEntity, num, num2, layoutAlignment, widgetType, str, i2, cVar, kVar, aVar, str2, cVar2, z, bVar2, contextMetadata != null ? contextMetadata.getRequestId() : null, str);
        this.e1 = restaurantEntity;
        this.g1 = iFeatureFlags;
        this.p1 = iVar;
        this.x1 = jVar;
        this.y1 = str3;
        this.A1 = str4;
        this.C1 = z2;
        this.T1 = widgetTheme;
        this.U1 = aVar2;
        this.V1 = aVar2.f72936k;
        this.W1 = aVar2.s;
        this.X1 = aVar2.f72932g;
        this.Y1 = aVar2.t;
        this.Z1 = aVar2.u;
        this.a2 = aVar2.v;
        this.b2 = aVar2.w;
        this.c2 = aVar2.r;
        this.d2 = aVar2.y;
        this.e2 = aVar2.p;
        this.f2 = aVar2.q;
        this.h2 = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        final int i3 = 0;
        this.i2 = new ObservableBoolean(false);
        this.j2 = 1.0f;
        this.n2 = num.intValue();
        this.o2 = num2.intValue();
        this.p2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                in.swiggy.android.mvvm.services.k kVar2 = kVar;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        int lineCount = 1;
                        if (!dVar.C1) {
                            String str5 = dVar.e1.getData().mName;
                            float fN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                            int i5 = dVar.n2;
                            Typeface typefaceA = dVar.a2.a(Font.DLSGilroyBold);
                            typefaceA.getClass();
                            if (i5 > 0) {
                                TextPaint textPaint = new TextPaint();
                                textPaint.setAntiAlias(true);
                                textPaint.setTextSize(fN);
                                textPaint.setTypeface(typefaceA);
                                textPaint.setLetterSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                lineCount = new StaticLayout(str5, textPaint, i5, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
                            }
                        }
                        return Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) * Math.min(lineCount, 2));
                    case 1:
                        return Integer.valueOf(((Number) dVar.v2.getF87262a()).intValue() + ((Number) dVar.u2.getF87262a()).intValue() + ((Number) dVar.t2.getF87262a()).intValue() + kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) + ((Number) dVar.p2.getF87262a()).intValue() + dVar.o2);
                    case 2:
                        String strC = dVar.e1.getData().c();
                        strC.getClass();
                        return Integer.valueOf(strC.length() > 0 ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) : 0);
                    case 3:
                        return Integer.valueOf(((Boolean) dVar.U2.getF87262a()).booleanValue() ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_10dp) : kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    default:
                        return Integer.valueOf(dVar.i1() ? kVar2.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_22dp) + kVar2.n(in.swiggy.android.dls.h.spacing_x_small) : 0);
                }
            }
        });
        final int i4 = 5;
        this.q2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws JSONException {
                ThemeInfo defaultMode2;
                int i5 = i4;
                Enum themeType2 = null;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        return new in.swiggy.android.dls.a(String.valueOf(dVar.P2.b), String.valueOf(dVar.Q2.b));
                    case 1:
                        return String.valueOf(dVar.P2.b);
                    case 2:
                        return Boolean.valueOf(com.facebook.appevents.j.O(dVar.b2.v(), false));
                    case 3:
                        return dVar.k1();
                    case 4:
                        kotlin.jvm.functions.c cVar3 = dVar.n;
                        RestaurantEntity restaurantEntity2 = dVar.e1;
                        RestaurantEntity restaurantEntity3 = dVar.x;
                        LinkedHashMap linkedHashMapS = p0.s(dVar.Q0());
                        if (((in.swiggy.android.dependencyconfig.d) dVar.f2).a() == AppType.Toing) {
                            in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMapS, restaurantEntity2.getData().priceComparisonComms);
                        }
                        in.swiggy.android.listingkit.interfaces.c.d0(dVar, defpackage.w.m(dVar.y, "-->", dVar.y1), restaurantEntity3.getData().a(), linkedHashMapS, 4);
                        dVar.Z0(linkedHashMapS);
                        CTA cta = restaurantEntity3.getCta();
                        Object obj = restaurantEntity3.getData().requestContexts;
                        if (obj == null) {
                            obj = EmptyList.f87280a;
                        }
                        Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(restaurantEntity3.getData().isPromoted));
                        RestaurantBundle.Companion companion = RestaurantBundle.INSTANCE;
                        Restaurant data = restaurantEntity3.getData();
                        companion.getClass();
                        HashMap mapE = p0.e(pair, new Pair("restaurant_meta_data", RestaurantBundle.Companion.a(data)), new Pair("restaurant_request_context", obj));
                        MenuScrollConfig menuScrollConfig = restaurantEntity2.getData().menuScrollConfigItem;
                        if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll()) {
                            String scrollIdentifier = restaurantEntity2.getData().menuScrollConfigItem.getScrollIdentifier();
                            if (scrollIdentifier == null) {
                                scrollIdentifier = "";
                            }
                            mapE.put("menu_scroll_identifier_id", scrollIdentifier);
                        }
                        if (cta == null || StringsKt.T(cta.getType())) {
                            String str5 = restaurantEntity3.getData().mId;
                            cVar3.invoke("menu", str5, mapE);
                            dVar.checkForRelevanceWidgetApplicable("menu", str5);
                        } else {
                            String type = cta.getType();
                            String link = cta.getLink();
                            type.getClass();
                            cVar3.invoke(type, link, mapE);
                            dVar.checkForRelevanceWidgetApplicable(type, link);
                        }
                        return Unit.f87273a;
                    case 5:
                        RestaurantSla restaurantSla = dVar.x.getData().sla;
                        return Boolean.valueOf((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS);
                    default:
                        if (dVar.x.getData().t()) {
                            WidgetTheme widgetTheme2 = dVar.T1;
                            if (widgetTheme2 != null && (defaultMode2 = widgetTheme2.getDefaultMode()) != null) {
                                themeType2 = defaultMode2.getThemeType();
                            }
                            if (themeType2 != ThemeType.THEME_TYPE_DARK) {
                                return TextColor.COLOR_SECONDARY_ONE_BLCK;
                            }
                        }
                        return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
            }
        });
        final int i5 = 6;
        this.r2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws JSONException {
                ThemeInfo defaultMode2;
                int i6 = i5;
                Enum themeType2 = null;
                d dVar = this.b;
                switch (i6) {
                    case 0:
                        return new in.swiggy.android.dls.a(String.valueOf(dVar.P2.b), String.valueOf(dVar.Q2.b));
                    case 1:
                        return String.valueOf(dVar.P2.b);
                    case 2:
                        return Boolean.valueOf(com.facebook.appevents.j.O(dVar.b2.v(), false));
                    case 3:
                        return dVar.k1();
                    case 4:
                        kotlin.jvm.functions.c cVar3 = dVar.n;
                        RestaurantEntity restaurantEntity2 = dVar.e1;
                        RestaurantEntity restaurantEntity3 = dVar.x;
                        LinkedHashMap linkedHashMapS = p0.s(dVar.Q0());
                        if (((in.swiggy.android.dependencyconfig.d) dVar.f2).a() == AppType.Toing) {
                            in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMapS, restaurantEntity2.getData().priceComparisonComms);
                        }
                        in.swiggy.android.listingkit.interfaces.c.d0(dVar, defpackage.w.m(dVar.y, "-->", dVar.y1), restaurantEntity3.getData().a(), linkedHashMapS, 4);
                        dVar.Z0(linkedHashMapS);
                        CTA cta = restaurantEntity3.getCta();
                        Object obj = restaurantEntity3.getData().requestContexts;
                        if (obj == null) {
                            obj = EmptyList.f87280a;
                        }
                        Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(restaurantEntity3.getData().isPromoted));
                        RestaurantBundle.Companion companion = RestaurantBundle.INSTANCE;
                        Restaurant data = restaurantEntity3.getData();
                        companion.getClass();
                        HashMap mapE = p0.e(pair, new Pair("restaurant_meta_data", RestaurantBundle.Companion.a(data)), new Pair("restaurant_request_context", obj));
                        MenuScrollConfig menuScrollConfig = restaurantEntity2.getData().menuScrollConfigItem;
                        if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll()) {
                            String scrollIdentifier = restaurantEntity2.getData().menuScrollConfigItem.getScrollIdentifier();
                            if (scrollIdentifier == null) {
                                scrollIdentifier = "";
                            }
                            mapE.put("menu_scroll_identifier_id", scrollIdentifier);
                        }
                        if (cta == null || StringsKt.T(cta.getType())) {
                            String str5 = restaurantEntity3.getData().mId;
                            cVar3.invoke("menu", str5, mapE);
                            dVar.checkForRelevanceWidgetApplicable("menu", str5);
                        } else {
                            String type = cta.getType();
                            String link = cta.getLink();
                            type.getClass();
                            cVar3.invoke(type, link, mapE);
                            dVar.checkForRelevanceWidgetApplicable(type, link);
                        }
                        return Unit.f87273a;
                    case 5:
                        RestaurantSla restaurantSla = dVar.x.getData().sla;
                        return Boolean.valueOf((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS);
                    default:
                        if (dVar.x.getData().t()) {
                            WidgetTheme widgetTheme2 = dVar.T1;
                            if (widgetTheme2 != null && (defaultMode2 = widgetTheme2.getDefaultMode()) != null) {
                                themeType2 = defaultMode2.getThemeType();
                            }
                            if (themeType2 != ThemeType.THEME_TYPE_DARK) {
                                return TextColor.COLOR_SECONDARY_ONE_BLCK;
                            }
                        }
                        return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
            }
        });
        if (this.x.getData().t()) {
            if (widgetTheme != null && (defaultMode = widgetTheme.getDefaultMode()) != null) {
                themeType = defaultMode.getThemeType();
            }
            if (themeType != ThemeType.THEME_TYPE_DARK) {
                iconColor = IconColor.COLOR_SECONDARY_ONE_BLCK;
            } else {
                iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
        } else {
            iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        this.s2 = iconColor;
        final int i6 = 2;
        this.t2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                in.swiggy.android.mvvm.services.k kVar2 = kVar;
                d dVar = this.b;
                switch (i7) {
                    case 0:
                        int lineCount = 1;
                        if (!dVar.C1) {
                            String str5 = dVar.e1.getData().mName;
                            float fN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                            int i8 = dVar.n2;
                            Typeface typefaceA = dVar.a2.a(Font.DLSGilroyBold);
                            typefaceA.getClass();
                            if (i8 > 0) {
                                TextPaint textPaint = new TextPaint();
                                textPaint.setAntiAlias(true);
                                textPaint.setTextSize(fN);
                                textPaint.setTypeface(typefaceA);
                                textPaint.setLetterSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                lineCount = new StaticLayout(str5, textPaint, i8, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
                            }
                        }
                        return Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) * Math.min(lineCount, 2));
                    case 1:
                        return Integer.valueOf(((Number) dVar.v2.getF87262a()).intValue() + ((Number) dVar.u2.getF87262a()).intValue() + ((Number) dVar.t2.getF87262a()).intValue() + kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) + ((Number) dVar.p2.getF87262a()).intValue() + dVar.o2);
                    case 2:
                        String strC = dVar.e1.getData().c();
                        strC.getClass();
                        return Integer.valueOf(strC.length() > 0 ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) : 0);
                    case 3:
                        return Integer.valueOf(((Boolean) dVar.U2.getF87262a()).booleanValue() ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_10dp) : kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    default:
                        return Integer.valueOf(dVar.i1() ? kVar2.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_22dp) + kVar2.n(in.swiggy.android.dls.h.spacing_x_small) : 0);
                }
            }
        });
        final int i7 = 3;
        this.u2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                in.swiggy.android.mvvm.services.k kVar2 = kVar;
                d dVar = this.b;
                switch (i8) {
                    case 0:
                        int lineCount = 1;
                        if (!dVar.C1) {
                            String str5 = dVar.e1.getData().mName;
                            float fN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                            int i9 = dVar.n2;
                            Typeface typefaceA = dVar.a2.a(Font.DLSGilroyBold);
                            typefaceA.getClass();
                            if (i9 > 0) {
                                TextPaint textPaint = new TextPaint();
                                textPaint.setAntiAlias(true);
                                textPaint.setTextSize(fN);
                                textPaint.setTypeface(typefaceA);
                                textPaint.setLetterSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                lineCount = new StaticLayout(str5, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
                            }
                        }
                        return Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) * Math.min(lineCount, 2));
                    case 1:
                        return Integer.valueOf(((Number) dVar.v2.getF87262a()).intValue() + ((Number) dVar.u2.getF87262a()).intValue() + ((Number) dVar.t2.getF87262a()).intValue() + kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) + ((Number) dVar.p2.getF87262a()).intValue() + dVar.o2);
                    case 2:
                        String strC = dVar.e1.getData().c();
                        strC.getClass();
                        return Integer.valueOf(strC.length() > 0 ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) : 0);
                    case 3:
                        return Integer.valueOf(((Boolean) dVar.U2.getF87262a()).booleanValue() ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_10dp) : kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    default:
                        return Integer.valueOf(dVar.i1() ? kVar2.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_22dp) + kVar2.n(in.swiggy.android.dls.h.spacing_x_small) : 0);
                }
            }
        });
        final int i8 = 4;
        this.v2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                in.swiggy.android.mvvm.services.k kVar2 = kVar;
                d dVar = this.b;
                switch (i9) {
                    case 0:
                        int lineCount = 1;
                        if (!dVar.C1) {
                            String str5 = dVar.e1.getData().mName;
                            float fN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                            int i10 = dVar.n2;
                            Typeface typefaceA = dVar.a2.a(Font.DLSGilroyBold);
                            typefaceA.getClass();
                            if (i10 > 0) {
                                TextPaint textPaint = new TextPaint();
                                textPaint.setAntiAlias(true);
                                textPaint.setTextSize(fN);
                                textPaint.setTypeface(typefaceA);
                                textPaint.setLetterSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                lineCount = new StaticLayout(str5, textPaint, i10, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
                            }
                        }
                        return Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) * Math.min(lineCount, 2));
                    case 1:
                        return Integer.valueOf(((Number) dVar.v2.getF87262a()).intValue() + ((Number) dVar.u2.getF87262a()).intValue() + ((Number) dVar.t2.getF87262a()).intValue() + kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) + ((Number) dVar.p2.getF87262a()).intValue() + dVar.o2);
                    case 2:
                        String strC = dVar.e1.getData().c();
                        strC.getClass();
                        return Integer.valueOf(strC.length() > 0 ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) : 0);
                    case 3:
                        return Integer.valueOf(((Boolean) dVar.U2.getF87262a()).booleanValue() ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_10dp) : kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    default:
                        return Integer.valueOf(dVar.i1() ? kVar2.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_22dp) + kVar2.n(in.swiggy.android.dls.h.spacing_x_small) : 0);
                }
            }
        });
        final int i9 = 1;
        this.w2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10 = i9;
                in.swiggy.android.mvvm.services.k kVar2 = kVar;
                d dVar = this.b;
                switch (i10) {
                    case 0:
                        int lineCount = 1;
                        if (!dVar.C1) {
                            String str5 = dVar.e1.getData().mName;
                            float fN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                            int i11 = dVar.n2;
                            Typeface typefaceA = dVar.a2.a(Font.DLSGilroyBold);
                            typefaceA.getClass();
                            if (i11 > 0) {
                                TextPaint textPaint = new TextPaint();
                                textPaint.setAntiAlias(true);
                                textPaint.setTextSize(fN);
                                textPaint.setTypeface(typefaceA);
                                textPaint.setLetterSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                lineCount = new StaticLayout(str5, textPaint, i11, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
                            }
                        }
                        return Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) * Math.min(lineCount, 2));
                    case 1:
                        return Integer.valueOf(((Number) dVar.v2.getF87262a()).intValue() + ((Number) dVar.u2.getF87262a()).intValue() + ((Number) dVar.t2.getF87262a()).intValue() + kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) + ((Number) dVar.p2.getF87262a()).intValue() + dVar.o2);
                    case 2:
                        String strC = dVar.e1.getData().c();
                        strC.getClass();
                        return Integer.valueOf(strC.length() > 0 ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) : 0);
                    case 3:
                        return Integer.valueOf(((Boolean) dVar.U2.getF87262a()).booleanValue() ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_10dp) : kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    default:
                        return Integer.valueOf(dVar.i1() ? kVar2.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_22dp) + kVar2.n(in.swiggy.android.dls.h.spacing_x_small) : 0);
                }
            }
        });
        this.x2 = new ObservableField();
        this.y2 = new ObservableInt(0);
        this.z2 = new ObservableBoolean(false);
        this.A2 = new ObservableField();
        this.B2 = new ObservableInt(8);
        this.C2 = new ObservableInt(0);
        this.D2 = new ObservableField();
        this.E2 = new ObservableBoolean(false);
        this.F2 = new ObservableBoolean(false);
        this.G2 = new ObservableBoolean(false);
        this.H2 = new ObservableField();
        this.I2 = new ObservableField();
        this.J2 = new ObservableField();
        TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
        this.K2 = new ObservableField(textStyleV2);
        this.L2 = new ObservableField(textStyleV2);
        String str5 = restaurantEntity.getData().contentDescription;
        this.M2 = str5 == null ? defpackage.w.m(restaurantEntity.getData().mName, " ", l1()) : str5;
        String str6 = restaurantEntity.getData().actionContentDescription;
        this.N2 = str6 == null ? kVar.getString(in.swiggy.android.apputils.w.open) : str6;
        boolean z3 = this.x.getData().isFavourite;
        this.O2 = new ObservableBoolean(z3);
        this.P2 = new ObservableField("");
        this.Q2 = new ObservableField("");
        this.R2 = z2 ? 1 : 2;
        this.S2 = new in.swiggy.android.dls.c(z3, new ItemAdaptiveChicletViewModel$favoriteInfo$1(0, this, d.class, "onFavoriteIconClick", "onFavoriteIconClick()V", 0), new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws JSONException {
                ThemeInfo defaultMode2;
                int i10 = i3;
                Enum themeType2 = null;
                d dVar = this.b;
                switch (i10) {
                    case 0:
                        return new in.swiggy.android.dls.a(String.valueOf(dVar.P2.b), String.valueOf(dVar.Q2.b));
                    case 1:
                        return String.valueOf(dVar.P2.b);
                    case 2:
                        return Boolean.valueOf(com.facebook.appevents.j.O(dVar.b2.v(), false));
                    case 3:
                        return dVar.k1();
                    case 4:
                        kotlin.jvm.functions.c cVar3 = dVar.n;
                        RestaurantEntity restaurantEntity2 = dVar.e1;
                        RestaurantEntity restaurantEntity3 = dVar.x;
                        LinkedHashMap linkedHashMapS = p0.s(dVar.Q0());
                        if (((in.swiggy.android.dependencyconfig.d) dVar.f2).a() == AppType.Toing) {
                            in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMapS, restaurantEntity2.getData().priceComparisonComms);
                        }
                        in.swiggy.android.listingkit.interfaces.c.d0(dVar, defpackage.w.m(dVar.y, "-->", dVar.y1), restaurantEntity3.getData().a(), linkedHashMapS, 4);
                        dVar.Z0(linkedHashMapS);
                        CTA cta = restaurantEntity3.getCta();
                        Object obj = restaurantEntity3.getData().requestContexts;
                        if (obj == null) {
                            obj = EmptyList.f87280a;
                        }
                        Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(restaurantEntity3.getData().isPromoted));
                        RestaurantBundle.Companion companion = RestaurantBundle.INSTANCE;
                        Restaurant data = restaurantEntity3.getData();
                        companion.getClass();
                        HashMap mapE = p0.e(pair, new Pair("restaurant_meta_data", RestaurantBundle.Companion.a(data)), new Pair("restaurant_request_context", obj));
                        MenuScrollConfig menuScrollConfig = restaurantEntity2.getData().menuScrollConfigItem;
                        if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll()) {
                            String scrollIdentifier = restaurantEntity2.getData().menuScrollConfigItem.getScrollIdentifier();
                            if (scrollIdentifier == null) {
                                scrollIdentifier = "";
                            }
                            mapE.put("menu_scroll_identifier_id", scrollIdentifier);
                        }
                        if (cta == null || StringsKt.T(cta.getType())) {
                            String str7 = restaurantEntity3.getData().mId;
                            cVar3.invoke("menu", str7, mapE);
                            dVar.checkForRelevanceWidgetApplicable("menu", str7);
                        } else {
                            String type = cta.getType();
                            String link = cta.getLink();
                            type.getClass();
                            cVar3.invoke(type, link, mapE);
                            dVar.checkForRelevanceWidgetApplicable(type, link);
                        }
                        return Unit.f87273a;
                    case 5:
                        RestaurantSla restaurantSla = dVar.x.getData().sla;
                        return Boolean.valueOf((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS);
                    default:
                        if (dVar.x.getData().t()) {
                            WidgetTheme widgetTheme2 = dVar.T1;
                            if (widgetTheme2 != null && (defaultMode2 = widgetTheme2.getDefaultMode()) != null) {
                                themeType2 = defaultMode2.getThemeType();
                            }
                            if (themeType2 != ThemeType.THEME_TYPE_DARK) {
                                return TextColor.COLOR_SECONDARY_ONE_BLCK;
                            }
                        }
                        return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
            }
        }, new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws JSONException {
                ThemeInfo defaultMode2;
                int i10 = i9;
                Enum themeType2 = null;
                d dVar = this.b;
                switch (i10) {
                    case 0:
                        return new in.swiggy.android.dls.a(String.valueOf(dVar.P2.b), String.valueOf(dVar.Q2.b));
                    case 1:
                        return String.valueOf(dVar.P2.b);
                    case 2:
                        return Boolean.valueOf(com.facebook.appevents.j.O(dVar.b2.v(), false));
                    case 3:
                        return dVar.k1();
                    case 4:
                        kotlin.jvm.functions.c cVar3 = dVar.n;
                        RestaurantEntity restaurantEntity2 = dVar.e1;
                        RestaurantEntity restaurantEntity3 = dVar.x;
                        LinkedHashMap linkedHashMapS = p0.s(dVar.Q0());
                        if (((in.swiggy.android.dependencyconfig.d) dVar.f2).a() == AppType.Toing) {
                            in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMapS, restaurantEntity2.getData().priceComparisonComms);
                        }
                        in.swiggy.android.listingkit.interfaces.c.d0(dVar, defpackage.w.m(dVar.y, "-->", dVar.y1), restaurantEntity3.getData().a(), linkedHashMapS, 4);
                        dVar.Z0(linkedHashMapS);
                        CTA cta = restaurantEntity3.getCta();
                        Object obj = restaurantEntity3.getData().requestContexts;
                        if (obj == null) {
                            obj = EmptyList.f87280a;
                        }
                        Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(restaurantEntity3.getData().isPromoted));
                        RestaurantBundle.Companion companion = RestaurantBundle.INSTANCE;
                        Restaurant data = restaurantEntity3.getData();
                        companion.getClass();
                        HashMap mapE = p0.e(pair, new Pair("restaurant_meta_data", RestaurantBundle.Companion.a(data)), new Pair("restaurant_request_context", obj));
                        MenuScrollConfig menuScrollConfig = restaurantEntity2.getData().menuScrollConfigItem;
                        if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll()) {
                            String scrollIdentifier = restaurantEntity2.getData().menuScrollConfigItem.getScrollIdentifier();
                            if (scrollIdentifier == null) {
                                scrollIdentifier = "";
                            }
                            mapE.put("menu_scroll_identifier_id", scrollIdentifier);
                        }
                        if (cta == null || StringsKt.T(cta.getType())) {
                            String str7 = restaurantEntity3.getData().mId;
                            cVar3.invoke("menu", str7, mapE);
                            dVar.checkForRelevanceWidgetApplicable("menu", str7);
                        } else {
                            String type = cta.getType();
                            String link = cta.getLink();
                            type.getClass();
                            cVar3.invoke(type, link, mapE);
                            dVar.checkForRelevanceWidgetApplicable(type, link);
                        }
                        return Unit.f87273a;
                    case 5:
                        RestaurantSla restaurantSla = dVar.x.getData().sla;
                        return Boolean.valueOf((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS);
                    default:
                        if (dVar.x.getData().t()) {
                            WidgetTheme widgetTheme2 = dVar.T1;
                            if (widgetTheme2 != null && (defaultMode2 = widgetTheme2.getDefaultMode()) != null) {
                                themeType2 = defaultMode2.getThemeType();
                            }
                            if (themeType2 != ThemeType.THEME_TYPE_DARK) {
                                return TextColor.COLOR_SECONDARY_ONE_BLCK;
                            }
                        }
                        return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
            }
        });
        this.T2 = LazyKt.lazy(new r1(i6, this, aVar, kVar));
        this.U2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws JSONException {
                ThemeInfo defaultMode2;
                int i10 = i6;
                Enum themeType2 = null;
                d dVar = this.b;
                switch (i10) {
                    case 0:
                        return new in.swiggy.android.dls.a(String.valueOf(dVar.P2.b), String.valueOf(dVar.Q2.b));
                    case 1:
                        return String.valueOf(dVar.P2.b);
                    case 2:
                        return Boolean.valueOf(com.facebook.appevents.j.O(dVar.b2.v(), false));
                    case 3:
                        return dVar.k1();
                    case 4:
                        kotlin.jvm.functions.c cVar3 = dVar.n;
                        RestaurantEntity restaurantEntity2 = dVar.e1;
                        RestaurantEntity restaurantEntity3 = dVar.x;
                        LinkedHashMap linkedHashMapS = p0.s(dVar.Q0());
                        if (((in.swiggy.android.dependencyconfig.d) dVar.f2).a() == AppType.Toing) {
                            in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMapS, restaurantEntity2.getData().priceComparisonComms);
                        }
                        in.swiggy.android.listingkit.interfaces.c.d0(dVar, defpackage.w.m(dVar.y, "-->", dVar.y1), restaurantEntity3.getData().a(), linkedHashMapS, 4);
                        dVar.Z0(linkedHashMapS);
                        CTA cta = restaurantEntity3.getCta();
                        Object obj = restaurantEntity3.getData().requestContexts;
                        if (obj == null) {
                            obj = EmptyList.f87280a;
                        }
                        Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(restaurantEntity3.getData().isPromoted));
                        RestaurantBundle.Companion companion = RestaurantBundle.INSTANCE;
                        Restaurant data = restaurantEntity3.getData();
                        companion.getClass();
                        HashMap mapE = p0.e(pair, new Pair("restaurant_meta_data", RestaurantBundle.Companion.a(data)), new Pair("restaurant_request_context", obj));
                        MenuScrollConfig menuScrollConfig = restaurantEntity2.getData().menuScrollConfigItem;
                        if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll()) {
                            String scrollIdentifier = restaurantEntity2.getData().menuScrollConfigItem.getScrollIdentifier();
                            if (scrollIdentifier == null) {
                                scrollIdentifier = "";
                            }
                            mapE.put("menu_scroll_identifier_id", scrollIdentifier);
                        }
                        if (cta == null || StringsKt.T(cta.getType())) {
                            String str7 = restaurantEntity3.getData().mId;
                            cVar3.invoke("menu", str7, mapE);
                            dVar.checkForRelevanceWidgetApplicable("menu", str7);
                        } else {
                            String type = cta.getType();
                            String link = cta.getLink();
                            type.getClass();
                            cVar3.invoke(type, link, mapE);
                            dVar.checkForRelevanceWidgetApplicable(type, link);
                        }
                        return Unit.f87273a;
                    case 5:
                        RestaurantSla restaurantSla = dVar.x.getData().sla;
                        return Boolean.valueOf((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS);
                    default:
                        if (dVar.x.getData().t()) {
                            WidgetTheme widgetTheme2 = dVar.T1;
                            if (widgetTheme2 != null && (defaultMode2 = widgetTheme2.getDefaultMode()) != null) {
                                themeType2 = defaultMode2.getThemeType();
                            }
                            if (themeType2 != ThemeType.THEME_TYPE_DARK) {
                                return TextColor.COLOR_SECONDARY_ONE_BLCK;
                            }
                        }
                        return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
            }
        });
        this.V2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws JSONException {
                ThemeInfo defaultMode2;
                int i10 = i7;
                Enum themeType2 = null;
                d dVar = this.b;
                switch (i10) {
                    case 0:
                        return new in.swiggy.android.dls.a(String.valueOf(dVar.P2.b), String.valueOf(dVar.Q2.b));
                    case 1:
                        return String.valueOf(dVar.P2.b);
                    case 2:
                        return Boolean.valueOf(com.facebook.appevents.j.O(dVar.b2.v(), false));
                    case 3:
                        return dVar.k1();
                    case 4:
                        kotlin.jvm.functions.c cVar3 = dVar.n;
                        RestaurantEntity restaurantEntity2 = dVar.e1;
                        RestaurantEntity restaurantEntity3 = dVar.x;
                        LinkedHashMap linkedHashMapS = p0.s(dVar.Q0());
                        if (((in.swiggy.android.dependencyconfig.d) dVar.f2).a() == AppType.Toing) {
                            in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMapS, restaurantEntity2.getData().priceComparisonComms);
                        }
                        in.swiggy.android.listingkit.interfaces.c.d0(dVar, defpackage.w.m(dVar.y, "-->", dVar.y1), restaurantEntity3.getData().a(), linkedHashMapS, 4);
                        dVar.Z0(linkedHashMapS);
                        CTA cta = restaurantEntity3.getCta();
                        Object obj = restaurantEntity3.getData().requestContexts;
                        if (obj == null) {
                            obj = EmptyList.f87280a;
                        }
                        Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(restaurantEntity3.getData().isPromoted));
                        RestaurantBundle.Companion companion = RestaurantBundle.INSTANCE;
                        Restaurant data = restaurantEntity3.getData();
                        companion.getClass();
                        HashMap mapE = p0.e(pair, new Pair("restaurant_meta_data", RestaurantBundle.Companion.a(data)), new Pair("restaurant_request_context", obj));
                        MenuScrollConfig menuScrollConfig = restaurantEntity2.getData().menuScrollConfigItem;
                        if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll()) {
                            String scrollIdentifier = restaurantEntity2.getData().menuScrollConfigItem.getScrollIdentifier();
                            if (scrollIdentifier == null) {
                                scrollIdentifier = "";
                            }
                            mapE.put("menu_scroll_identifier_id", scrollIdentifier);
                        }
                        if (cta == null || StringsKt.T(cta.getType())) {
                            String str7 = restaurantEntity3.getData().mId;
                            cVar3.invoke("menu", str7, mapE);
                            dVar.checkForRelevanceWidgetApplicable("menu", str7);
                        } else {
                            String type = cta.getType();
                            String link = cta.getLink();
                            type.getClass();
                            cVar3.invoke(type, link, mapE);
                            dVar.checkForRelevanceWidgetApplicable(type, link);
                        }
                        return Unit.f87273a;
                    case 5:
                        RestaurantSla restaurantSla = dVar.x.getData().sla;
                        return Boolean.valueOf((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS);
                    default:
                        if (dVar.x.getData().t()) {
                            WidgetTheme widgetTheme2 = dVar.T1;
                            if (widgetTheme2 != null && (defaultMode2 = widgetTheme2.getDefaultMode()) != null) {
                                themeType2 = defaultMode2.getThemeType();
                            }
                            if (themeType2 != ThemeType.THEME_TYPE_DARK) {
                                return TextColor.COLOR_SECONDARY_ONE_BLCK;
                            }
                        }
                        return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
            }
        });
        this.W2 = new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws JSONException {
                ThemeInfo defaultMode2;
                int i10 = i8;
                Enum themeType2 = null;
                d dVar = this.b;
                switch (i10) {
                    case 0:
                        return new in.swiggy.android.dls.a(String.valueOf(dVar.P2.b), String.valueOf(dVar.Q2.b));
                    case 1:
                        return String.valueOf(dVar.P2.b);
                    case 2:
                        return Boolean.valueOf(com.facebook.appevents.j.O(dVar.b2.v(), false));
                    case 3:
                        return dVar.k1();
                    case 4:
                        kotlin.jvm.functions.c cVar3 = dVar.n;
                        RestaurantEntity restaurantEntity2 = dVar.e1;
                        RestaurantEntity restaurantEntity3 = dVar.x;
                        LinkedHashMap linkedHashMapS = p0.s(dVar.Q0());
                        if (((in.swiggy.android.dependencyconfig.d) dVar.f2).a() == AppType.Toing) {
                            in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMapS, restaurantEntity2.getData().priceComparisonComms);
                        }
                        in.swiggy.android.listingkit.interfaces.c.d0(dVar, defpackage.w.m(dVar.y, "-->", dVar.y1), restaurantEntity3.getData().a(), linkedHashMapS, 4);
                        dVar.Z0(linkedHashMapS);
                        CTA cta = restaurantEntity3.getCta();
                        Object obj = restaurantEntity3.getData().requestContexts;
                        if (obj == null) {
                            obj = EmptyList.f87280a;
                        }
                        Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(restaurantEntity3.getData().isPromoted));
                        RestaurantBundle.Companion companion = RestaurantBundle.INSTANCE;
                        Restaurant data = restaurantEntity3.getData();
                        companion.getClass();
                        HashMap mapE = p0.e(pair, new Pair("restaurant_meta_data", RestaurantBundle.Companion.a(data)), new Pair("restaurant_request_context", obj));
                        MenuScrollConfig menuScrollConfig = restaurantEntity2.getData().menuScrollConfigItem;
                        if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll()) {
                            String scrollIdentifier = restaurantEntity2.getData().menuScrollConfigItem.getScrollIdentifier();
                            if (scrollIdentifier == null) {
                                scrollIdentifier = "";
                            }
                            mapE.put("menu_scroll_identifier_id", scrollIdentifier);
                        }
                        if (cta == null || StringsKt.T(cta.getType())) {
                            String str7 = restaurantEntity3.getData().mId;
                            cVar3.invoke("menu", str7, mapE);
                            dVar.checkForRelevanceWidgetApplicable("menu", str7);
                        } else {
                            String type = cta.getType();
                            String link = cta.getLink();
                            type.getClass();
                            cVar3.invoke(type, link, mapE);
                            dVar.checkForRelevanceWidgetApplicable(type, link);
                        }
                        return Unit.f87273a;
                    case 5:
                        RestaurantSla restaurantSla = dVar.x.getData().sla;
                        return Boolean.valueOf((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS);
                    default:
                        if (dVar.x.getData().t()) {
                            WidgetTheme widgetTheme2 = dVar.T1;
                            if (widgetTheme2 != null && (defaultMode2 = widgetTheme2.getDefaultMode()) != null) {
                                themeType2 = defaultMode2.getThemeType();
                            }
                            if (themeType2 != ThemeType.THEME_TYPE_DARK) {
                                return TextColor.COLOR_SECONDARY_ONE_BLCK;
                            }
                        }
                        return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
            }
        };
        this.X2 = new in.swiggy.android.widget.restaurant.commons.i(10);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void D(in.swiggy.android.commonsui.model.e eVar) {
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.item.k, in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return "stacked_widgets";
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.item.k, in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b
    public final void I0(Map map) throws JSONException {
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : null;
        if (linkedHashMap != null) {
            Restaurant data = this.x.getData();
            data.getClass();
            String strC = in.swiggy.android.tejas.commons.utils.a.a().c(o0.b(new Pair("PH", String.valueOf(h0.T(data) || data.pocketHeroMenuPopup != null))));
            strC.getClass();
            linkedHashMap.put("category", strC);
        }
        if (linkedHashMap != null) {
            coil3.svg.internal.a.g(this.e1.getData(), linkedHashMap);
        }
        super.I0(linkedHashMap);
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.item.f, in.swiggy.android.widget.rxcards.viewmodels.item.k, in.swiggy.android.widget.rxcards.viewmodels.q
    public final int T0() {
        return this.o2;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.item.k, in.swiggy.android.widget.rxcards.viewmodels.q
    public final int V0() {
        return this.n2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.item.k
    public final Function0 a1() {
        return this.W2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.o
    public final int b() {
        return ((Number) this.w2.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        if (i1()) {
            this.z2.f(false);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        if (i1()) {
            this.z2.f(i2 > 90);
        }
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.item.f
    public final in.swiggy.android.dls.onelabel.e f1() {
        String str;
        if (!this.D) {
            return null;
        }
        SwiggyOneInfo swiggyOneInfo = this.x.getData().swiggyOneInfo;
        Integer badgeType = swiggyOneInfo != null ? swiggyOneInfo.getBadgeType() : null;
        int badgeType2 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
        if (badgeType != null && badgeType.intValue() == badgeType2) {
            str = "LITE";
        } else {
            str = (badgeType != null && badgeType.intValue() == SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType()) ? "BLACK" : "ONE";
        }
        return new in.swiggy.android.dls.onelabel.c(str);
    }

    public final boolean i1() {
        PriceComparisonComms priceComparisonComms;
        ArrayList data;
        return com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.U1.q).a()) && (priceComparisonComms = this.e1.getData().priceComparisonComms) != null && (data = priceComparisonComms.getData()) != null && (data.isEmpty() ^ true);
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        TextStyleV2 textStyleV2L0;
        LabelFont textFontName;
        DlsFontV2 dlsFontV2B0;
        String textColor;
        String text;
        super.init();
        boolean z = false;
        this.k2 = false;
        this.l2 = false;
        this.m2 = false;
        this.j2 = 1.0f;
        this.g2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        ObservableFloat observableFloat = this.h2;
        observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        observableFloat.b();
        this.X2.invoke();
        if (i1()) {
            PriceComparisonComms priceComparisonComms = this.e1.getData().priceComparisonComms;
            ObservableField observableField = this.x2;
            ObservableField observableField2 = this.A2;
            ObservableInt observableInt = this.B2;
            ObservableInt observableInt2 = this.C2;
            in.swiggy.dls.componentkit.menuitem.v vVar = null;
            if (priceComparisonComms == null || priceComparisonComms.getData().isEmpty()) {
                observableInt.f(8);
                observableField.f(null);
                observableField2.f(null);
                observableInt2.f(0);
                return;
            }
            this.U1.M.getClass();
            observableInt2.f(in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light);
            observableInt.f(0);
            observableField2.f(new in.swiggy.android.dls.imageloading.d(in.swiggy.android.commonsui.utils.dls.j.b(this.x1, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.p1, in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 26)));
            if (!priceComparisonComms.getData().isEmpty()) {
                ArrayList<PriceComparisonCommsItem> data = priceComparisonComms.getData();
                ArrayList arrayList = new ArrayList(b0.q(data, 10));
                for (PriceComparisonCommsItem priceComparisonCommsItem : data) {
                    String assetType = priceComparisonCommsItem.getAssetType();
                    String str = "";
                    if (assetType == null) {
                        assetType = "";
                    }
                    boolean zK = StringsKt.K(assetType, "LOTTIE", true);
                    PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
                    PriceComparisonHeaderStyling headerStyling = textbox != null ? textbox.getHeaderStyling() : null;
                    String assetId = priceComparisonCommsItem.getAssetId();
                    String str2 = assetId == null ? "" : assetId;
                    PriceComparisonTextBox textbox2 = priceComparisonCommsItem.getTextbox();
                    String str3 = (textbox2 == null || (text = textbox2.getText()) == null) ? "" : text;
                    int textSize = headerStyling != null ? headerStyling.getTextSize() : 14;
                    if (headerStyling != null && (textColor = headerStyling.getTextColor()) != null) {
                        str = textColor;
                    }
                    TextColor textColorC = in.swiggy.android.dlsutils.e.c(str, "text_color_high_emphasis");
                    if (headerStyling == null || (textFontName = headerStyling.getTextFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                        textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                    }
                    arrayList.add(new in.swiggy.dls.componentkit.menuitem.u(str2, zK, str3, textSize, textColorC, textStyleV2L0, headerStyling != null ? headerStyling.getMaxLines() : 1, false));
                }
                if (priceComparisonComms.getIsAnimationEnabled() && arrayList.size() >= 2) {
                    z = true;
                }
                vVar = new in.swiggy.dls.componentkit.menuitem.v(arrayList, z);
            }
            observableField.f(vVar);
            Lazy lazy = f0.f30325a;
            this.y2.f(f0.a(this.g1).f30322a);
            this.z2.f(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0171  */
    /* JADX WARN: Code duplicated, block: B:53:0x0187  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final in.swiggy.dls.componentkit.nuggets.imagechicletcard.e k1() {
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVar;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.f fVar;
        OrderabilityCommunication orderabilityCommunication;
        String text;
        OrderabilityCommunication orderabilityCommunication2;
        TextMessage subTitle;
        String text2;
        TextMessage title;
        ?? r5;
        TextMessage subTitle2;
        TextMessage title2;
        String str = this.x.getData().mImagePath;
        str.getClass();
        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(this.x1, false, Integer.valueOf(this.z.n(in.swiggy.android.commonsui.ui.g.dimen_92dp)), Integer.valueOf(this.z.n(in.swiggy.android.commonsui.ui.g.dimen_112dp)), true, false, 496);
        in.swiggy.android.commonsui.utils.dls.i iVar = this.p1;
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
        in.swiggy.dls.componentkit.nuggets.a aVar = new in.swiggy.dls.componentkit.nuggets.a(new in.swiggy.android.dls.imageloading.e(str, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.android.commons.liteListing.g.f31891a.b ? -1 : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, bucketKey$BucketKeyValue, true, 8)));
        in.swiggy.android.dls.onelabel.e eVarF1 = f1();
        RestaurantEntity restaurantEntity = this.e1;
        in.swiggy.android.widget.commons.offers.b bVar = this.G;
        RestaurantEntity restaurantEntity2 = this.x;
        Restaurant data = restaurantEntity2.getData();
        IFeatureFlags iFeatureFlags = this.g1;
        boolean z = c.f77965a[h0.M(data, g0.f(iFeatureFlags), g0.d(iFeatureFlags)).ordinal()] == 1;
        String str2 = "";
        if ((bVar.f69611h.length() > 0 || z) && restaurantEntity.getData().q() && bVar.n == HeaderTypeV2.HEADER_TYPE_V2_FINAL_PRICE) {
            String str3 = bVar.f69611h;
            String str4 = bVar.f69612i;
            cVar = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.c(str4 == null ? "" : str4, null, str3, null, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(h0.L(restaurantEntity2.getData(), false, g0.f(iFeatureFlags), g0.d(iFeatureFlags)), h0.M(restaurantEntity2.getData(), g0.f(iFeatureFlags), g0.d(iFeatureFlags)), 10), 8);
        } else {
            cVar = ((bVar.f69611h.length() <= 0 && !z) || !restaurantEntity.getData().q()) ? null : new in.swiggy.dls.componentkit.nuggets.imagechicletcard.c(bVar.f69611h, bVar.f69612i, null, null, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(h0.L(restaurantEntity2.getData(), false, g0.f(iFeatureFlags), g0.d(iFeatureFlags)), h0.M(restaurantEntity2.getData(), g0.f(iFeatureFlags), g0.d(iFeatureFlags)), 10), 12);
        }
        boolean z2 = !this.e1.getData().q();
        RestaurantEntity restaurantEntity3 = this.x;
        OrderabilityCommunication orderabilityCommunication3 = restaurantEntity3.getData().orderabilityCommunication;
        if (((orderabilityCommunication3 == null || (title2 = orderabilityCommunication3.getTitle()) == null) ? null : title2.getText()) != null) {
            orderabilityCommunication = restaurantEntity3.getData().orderabilityCommunication;
            if (orderabilityCommunication != null || (title = orderabilityCommunication.getTitle()) == null || (text = title.getText()) == null) {
                text = "";
            }
            orderabilityCommunication2 = restaurantEntity3.getData().orderabilityCommunication;
            if (orderabilityCommunication2 != null && (subTitle = orderabilityCommunication2.getSubTitle()) != null && (text2 = subTitle.getText()) != null) {
                str2 = text2;
            }
            fVar = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.f(text, str2);
        } else {
            OrderabilityCommunication orderabilityCommunication4 = restaurantEntity3.getData().orderabilityCommunication;
            if (((orderabilityCommunication4 == null || (subTitle2 = orderabilityCommunication4.getSubTitle()) == null) ? null : subTitle2.getText()) != null) {
                orderabilityCommunication = restaurantEntity3.getData().orderabilityCommunication;
                if (orderabilityCommunication != null) {
                    text = "";
                } else {
                    text = "";
                }
                orderabilityCommunication2 = restaurantEntity3.getData().orderabilityCommunication;
                if (orderabilityCommunication2 != null) {
                    str2 = text2;
                }
                fVar = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.f(text, str2);
            } else {
                fVar = null;
            }
        }
        boolean z3 = this.v;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.a aVar2 = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.a(this.C1);
        in.swiggy.android.dls.c cVar2 = this.S2;
        boolean zA = in.swiggy.android.perfmetrics.utils.b.f62146a.a(this.g1);
        XPKeys xPKeys = XPKeys.ASYNCVIEWSTUB_ENABLED;
        IFeatureFlags iFeatureFlags2 = this.g1;
        iFeatureFlags2.getClass();
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.e eVar = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.e(aVar, eVarF1, cVar, Boolean.valueOf(z2), fVar, Boolean.valueOf(z3), aVar2, cVar2, zA, p0.g(new Pair(xPKeys, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags2.getValue("enable_async_viewstub"), false))), new Pair(XPKeys.POCKET_HERO_4_XP, g0.f(this.g1) ? "true" : in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair(XPKeys.USE_OVERLAY2, String.valueOf(this.c2.b()))), !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.f2).a()), null, new a0(this, 7), 12288);
        ((in.swiggy.android.rx.favorite.usecase.c) this.T2.getF87262a()).a();
        ObservableField observableField = this.L2;
        boolean zO = com.facebook.appevents.j.O(this.b2.v(), false);
        ObservableField observableField2 = this.K2;
        if (zO) {
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
            observableField2.f(textStyleV2);
            observableField.f(textStyleV2);
        } else {
            TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
            observableField2.f(textStyleV3);
            observableField.f(textStyleV3);
        }
        ObservableBoolean observableBoolean = this.F2;
        ObservableBoolean observableBoolean2 = this.E2;
        Restaurant restaurant = this.C;
        String str5 = restaurant.mAvgRatingString;
        TextColor textColor = (TextColor) this.r2.getF87262a();
        RatingAssetBracket ratingAssetBracketA = this.V1.a(restaurant.l());
        restaurant.l();
        RatingAssetBracket ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
        ConfigurableRatingType configurableRatingType = ConfigurableRatingType.FILLED;
        textColor.getClass();
        ratingAssetBracketA.getClass();
        ratingAssetBracket.getClass();
        configurableRatingType.getClass();
        if (str5 == null || StringsKt.T(str5)) {
            r5 = 1;
            observableBoolean2.f(false);
            observableBoolean.f(false);
        } else {
            r5 = 1;
            observableBoolean2.f(true);
            observableBoolean.f(true);
            this.H2.f(str5);
            this.I2.f(textColor);
        }
        String strL1 = l1();
        this.J2.f((!this.C.sla.a() || StringsKt.T(strL1)) ? new in.swiggy.android.dls.t(strL1) : new in.swiggy.android.dls.s(strL1, this.z.f(in.swiggy.android.dls.i.dls_ic_bolt_12dp), IconAlignment.End));
        ObservableField observableField3 = this.D2;
        RestaurantEntity restaurantEntity4 = this.x;
        String strC = restaurantEntity4.getData().c();
        strC.getClass();
        int length = strC.length();
        ObservableBoolean observableBoolean3 = this.G2;
        if (length <= 0) {
            observableBoolean3.f(false);
            observableField3.f(null);
            return eVar;
        }
        observableBoolean3.f(r5);
        String strD = restaurantEntity4.getData().d(r5);
        strD.getClass();
        observableField3.f(in.swiggy.android.dodineoutwidgets.di.a.i(strD));
        return eVar;
    }

    public final String l1() {
        String strF;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Restaurant restaurant = this.C;
        String strO = restaurant.o();
        if (strO == null) {
            strO = "";
        }
        ref$ObjectRef.f87429a = strO;
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.o;
        if (bVar != null) {
            String str = restaurant.mId;
            str.getClass();
            strF = ((in.swiggy.android.discovery.datamanager.c) bVar).f(str);
        } else {
            strF = null;
        }
        if (strF != null && !StringsKt.T(strF)) {
            ref$ObjectRef.f87429a = strF;
        }
        return (String) ref$ObjectRef.f87429a;
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final ThemeType r1() {
        ThemeInfo defaultMode;
        ThemeType themeType;
        WidgetTheme widgetTheme = this.T1;
        return (widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (themeType = defaultMode.getThemeType()) == null) ? ThemeType.THEME_TYPE_LIGHT : themeType;
    }
}
