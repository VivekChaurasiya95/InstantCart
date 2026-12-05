package in.swiggy.android.widget.primary.filters.compose.factory;

import androidx.work.impl.model.p;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetBehaviour;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetSelectionBehaviour;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.PrimaryFacetTextInfoTag;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.ViewType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.g;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.c1;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.primary.filters.compose.kit.PrimaryFilterFacetBehavior;
import in.swiggy.android.widget.primary.filters.compose.kit.PrimaryFilterLoadingBehavior;
import in.swiggy.android.widget.primary.filters.compose.kit.PrimaryFilterVegModeState;
import in.swiggy.android.widget.primary.filters.compose.kit.PrimaryFilterViewType;
import in.swiggy.android.widget.primary.filters.compose.kit.k;
import in.swiggy.android.widget.primary.filters.compose.kit.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlin.text.b0;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76321a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f76322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2 f76323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0 f76324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f76325f;

    public d(String str, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, b2 b2Var, c0 c0Var, e eVar) {
        str.getClass();
        aVar.getClass();
        cVar.getClass();
        b2Var.getClass();
        c0Var.getClass();
        eVar.getClass();
        this.f76321a = str;
        this.b = aVar;
        this.f76322c = cVar;
        this.f76323d = b2Var;
        this.f76324e = c0Var;
        this.f76325f = eVar;
    }

    public static k g(Padding padding) {
        return new k(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom());
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.home.model.primaryfilter.d.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d ? (in.swiggy.android.tejas.feature.home.model.primaryfilter.d) listingCardEntity : null;
        if (dVar == null) {
            return null;
        }
        b bVar = new b(f(dVar, hVar, false, null), this.b, this.f76323d, hVar.f69881f, hVar.f69882g);
        return new h0(bVar.f76315h, new PrimaryFiltersComposeWidgetFactory$toItemSlots$1(1, bVar, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new PrimaryFiltersComposeWidgetFactory$toItemSlots$2(0, bVar, b.class, "onImpression", "onImpression()V", 0), null, new c1("primary_filters", 6), null, false, null, null, null, null, null, null, null, null, null, 65512);
    }

    public final h0 e(in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVar, h hVar, String str) {
        in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVarJ = dVar.a().j();
        String id = hVarJ != null ? hVarJ.getId() : null;
        if (id != null && !StringsKt.T(id)) {
            return null;
        }
        b bVar = new b(f(dVar, hVar, true, str), this.b, this.f76323d, hVar.f69881f, hVar.f69882g);
        return new h0(bVar.f76315h, new PrimaryFiltersComposeWidgetFactory$toSearchResultItemSlot$1(1, bVar, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new PrimaryFiltersComposeWidgetFactory$toSearchResultItemSlot$2(0, bVar, b.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, new PrimaryFiltersComposeWidgetFactory$toSearchResultItemSlot$3(0, bVar, b.class, "dispose", "dispose()V", 0), null, null, new PrimaryFiltersComposeWidgetFactory$toSearchResultItemSlot$4(1, bVar, b.class, "updateUiItem", "updateUiItem(Lin/swiggy/android/widget/compose/kit/UiItem;)V", 0), 28664);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0058  */
    /* JADX WARN: Code duplicated, block: B:239:0x050f  */
    /* JADX WARN: Code duplicated, block: B:251:0x0548  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d5  */
    public final l f(in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVar, h hVar, boolean z, String str) {
        String screenName;
        LinkedHashMap linkedHashMap;
        in.swiggy.android.widget.primary.filters.compose.kit.a aVar;
        Map<String, String> extraData;
        Integer position;
        in.swiggy.android.widget.primary.filters.compose.kit.e eVar;
        PrimaryFilterLoadingBehavior primaryFilterLoadingBehavior;
        in.swiggy.android.widget.primary.filters.compose.kit.c cVar;
        in.swiggy.android.widget.primary.filters.compose.kit.c cVar2;
        SeparatorConfig separatorConfigI;
        SeparatorStyle bottom;
        SeparatorConfig separatorConfigI2;
        SeparatorStyle top;
        ViewType viewType;
        int i2;
        String str2;
        String strF;
        int i3;
        PrimaryFilterFacetBehavior primaryFilterFacetBehavior;
        PrimaryFilterViewType primaryFilterViewType;
        in.swiggy.android.widget.primary.filters.compose.kit.d dVar2;
        in.swiggy.android.widget.primary.filters.compose.kit.b bVar;
        ThemeInfo defaultMode;
        String backgroundColor;
        d dVar3 = this;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVar4 = dVar;
        HashMap map = hVar.f69881f;
        int iIntValue = hVar.f69877a;
        if (z) {
            String str3 = hVar.f69878c;
            String strF2 = dVar4.a().f();
            Integer numValueOf = Integer.valueOf(iIntValue);
            String strValueOf = String.valueOf(iIntValue);
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            String strF3 = dVar4.a().f();
            aVar2.getClass();
            aVar = new in.swiggy.android.widget.primary.filters.compose.kit.a(str3, "impression-primary-filter", null, strF2, numValueOf, strValueOf, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(dVar4, strF3));
        } else {
            AnalyticsData analyticsData = (AnalyticsData) dVar3.f76325f.a(iIntValue, dVar4);
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = dVar3.f76321a;
            } else {
                if (StringsKt.T(screenName)) {
                    screenName = null;
                }
                if (screenName == null) {
                    screenName = dVar3.f76321a;
                }
            }
            String str4 = screenName;
            if (analyticsData != null && (position = analyticsData.getPosition()) != null) {
                iIntValue = position.intValue();
            }
            if (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String strF4 = dVar4.a().f();
                aVar3.getClass();
                linkedHashMap = new LinkedHashMap(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(dVar4, strF4));
            } else {
                linkedHashMap = new LinkedHashMap(extraData);
            }
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap2.putIfAbsent((String) entry.getKey(), (String) entry.getValue());
                }
            }
            aVar = new in.swiggy.android.widget.primary.filters.compose.kit.a(str4, "impression-primary-filter", analyticsData != null ? analyticsData.getClickObjectName() : null, dVar4.a().f(), Integer.valueOf(iIntValue), String.valueOf(iIntValue), linkedHashMap2);
        }
        ViewType viewTypeK = ((Boolean) dVar3.f76324e.f30308l.getF87262a()).booleanValue() ? ViewType.VIEW_TYPE_TABBED_UI : dVar4.a().k();
        int i4 = 1;
        int i5 = (map == null || !map.containsKey("is_gifting_page")) ? 1 : 2;
        String strF5 = dVar4.a().f();
        k kVarG = g(dVar4.a().l());
        float fG = dVar4.a().g();
        WidgetTheme widgetThemeM = dVar4.a().m();
        String str5 = (widgetThemeM == null || (defaultMode = widgetThemeM.getDefaultMode()) == null || (backgroundColor = defaultMode.getBackgroundColor()) == null || StringsKt.T(backgroundColor)) ? null : backgroundColor;
        WidgetTheme widgetThemeM2 = dVar4.a().m();
        ThemeColorMode themeColorMode = widgetThemeM2 == null ? null : widgetThemeM2.getDefaultMode().getThemeType() == ThemeType.THEME_TYPE_DARK ? ThemeColorMode.GourmetDark : ThemeColorMode.Light;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVarJ = dVar4.a().j();
        HashMap map2 = aVar.f76355g;
        if (hVarJ == null) {
            eVar = null;
        } else {
            if (StringsKt.T(hVarJ.getId())) {
                hVarJ = null;
            }
            if (hVarJ != null) {
                in.swiggy.android.tejas.feature.home.model.primaryfilter.f fVarA = dVar4.a();
                String id = hVarJ.getId();
                String title = hVarJ.getTitle();
                int i6 = c.f76318a[hVarJ.d().ordinal()];
                PrimaryFilterVegModeState primaryFilterVegModeState = i6 != 1 ? i6 != 2 ? PrimaryFilterVegModeState.None : PrimaryFilterVegModeState.Veg : PrimaryFilterVegModeState.PureVeg;
                String strF6 = fVarA.f();
                String id2 = hVarJ.getId();
                String id3 = hVarJ.getId();
                String title2 = hVarJ.getTitle();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(map2);
                linkedHashMap3.put("banner_type", "Veg Toggle");
                eVar = new in.swiggy.android.widget.primary.filters.compose.kit.e(id, title, primaryFilterVegModeState, strF6, id2, new in.swiggy.android.widget.primary.filters.compose.kit.a(aVar.f76350a, "impression-primary-filter-item", "click-primary-filter-item", id3, 0, title2, linkedHashMap3));
            } else {
                eVar = null;
            }
        }
        in.swiggy.android.tejas.feature.home.model.primaryfilter.f fVarA2 = dVar4.a();
        int iE = fVarA2.e();
        g gVarH = fVarA2.h();
        List listC = (fVarA2.c().size() <= iE || iE <= 0 || gVarH == null) ? fVarA2.c() : CollectionsKt.k0(new in.swiggy.android.tejas.feature.home.model.primaryfilter.e(gVarH.b(), gVarH.c(), gVarH.d(), FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD, FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET, gVarH.f(), gVarH.e(), gVarH.g()), CollectionsKt.w0(fVarA2.c(), iE));
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        for (Object obj : listC) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar2 = (in.swiggy.android.tejas.feature.home.model.primaryfilter.e) obj;
            if (z && eVar2.h() == null) {
                viewType = viewTypeK;
                i2 = i5;
                bVar = null;
            } else {
                in.swiggy.android.tejas.feature.home.model.primaryfilter.f fVarA3 = dVar4.a();
                MediaItem mediaItemH = eVar2.h();
                ItemStyle size = mediaItemH != null ? mediaItemH.getSize() : null;
                Dimension width = size != null ? size.getWidth() : null;
                Dimension height = size != null ? size.getHeight() : null;
                Padding paddingL = fVarA3.l();
                float fG2 = fVarA3.g();
                in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) dVar3.f76322c;
                in.swiggy.android.listingkit.utils.c cVar3 = new in.swiggy.android.listingkit.utils.c(dVar3.f76322c, width, height, paddingL, fG2, true, Integer.valueOf(com.google.android.play.core.appupdate.b.Q(600.0f, bVar2.f31949a)));
                int iQ = com.google.android.play.core.appupdate.b.Q(58.0f, bVar2.f31949a);
                int iD = cVar3.d();
                Integer numValueOf2 = Integer.valueOf(iD);
                if (iD <= 0) {
                    numValueOf2 = null;
                }
                int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : iQ;
                int iC = cVar3.c();
                Integer numValueOf3 = Integer.valueOf(iC);
                if (iC <= 0) {
                    numValueOf3 = null;
                }
                if (numValueOf3 != null) {
                    iQ = numValueOf3.intValue();
                }
                int i9 = (int) (iIntValue2 * 1.3f);
                int i10 = (int) (iQ * 1.3f);
                in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVarJ2 = fVarA3.j();
                String id4 = hVarJ2 != null ? hVarJ2.getId() : null;
                int i11 = (id4 == null || id4.length() == 0) ? i4 : 0;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(map2);
                linkedHashMap4.put("visible_on", "inline");
                in.swiggy.android.widget.primary.filters.compose.kit.a aVar4 = new in.swiggy.android.widget.primary.filters.compose.kit.a(aVar.f76350a, "impression-primary-filter-item", "click-primary-filter-item", eVar2.g(), Integer.valueOf((i11 ^ 1) + i7), eVar2.n(), linkedHashMap4);
                boolean z2 = eVar2.d() == FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD;
                float fN = bVar2.N(i9);
                if (z2) {
                    fN += 12.0f;
                }
                float f2 = fN;
                String strN = eVar2.n();
                if ((viewTypeK == ViewType.VIEW_TYPE_TABBED_UI || i5 <= 1) && strN.length() > 15) {
                    strN = b0.I(12, strN).concat("...");
                }
                String strG = eVar2.g();
                String strJ = eVar2.j();
                String strI = eVar2.i();
                String strB = eVar2.b();
                viewType = viewTypeK;
                MediaItem mediaItemH2 = eVar2.h();
                i2 = i5;
                MediaItem.ImageMediaItem imageMediaItem = mediaItemH2 instanceof MediaItem.ImageMediaItem ? (MediaItem.ImageMediaItem) mediaItemH2 : null;
                String assetId = imageMediaItem != null ? imageMediaItem.getAssetId() : null;
                String str6 = assetId == null ? "" : assetId;
                if (StringsKt.T(str6)) {
                    strF = "";
                    str2 = strF;
                } else {
                    str2 = "";
                    strF = in.swiggy.android.commons.utils.contextservice.c.f(dVar3.f76322c, i10, i9, str6, null, androidx.compose.ui.unit.a.q("id", eVar2.g()), PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                }
                boolean zE = str != 0 ? Intrinsics.e(eVar2.g(), str) : eVar2.p();
                boolean zC = eVar2.c();
                boolean zN = fVarA3.n();
                boolean z3 = zE;
                String str7 = strF;
                boolean z4 = eVar2.e() == FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET;
                int i12 = c.b[eVar2.d().ordinal()];
                String str8 = str2;
                if (i12 != 1) {
                    i3 = 2;
                    primaryFilterFacetBehavior = i12 != 2 ? PrimaryFilterFacetBehavior.Filter : PrimaryFilterFacetBehavior.NewPage;
                } else {
                    i3 = 2;
                    primaryFilterFacetBehavior = PrimaryFilterFacetBehavior.HalfCard;
                }
                PrimaryFilterFacetBehavior primaryFilterFacetBehavior2 = primaryFilterFacetBehavior;
                int i13 = c.f76319c[viewType.ordinal()];
                if (i13 == 1) {
                    primaryFilterViewType = PrimaryFilterViewType.Tabbed;
                } else if (i13 == i3) {
                    primaryFilterViewType = PrimaryFilterViewType.SquareWithTick;
                } else if (i13 == 3) {
                    primaryFilterViewType = PrimaryFilterViewType.SquareWithChecked;
                } else {
                    if (i13 != 4 && i13 != 5) {
                        p.j();
                        return null;
                    }
                    primaryFilterViewType = PrimaryFilterViewType.CircleWithTick;
                }
                float fN2 = bVar2.N(i9);
                float fN3 = bVar2.N(i10);
                String strF7 = fVarA3.f();
                String strG2 = eVar2.g();
                String string = StringsKt.u0(eVar2.p() ? androidx.camera.camera2.internal.l.o(strN, " This is a selected filter") : strN).toString();
                PrimaryFacetTextInfoTag primaryFacetTextInfoTagM = eVar2.m();
                if (primaryFacetTextInfoTagM != null) {
                    String text = primaryFacetTextInfoTagM.getText();
                    String str9 = text == null ? str8 : text;
                    dVar2 = StringsKt.T(str9) ? null : new in.swiggy.android.widget.primary.filters.compose.kit.d(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, TextStyleV2.CAPTION_NEUTRAL_BLACK, str9);
                } else {
                    dVar2 = null;
                }
                bVar = new in.swiggy.android.widget.primary.filters.compose.kit.b(strG, strN, strJ, strI, strB, str7, z3, zC, zN, z4, primaryFilterFacetBehavior2, primaryFilterViewType, fN2, fN3, f2, i2, z2, i8, strF7, strG2, string, dVar2, aVar4);
            }
            if (bVar != null) {
                arrayList.add(bVar);
            }
            dVar4 = dVar;
            arrayList = arrayList;
            map2 = map2;
            i5 = i2;
            i7 = i8;
            viewTypeK = viewType;
            i4 = 1;
            dVar3 = this;
        }
        ArrayList arrayList2 = arrayList;
        int i14 = c.f76320d[dVar.a().b().ordinal()];
        if (i14 == 1) {
            primaryFilterLoadingBehavior = PrimaryFilterLoadingBehavior.HideShimmer;
        } else if (i14 != 2) {
            primaryFilterLoadingBehavior = i14 != 3 ? PrimaryFilterLoadingBehavior.ShowShimmer : PrimaryFilterLoadingBehavior.HideShimmerWithFacetAnimationScrollToTop;
        } else {
            primaryFilterLoadingBehavior = PrimaryFilterLoadingBehavior.HideShimmerWithFacetAnimation;
        }
        PrimaryFilterLoadingBehavior primaryFilterLoadingBehavior2 = primaryFilterLoadingBehavior;
        if (!z || (separatorConfigI2 = dVar.a().i()) == null || (top = separatorConfigI2.getTop()) == null) {
            cVar = null;
        } else {
            if (top.getHeight() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                top = null;
            }
            if (top != null) {
                cVar = new in.swiggy.android.widget.primary.filters.compose.kit.c(top.getHeight(), top.getColor(), g(top.getPadding()));
            } else {
                cVar = null;
            }
        }
        if (!z || (separatorConfigI = dVar.a().i()) == null || (bottom = separatorConfigI.getBottom()) == null) {
            cVar2 = null;
        } else {
            if (bottom.getHeight() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                bottom = null;
            }
            if (bottom != null) {
                cVar2 = new in.swiggy.android.widget.primary.filters.compose.kit.c(bottom.getHeight(), bottom.getColor(), g(bottom.getPadding()));
            } else {
                cVar2 = null;
            }
        }
        return new l(strF5, kVarG, fG, str5, themeColorMode, arrayList2, eVar, aVar, null, primaryFilterLoadingBehavior2, null, 0, new k2(1.0f), l2.b, cVar, cVar2);
    }
}
