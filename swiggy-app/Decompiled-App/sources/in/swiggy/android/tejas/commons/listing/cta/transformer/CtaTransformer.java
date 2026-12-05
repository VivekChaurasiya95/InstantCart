package in.swiggy.android.tejas.commons.listing.cta.transformer;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.TooltipInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaPresentation;
import in.swiggy.android.tejas.commons.feature.listing.cta.transformer.ToolTipInfoTransformer;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.model.ToolTipInfoEntity;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "Lin/swiggy/android/tejas/commons/feature/listing/cta/transformer/ToolTipInfoTransformer;", "toolTipInfoTransformer", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "fontTransformer", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;", "dimensionTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/feature/listing/cta/transformer/ToolTipInfoTransformer;Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;)V", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "getPaddingInfo", "(Lcom/swiggy/gandalf/widgets/v2/Padding;)Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Cta;)Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "Lin/swiggy/android/tejas/commons/feature/listing/cta/transformer/ToolTipInfoTransformer;", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CtaTransformer implements c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    @NotNull
    private final c fontTransformer;

    @NotNull
    private final ToolTipInfoTransformer toolTipInfoTransformer;

    public CtaTransformer(@NotNull ToolTipInfoTransformer toolTipInfoTransformer, @NotNull AnalyticsTransformer analyticsTransformer, @NotNull c cVar, @NotNull DimensionTransformer dimensionTransformer) {
        toolTipInfoTransformer.getClass();
        analyticsTransformer.getClass();
        cVar.getClass();
        dimensionTransformer.getClass();
        this.toolTipInfoTransformer = toolTipInfoTransformer;
        this.analyticsTransformer = analyticsTransformer;
        this.fontTransformer = cVar;
        this.dimensionTransformer = dimensionTransformer;
    }

    private final PaddingInfo getPaddingInfo(Padding padding) {
        if (padding != null) {
            return new PaddingInfo(Float.valueOf(padding.getTop()), Float.valueOf(padding.getBottom()), Float.valueOf(padding.getLeft()), Float.valueOf(padding.getRight()));
        }
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public CTA transform(@NotNull Cta t) {
        CtaMetaInfo ctaMetaInfo;
        t.getClass();
        if (Intrinsics.e(t, new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null))) {
            return null;
        }
        if (new Cta.CtaMeta(null, null, null, false, false, null, null, 0L, null, null, b.DEFAULT_ASPECT_RATIO, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, false, null, Integer.MAX_VALUE, null).equals(t.getMeta_info()) || t.getMeta_info() == null) {
            ctaMetaInfo = null;
        } else {
            Cta.CtaMeta meta_info = t.getMeta_info();
            if (meta_info == null) {
                meta_info = new Cta.CtaMeta(null, null, null, false, false, null, null, 0L, null, null, b.DEFAULT_ASPECT_RATIO, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, false, null, Integer.MAX_VALUE, null);
            }
            boolean is_floating = meta_info.getIs_floating();
            boolean underlined = meta_info.getUnderlined();
            String cta_bg_color = meta_info.getCta_bg_color();
            String cta_text_color = meta_info.getCta_text_color();
            String border_color = meta_info.getBorder_color();
            String cta_sub_text_color = meta_info.getCta_sub_text_color();
            String cta_bg_image = meta_info.getCta_bg_image();
            long loader_timer = meta_info.getLoader_timer();
            String cta_image = meta_info.getCta_image();
            String lottie_url = meta_info.getLottie_url();
            Padding padding = meta_info.getPadding();
            if (padding == null) {
                padding = new Padding(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null);
            }
            PaddingInfo paddingInfo = getPaddingInfo(padding);
            float aspect_ratio = meta_info.getAspect_ratio();
            List<String> leading_creative_ids = meta_info.getLeading_creative_ids();
            LinearGradient linear_gradient = meta_info.getLinear_gradient();
            List<String> colours = linear_gradient != null ? linear_gradient.getColours() : null;
            LabelFont labelFont = (LabelFont) this.fontTransformer.transform(meta_info.getCta_text_font_name());
            CornerRadius corner_radius = meta_info.getCorner_radius();
            in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius cornerRadius = corner_radius != null ? new in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()) : null;
            Dimension height = meta_info.getHeight();
            ctaMetaInfo = new CtaMetaInfo(Boolean.valueOf(is_floating), underlined, cta_bg_color, border_color, cta_text_color, cta_sub_text_color, cta_bg_image, cta_image, Long.valueOf(loader_timer), lottie_url, paddingInfo, Float.valueOf(aspect_ratio), leading_creative_ids, colours, labelFont, cornerRadius, height != null ? this.dimensionTransformer.transform(height) : null, meta_info.getRequest_context(), Intrinsics.e(meta_info.getCta_presentation(), Cta.CtaMeta.CtaPresentation.CTA_PRESENTATION_INLINE_TEXT.INSTANCE) ? CtaPresentation.INLINE_TEXT : CtaPresentation.INVALID);
        }
        ToolTipInfoTransformer toolTipInfoTransformer = this.toolTipInfoTransformer;
        TooltipInfo tooltip = t.getTooltip();
        if (tooltip == null) {
            tooltip = new TooltipInfo(null, null, null, null, 0, 0, null, null, null, 511, null);
        }
        ToolTipInfoEntity toolTipInfoEntityTransform = toolTipInfoTransformer.transform(tooltip);
        AnyMessage additional_info = t.getAdditional_info();
        String link = t.getLink();
        String text = t.getText();
        String type = t.getType();
        String subtext = t.getSubtext();
        String disabled_text = t.getDisabled_text();
        String strikethrough_text = t.getStrikethrough_text();
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new CTA(link, text, type, subtext, ctaMetaInfo, strikethrough_text, additional_info, disabled_text, toolTipInfoEntityTransform, analyticsTransformer.transform(analytics), t.getCreative_id(), null, Barcode.FORMAT_PDF417, null);
    }
}
