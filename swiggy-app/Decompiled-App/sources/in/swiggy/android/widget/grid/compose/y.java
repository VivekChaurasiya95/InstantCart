package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.AutoscrollType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.AssetData;
import in.swiggy.android.tejas.commons.listing.grid.model.BackgroundInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.CategoryItemBorderStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridPageIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollBarInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.MediaConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollBarStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Style;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f71787a = kotlin.collections.x.U(new TextStyleV2[]{TextStyleV2.HEADER_H2_BIGGER, TextStyleV2.HEADER_H3_BIGGER, TextStyleV2.HEADER_H4_BIGGER});
    public static final Set b = kotlin.collections.x.U(new String[]{"VARIANT_AI_BOT", "VARIANT_DO_DIGITAL_MENU", "VARIANT_IM_REELS"});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Regex f71788c = new Regex("([A-Fa-f0-9]{3}|[A-Fa-f0-9]{4}|[A-Fa-f0-9]{6}|[A-Fa-f0-9]{8})");

    /* JADX WARN: Code duplicated, block: B:19:0x0035 A[PHI: r5
  0x0035: PHI (r5v6 java.lang.String) = (r5v2 java.lang.String), (r5v3 java.lang.String), (r5v7 java.lang.String) binds: [B:27:0x0047, B:32:0x0055, B:18:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n a(GridLayout gridLayout, h hVar) {
        String str;
        g gVar;
        GridAssetPositionUi gridAssetPositionUi;
        CornerRadius containerCornerRadius = gridLayout.getContainerStyle().getContainerCornerRadius();
        SeparatorConfig separatorConfig = gridLayout.getSeparatorConfig();
        if (separatorConfig == null || !separatorConfig.getSeparatorsVisible()) {
            separatorConfig = null;
        }
        BackgroundInfo backGroundInfo = gridLayout.getBackGroundInfo();
        MediaConfig mediaConfig = backGroundInfo != null ? backGroundInfo.getMediaConfig() : null;
        String backgroundAsset = gridLayout.getBackgroundAsset();
        if (backgroundAsset == null) {
            if (mediaConfig != null || (backgroundAsset = mediaConfig.getCreativeId()) == null || StringsKt.T(backgroundAsset)) {
                backgroundAsset = null;
            }
            if (backgroundAsset == null || !(mediaConfig == null || (backgroundAsset = mediaConfig.getThumbnailId()) == null || StringsKt.T(backgroundAsset))) {
                str = backgroundAsset;
            } else {
                str = null;
            }
        } else {
            if (StringsKt.T(backgroundAsset)) {
                backgroundAsset = null;
            }
            if (backgroundAsset != null) {
                str = backgroundAsset;
            } else {
                if (mediaConfig != null) {
                    backgroundAsset = null;
                } else {
                    backgroundAsset = null;
                }
                if (backgroundAsset == null) {
                    str = backgroundAsset;
                } else {
                    str = backgroundAsset;
                }
            }
        }
        AssetData foregroundAsset = gridLayout.getForegroundAsset();
        i iVar = new i((254 & 1) != 0 ? null : hVar.f71606a, null, GridBackgroundMediaUi.Image, GridBackgroundScaleUi.Crop, false, 1.0f, EmptyList.f87280a, 0);
        String str2 = hVar.b;
        String backgroundAsset2 = gridLayout.getBackgroundAsset();
        GridBackgroundMediaUi gridBackgroundMediaUi = ((backgroundAsset2 == null || StringsKt.T(backgroundAsset2)) && mediaConfig != null && mediaConfig.isLottie()) ? GridBackgroundMediaUi.Lottie : GridBackgroundMediaUi.Image;
        String backgroundAsset3 = gridLayout.getBackgroundAsset();
        GridBackgroundScaleUi gridBackgroundScaleUi = (backgroundAsset3 == null || StringsKt.T(backgroundAsset3)) ? GridBackgroundScaleUi.Crop : GridBackgroundScaleUi.FillBounds;
        BackgroundInfo backGroundInfo2 = gridLayout.getBackGroundInfo();
        boolean z = false;
        if (backGroundInfo2 != null && backGroundInfo2.getEnableBlur()) {
            z = true;
        }
        BackgroundInfo backGroundInfo3 = gridLayout.getBackGroundInfo();
        float opacity = backGroundInfo3 != null ? backGroundInfo3.getOpacity() : 1.0f;
        GradientStyle gradientStyle = gridLayout.getContainerStyle().getGradientStyle();
        List<String> colours = gradientStyle != null ? gradientStyle.getColours() : null;
        if (colours == null) {
            colours = EmptyList.f87280a;
        }
        GradientStyle gradientStyle2 = gridLayout.getContainerStyle().getGradientStyle();
        i iVar2 = new i(str2, str, gridBackgroundMediaUi, gridBackgroundScaleUi, z, opacity, colours, gradientStyle2 != null ? gradientStyle2.getAngle() : 0);
        float radius = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        z zVar = new z(containerCornerRadius != null ? containerCornerRadius.getTopLeft() : 0.0f, containerCornerRadius != null ? containerCornerRadius.getTopRight() : 0.0f, containerCornerRadius != null ? containerCornerRadius.getBottomLeft() : 0.0f, containerCornerRadius != null ? containerCornerRadius.getBottomRight() : 0.0f);
        WidgetBorderStyle borderStyle = gridLayout.getBorderStyle();
        j jVarF = f(borderStyle != null ? borderStyle.getTop() : null);
        WidgetBorderStyle borderStyle2 = gridLayout.getBorderStyle();
        j jVarF2 = f(borderStyle2 != null ? borderStyle2.getBottom() : null);
        WidgetBorderStyle borderStyle3 = gridLayout.getBorderStyle();
        j jVarF3 = f(borderStyle3 != null ? borderStyle3.getLeft() : null);
        WidgetBorderStyle borderStyle4 = gridLayout.getBorderStyle();
        k kVar = new k(jVarF, jVarF2, jVarF3, f(borderStyle4 != null ? borderStyle4.getRight() : null));
        l1 l1VarJ = j(separatorConfig != null ? separatorConfig.getTop() : null);
        l1 l1VarJ2 = j(separatorConfig != null ? separatorConfig.getBottom() : null);
        boolean separatorsVisible = gridLayout.getSeparatorsVisible();
        if (foregroundAsset != null) {
            WidgetMargin margin = foregroundAsset.getStyle().getMargin();
            String imageUrl = foregroundAsset.getImageUrl();
            int width = foregroundAsset.getWidth();
            Integer numValueOf = Integer.valueOf(width);
            if (width <= 0) {
                numValueOf = null;
            }
            Float fValueOf = numValueOf != null ? Float.valueOf(numValueOf.intValue()) : null;
            int height = foregroundAsset.getHeight();
            Integer numValueOf2 = Integer.valueOf(height);
            if (height <= 0) {
                numValueOf2 = null;
            }
            Float fValueOf2 = numValueOf2 != null ? Float.valueOf(numValueOf2.intValue()) : null;
            h0 h0Var = new h0(margin != null ? margin.getStart() : 0.0f, margin != null ? margin.getTop() : 0.0f, margin != null ? margin.getEnd() : 0.0f, margin != null ? margin.getBottom() : 0.0f);
            int i2 = x.b[foregroundAsset.getStyle().getPosition().ordinal()];
            if (i2 != 1) {
                gridAssetPositionUi = i2 != 2 ? GridAssetPositionUi.Overlay : GridAssetPositionUi.Bottom;
            } else {
                gridAssetPositionUi = GridAssetPositionUi.Top;
            }
            GridAssetPositionUi gridAssetPositionUi2 = gridAssetPositionUi;
            CategoryItemBorderStyle borderStyle5 = foregroundAsset.getStyle().getBorderStyle();
            j jVar = borderStyle5 != null ? new j(borderStyle5.getColor(), borderStyle5.getHeight()) : null;
            CategoryItemBorderStyle borderStyle6 = foregroundAsset.getStyle().getBorderStyle();
            float gap = borderStyle6 != null ? borderStyle6.getGap() : 0.0f;
            CategoryItemBorderStyle borderStyle7 = foregroundAsset.getStyle().getBorderStyle();
            float opacity2 = borderStyle7 != null ? borderStyle7.getOpacity() : 1.0f;
            CategoryItemBorderStyle borderStyle8 = foregroundAsset.getStyle().getBorderStyle();
            if (borderStyle8 != null) {
                radius = borderStyle8.getRadius();
            }
            gVar = new g(imageUrl, fValueOf, fValueOf2, h0Var, gridAssetPositionUi2, jVar, gap, opacity2, radius, g(foregroundAsset.getCta()));
        } else {
            gVar = null;
        }
        return new n(iVar, iVar2, zVar, kVar, l1VarJ, l1VarJ2, separatorsVisible, gVar);
    }

    public static final ListBuilder b(GridLayout gridLayout, b bVar, boolean z) {
        TextColor textColorP;
        ScrollBarStyling scrollPadding;
        ListBuilder listBuilderB = kotlin.collections.z.b();
        if (z) {
            if (bVar != null) {
                GridScrollDotIndicator scrollDotIndicator = gridLayout.getScrollDotIndicator();
                listBuilderB.add(new d0(bVar, i((scrollDotIndicator == null || (scrollPadding = scrollDotIndicator.getScrollPadding()) == null) ? null : scrollPadding.getPadding())));
            } else {
                GridScrollBarInfo scrollBarInfo = gridLayout.getScrollBarInfo();
                if (scrollBarInfo != null) {
                    int width = scrollBarInfo.getWidth();
                    Integer numValueOf = Integer.valueOf(width);
                    if (width <= 0) {
                        numValueOf = null;
                    }
                    float fIntValue = numValueOf != null ? numValueOf.intValue() : 54.0f;
                    int height = scrollBarInfo.getHeight();
                    Integer numValueOf2 = Integer.valueOf(height);
                    if (height <= 0) {
                        numValueOf2 = null;
                    }
                    float fIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 4.0f;
                    String scrollThumbColor = scrollBarInfo.getScrollThumbColor();
                    String scrollTrackColor = scrollBarInfo.getScrollTrackColor();
                    ScrollBarStyling scrollPadding2 = scrollBarInfo.getScrollPadding();
                    listBuilderB.add(new f0(fIntValue, fIntValue2, scrollThumbColor, scrollTrackColor, i(scrollPadding2 != null ? scrollPadding2.getPadding() : null)));
                }
            }
        }
        GridPageIndicator pageIndicator = gridLayout.getPageIndicator();
        if (pageIndicator != null) {
            if (pageIndicator.getPageCount() <= 0) {
                pageIndicator = null;
            }
            if (pageIndicator != null) {
                int pageCount = pageIndicator.getPageCount();
                float indicatorWidth = pageIndicator.getIndicatorWidth();
                float indicatorHeight = pageIndicator.getIndicatorHeight();
                boolean indicatorAnimationEnabled = pageIndicator.getIndicatorAnimationEnabled();
                boolean hasScrollStyling = pageIndicator.getHasScrollStyling();
                String textColor = pageIndicator.getTextColor();
                if (textColor == null || (textColorP = in.swiggy.android.instamart_widgets.di.a.P(textColor, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) {
                    textColorP = TextColor.TEXT_COLOR_MED_EMPHASIS;
                }
                TextColor textColor2 = textColorP;
                ScrollBarStyling scrollPadding3 = pageIndicator.getScrollPadding();
                listBuilderB.add(new e0(pageCount, indicatorWidth, indicatorHeight, indicatorAnimationEnabled, hasScrollStyling, textColor2, i(scrollPadding3 != null ? scrollPadding3.getPadding() : null)));
            }
        }
        return kotlin.collections.z.a(listBuilderB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    public static final j1 c(GridLayout gridLayout) {
        GridAutoScrollTypeUi gridAutoScrollTypeUi;
        boolean z;
        boolean z2;
        AutoscrollConfig autoscrollConfig = gridLayout.getAutoscrollConfig();
        if (autoscrollConfig == null || !autoscrollConfig.isEnabled()) {
            gridAutoScrollTypeUi = GridAutoScrollTypeUi.None;
        } else {
            gridAutoScrollTypeUi = autoscrollConfig.getAutoScollType() == AutoscrollType.CONTINUOUS ? GridAutoScrollTypeUi.ContinuousUnsupported : GridAutoScrollTypeUi.Paged;
        }
        GridAutoScrollTypeUi gridAutoScrollTypeUi2 = gridAutoScrollTypeUi;
        if (gridAutoScrollTypeUi2 == GridAutoScrollTypeUi.ContinuousUnsupported) {
            z = true;
            z2 = false;
        } else {
            z = false;
            z2 = false;
        }
        if (z || gridLayout.getHorizontalScrollEnabled() || gridLayout.getShouldSnap()) {
            z2 = true;
        }
        if (gridLayout.getShouldSnap() && !z) {
            z2 = true;
        }
        ?? durationInSec = autoscrollConfig != null ? autoscrollConfig.getDurationInSec() : z2;
        if (durationInSec < 0) {
            durationInSec = z2;
        }
        long j2 = ((long) durationInSec) * 1000;
        ?? resetDurationInSec = autoscrollConfig != null ? autoscrollConfig.getResetDurationInSec() : z2;
        if (resetDurationInSec < 0) {
            resetDurationInSec = z2;
        }
        return new j1(z2, z2, gridAutoScrollTypeUi2, j2, 1000 * ((long) resetDurationInSec), (autoscrollConfig == null || !autoscrollConfig.isEnabled() || z) ? z2 : true);
    }

    public static final boolean d(LabelFont labelFont) {
        if (labelFont == null) {
            return false;
        }
        DlsFont dlsFont = DlsFont.NOT_FOUND;
        DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, dlsFont);
        if (dlsFontZ != dlsFont) {
            return com.facebook.appevents.c.A(in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ));
        }
        TextStyleV2 textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null));
        textStyleV2L0.getClass();
        int i2 = in.swiggy.android.dls.textview.w.b[textStyleV2L0.ordinal()];
        return i2 == 1 || i2 == 2 || i2 == 3;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    public static final boolean e(GridHeaderData gridHeaderData, GridWidgetItem gridWidgetItem) {
        boolean z;
        gridWidgetItem.getClass();
        CTA action = gridHeaderData.getAction();
        boolean z2 = (action == null || kotlin.text.x.q(action.getType(), CTAData.TYPE_TRANSITION, true)) ? false : true;
        HeaderStyling headerStyling = gridHeaderData.getHeaderStyling();
        boolean z3 = ((headerStyling != null ? headerStyling.getImageStyle() : null) == null || (gridWidgetItem instanceof DineoutRestaurantSection)) ? false : true;
        String title = gridHeaderData.getTitle();
        if (title == null || title.length() == 0) {
            z = false;
        } else {
            HeaderStyling headerStyling2 = gridHeaderData.getHeaderStyling();
            if ((headerStyling2 != null ? headerStyling2.getImageStyle() : null) != null || gridHeaderData.getHideHeader()) {
                z = false;
            } else {
                z = true;
            }
        }
        return z2 || z3 || z;
    }

    public static final j f(WidgetBorder widgetBorder) {
        if (widgetBorder == null) {
            return null;
        }
        if (widgetBorder.getHeight() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            widgetBorder = null;
        }
        if (widgetBorder != null) {
            return new j(widgetBorder.getColor(), widgetBorder.getHeight());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    public static final a0 g(CTA cta) {
        TextStyleV2 textStyleV2L0;
        TextColor textColorP;
        String ctaImage;
        String ctaTextColor;
        LabelFont ctaTextFont;
        DlsFontV2 dlsFontV2B0;
        String type = cta.getType();
        String link = cta.getLink();
        String text = cta.getText();
        CtaMetaInfo meta = cta.getMeta();
        if (meta == null || (ctaTextFont = meta.getCtaTextFont()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(ctaTextFont, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
            textStyleV2L0 = TextStyleV2.BODY2_NEUTRAL_BOLD;
        }
        CtaMetaInfo meta2 = cta.getMeta();
        if (meta2 == null || (ctaTextColor = meta2.getCtaTextColor()) == null) {
            textColorP = TextColor.SPECIAL_BUTTON_TEXT;
        } else {
            if (StringsKt.T(ctaTextColor)) {
                ctaTextColor = null;
            }
            if (ctaTextColor == null || (textColorP = in.swiggy.android.instamart_widgets.di.a.P(ctaTextColor, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) {
                textColorP = TextColor.SPECIAL_BUTTON_TEXT;
            }
        }
        CtaMetaInfo meta3 = cta.getMeta();
        String ctaBgColor = meta3 != null ? meta3.getCtaBgColor() : null;
        CtaMetaInfo meta4 = cta.getMeta();
        if (meta4 == null || (ctaImage = meta4.getCtaImage()) == null || StringsKt.T(ctaImage)) {
            ctaImage = null;
        }
        return new a0(type, link, text, textStyleV2L0, textColorP, ctaBgColor, ctaImage, kotlin.text.x.q(cta.getType(), in.swiggy.android.tejas.feature.listing.grid.transformer.v2.u.CTA_TYPE_SHOPPING_LIST, true));
    }

    public static final TextStyleV2 h(LabelFont labelFont, TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        if (labelFont == null) {
            return textStyleV2;
        }
        DlsFont dlsFont = DlsFont.NOT_FOUND;
        DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, dlsFont);
        return dlsFontZ == dlsFont ? androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null)) : com.facebook.appevents.c.I0(in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ));
    }

    public static final h0 i(Padding padding) {
        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float left = padding != null ? padding.getLeft() : 0.0f;
        float top = padding != null ? padding.getTop() : 0.0f;
        float right = padding != null ? padding.getRight() : 0.0f;
        if (padding != null) {
            bottom = padding.getBottom();
        }
        return new h0(left, top, right, bottom);
    }

    public static final l1 j(SeparatorStyle separatorStyle) {
        if (separatorStyle != null) {
            if (separatorStyle.getHeight() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                separatorStyle = null;
            }
            if (separatorStyle != null) {
                return new l1(separatorStyle.getColor(), separatorStyle.getHeight(), i(separatorStyle.getPadding()), separatorStyle.getStyle() == Style.DASHED ? GridSeparatorStyleUi.Dashed : GridSeparatorStyleUi.Solid, false, 16);
            }
        }
        return null;
    }
}
