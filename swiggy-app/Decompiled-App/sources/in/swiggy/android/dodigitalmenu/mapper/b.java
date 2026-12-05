package in.swiggy.android.dodigitalmenu.mapper;

import androidx.work.impl.model.p;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.BorderStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarOverlay;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.g;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.AssetType;
import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.OverlayType;
import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.h;
import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.j;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.GradientType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    /* JADX WARN: Multi-variable type inference failed */
    public static in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a a(List list, in.swiggy.android.commons.utils.contextservice.c cVar, BusinessLine businessLine, in.swiggy.android.dodigitalmenu.viewmodel.a aVar, in.swiggy.android.dodigitalmenu.viewmodel.a aVar2, in.swiggy.android.dodigitalmenu.viewmodel.a aVar3) {
        ContainerStyleV2 containerStyle;
        h hVar;
        GradientType gradientType;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.e eVar;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.d dVar;
        OverlayType overlayType;
        in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.OverlayType overlayType2;
        OverlayType overlayType3;
        String strK;
        String strK2;
        String strK3;
        FrequencyCapping frequencyCappingA;
        list.getClass();
        cVar.getClass();
        businessLine.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        int i2 = 0;
        while (true) {
            Object cVar2 = null;
            if (!it.hasNext()) {
                BottomBarEntity bottomBarEntity = (BottomBarEntity) CollectionsKt.firstOrNull(list);
                if (bottomBarEntity != null && (containerStyle = bottomBarEntity.getContainerStyle()) != null) {
                    Padding padding = containerStyle.getPadding();
                    l lVar = padding != null ? new l(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : null;
                    WidgetMargin margin = containerStyle.getMargin();
                    j jVar = margin != null ? new j(margin.getStart(), margin.getTop(), margin.getEnd(), margin.getBottom()) : null;
                    CornerRadius cornerRadius = containerStyle.getCornerRadius();
                    in.swiggy.dls.common_component_kit.model.CornerRadius cornerRadius2 = cornerRadius != null ? new in.swiggy.dls.common_component_kit.model.CornerRadius(Float.valueOf(cornerRadius.getTopLeft()), Float.valueOf(cornerRadius.getTopRight()), Float.valueOf(cornerRadius.getBottomLeft()), Float.valueOf(cornerRadius.getBottomRight())) : null;
                    BackgroundDetailsV2 background = containerStyle.getBackground();
                    in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.a aVar4 = background != null ? new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.a(background.getImage(), background.getColor(), background.getLottie(), background.getBackgroundColor(), 16) : null;
                    BorderStyleV2 borderStyle = containerStyle.getBorderStyle();
                    in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.b bVar = borderStyle != null ? new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.b(borderStyle.getColor(), borderStyle.getHeight(), borderStyle.getBlurValue(), borderStyle.getOpacity()) : null;
                    FavouriteItemStyle dimension = containerStyle.getDimension();
                    if (dimension == null) {
                        hVar = null;
                    } else {
                        in.swiggy.android.listingkit.utils.c cVar3 = new in.swiggy.android.listingkit.utils.c(cVar, dimension.getWidth(), dimension.getHeight(), new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                        int iD = bVar2.b.d();
                        float fT = bVar2.t();
                        int iD2 = cVar3.d();
                        int i3 = (iD2 <= 0 || iD <= 0) ? 73 : (int) ((iD2 / iD) * 100.0f);
                        int iC = cVar3.c();
                        int i4 = (iC <= 0 || fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 62 : (int) (iC / fT);
                        hVar = new h(new g(i3, i4), new g(i3, i4), dimension.getAdaptive());
                    }
                    GradientStyle gradientStyle = containerStyle.getGradientStyle();
                    if (gradientStyle != null) {
                        List colors = gradientStyle.getColors();
                        int angle = gradientStyle.getAngle();
                        int type = gradientStyle.getType();
                        if (type == com.swiggy.gandalf.widgets.v2.GradientType.GRADIENT_TYPE_OVERALL.INSTANCE.f26736a) {
                            gradientType = GradientType.GRADIENT_TYPE_OVERALL;
                        } else if (type == com.swiggy.gandalf.widgets.v2.GradientType.GRADIENT_TYPE_BOTTOM.INSTANCE.f26736a) {
                            gradientType = GradientType.GRADIENT_TYPE_BOTTOM;
                        } else {
                            gradientType = type == com.swiggy.gandalf.widgets.v2.GradientType.GRADIENT_TYPE_TOP.INSTANCE.f26736a ? GradientType.GRADIENT_TYPE_TOP : GradientType.GRADIENT_TYPE_INVALID;
                        }
                        cVar2 = new in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.c(colors, angle, gradientType);
                    }
                    cVar2 = new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g(lVar, jVar, cornerRadius2, aVar4, bVar, hVar, cVar2);
                }
                Iterator it2 = arrayList.iterator();
                int i5 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i5 = -1;
                        break;
                    }
                    if (((in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) it2.next()).f82413m) {
                        break;
                    }
                    i5++;
                }
                if (i5 == -1) {
                    Iterator it3 = arrayList.iterator();
                    i5 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            i5 = -1;
                            break;
                        }
                        if (((in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) it3.next()).f82412l) {
                            break;
                        }
                        i5++;
                    }
                    if (i5 == -1) {
                        i5 = 0;
                    }
                }
                return new in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a(arrayList, i5, new in.swiggy.android.customisationsheets.sheets.viewmodels.h(6, aVar, aVar2), new in.swiggy.android.dls.compose.filterchip.c(aVar3, 4), cVar2);
            }
            Object next = it.next();
            int i6 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            BottomBarInfo data = ((BottomBarEntity) next).getData();
            AssetType assetType = a.f45942a[data.getAssetType().ordinal()] == 1 ? AssetType.LOTTIE : AssetType.IMAGE;
            AnalyticsData analytics = data.getAnalytics();
            if (analytics != null) {
                String screenName = analytics.getScreenName();
                String value = analytics.getValue();
                if (value == null) {
                    value = data.getId();
                }
                String str = value;
                String context = analytics.getContext();
                String impressionObjectName = analytics.getImpressionObjectName();
                String clickObjectName = analytics.getClickObjectName();
                Integer position = analytics.getPosition();
                eVar = new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.e(Integer.valueOf(position != null ? position.intValue() : i6), screenName, str, context, impressionObjectName, clickObjectName, analytics.getExtraData());
            } else {
                eVar = null;
            }
            DynamicTooltipV2Entity tooltipV2 = data.getTooltipV2();
            if (tooltipV2 != null) {
                AnalyticsData analytics2 = tooltipV2.getAnalytics();
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.e eVar2 = analytics2 != null ? new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.e(null, analytics2.getScreenName(), analytics2.getValue(), analytics2.getContext(), analytics2.getImpressionObjectName(), analytics2.getClickObjectName(), null) : null;
                DoTextInfoV2 doTextInfoV2C = g0.c(tooltipV2.getTitle());
                String headerImage = tooltipV2.getHeaderImage();
                if (headerImage != null) {
                    in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                    strK = in.swiggy.android.commons.utils.imageutil.g.k(businessLine, headerImage);
                } else {
                    strK = null;
                }
                String thumbnailImage = tooltipV2.getThumbnailImage();
                if (thumbnailImage != null) {
                    in.swiggy.android.commons.utils.imageutil.g gVar2 = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                    strK2 = in.swiggy.android.commons.utils.imageutil.g.k(businessLine, thumbnailImage);
                } else {
                    strK2 = null;
                }
                String closeIcon = tooltipV2.getCloseIcon();
                if (closeIcon != null) {
                    in.swiggy.android.commons.utils.imageutil.g gVar3 = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                    strK3 = in.swiggy.android.commons.utils.imageutil.g.k(businessLine, closeIcon);
                } else {
                    strK3 = null;
                }
                in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.a frequencyCapping = tooltipV2.getFrequencyCapping();
                Integer numValueOf = frequencyCapping != null ? Integer.valueOf(frequencyCapping.c()) : null;
                in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.a frequencyCapping2 = tooltipV2.getFrequencyCapping();
                dVar = new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.d(doTextInfoV2C, strK, strK2, strK3, eVar2, numValueOf, (frequencyCapping2 == null || (frequencyCappingA = frequencyCapping2.a()) == null) ? false : frequencyCappingA.getCappingEnabled());
            } else {
                dVar = null;
            }
            String id = data.getId();
            String title = data.getTitle();
            String subTitle = data.getSubTitle();
            String strB = b(assetType, businessLine, data.getSelectedAssetId());
            String strB2 = b(assetType, businessLine, data.getUnSelectedAssetId());
            String selectedAssetId = data.getSelectedAssetId();
            String unSelectedAssetId = data.getUnSelectedAssetId();
            String selectedTextColor = data.getSelectedTextColor();
            String unSelectedTextColor = data.getUnSelectedTextColor();
            String link = data.getCta().getLink();
            boolean defaultL1Tab = data.getDefaultL1Tab();
            boolean preSelectedTab = data.getPreSelectedTab();
            AnalyticsData analytics3 = data.getAnalytics();
            String value2 = analytics3 != null ? analytics3.getValue() : null;
            String blIdentifier = data.getBlIdentifier();
            AccessibilityData accessibility = data.getAccessibility();
            String altText = accessibility != null ? accessibility.getAltText() : null;
            LottieStyle selectedLotteStyle = data.getSelectedLotteStyle();
            int repeatCount = selectedLotteStyle != null ? selectedLotteStyle.getRepeatCount() : 1;
            LottieStyle unselectedLotteStyle = data.getUnselectedLotteStyle();
            int repeatCount2 = unselectedLotteStyle != null ? unselectedLotteStyle.getRepeatCount() : 1;
            BottomBarOverlay overlay = data.getOverlay();
            if (overlay == null || (overlayType2 = overlay.getOverlayType()) == null) {
                overlayType = null;
            } else {
                int i7 = a.b[overlayType2.ordinal()];
                if (i7 == 1) {
                    overlayType3 = OverlayType.OVERLAY_TYPE_BADGE;
                } else {
                    if (i7 != 2) {
                        p.j();
                        return null;
                    }
                    overlayType3 = OverlayType.NONE;
                }
                overlayType = overlayType3;
            }
            String backgroundColor = overlay != null ? overlay.getBackgroundColor() : null;
            if (overlay != null) {
                cVar2 = overlay.getTextColor();
            }
            arrayList.add(new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f(id, title, subTitle, strB, strB2, assetType, selectedAssetId, unSelectedAssetId, selectedTextColor, unSelectedTextColor, link, defaultL1Tab, preSelectedTab, value2, blIdentifier, altText, repeatCount, repeatCount2, new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.c(overlayType, backgroundColor, cVar2, 0, 8), eVar, dVar, b(assetType, businessLine, data.getSelectedPlaceholderImageId())));
            i2 = i6;
        }
    }

    public static final String b(AssetType assetType, BusinessLine businessLine, String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (assetType == AssetType.LOTTIE) {
            return str;
        }
        in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
        return in.swiggy.android.commons.utils.imageutil.g.k(businessLine, str);
    }
}
