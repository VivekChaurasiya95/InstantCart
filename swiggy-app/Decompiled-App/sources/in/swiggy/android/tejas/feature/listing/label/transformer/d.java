package in.swiggy.android.tejas.feature.listing.label.transformer;

import androidx.transition.h;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Label;
import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c alignmentTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c labelPaddingTransformer;

    public d(b bVar, a aVar, in.swiggy.android.tejas.commons.transformers.c cVar, c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        cVar.getClass();
        cVar3.getClass();
        this.fontTransformer = bVar;
        this.alignmentTransformer = aVar;
        this.analyticsTransformer = cVar;
        this.labelPaddingTransformer = cVar2;
        this.ctaTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final LabelEntity transform(Label label) {
        label.getClass();
        LabelFont labelFont = (LabelFont) this.fontTransformer.transform(label.getFont_name());
        if (labelFont == null) {
            labelFont = LabelFont.Regular;
        }
        LabelFont labelFont2 = labelFont;
        LabelAlignment labelAlignment = (LabelAlignment) this.alignmentTransformer.transform(label.getAlignment());
        if (labelAlignment == null) {
            labelAlignment = LabelAlignment.LeftAlignment;
        }
        LabelAlignment labelAlignment2 = labelAlignment;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.labelPaddingTransformer;
        Padding padding = label.getPadding();
        if (padding == null) {
            padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        LabelSpacing labelSpacing = (LabelSpacing) cVar.transform(padding);
        LabelSpacing labelSpacing2 = labelSpacing == null ? new LabelSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null) : labelSpacing;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.labelPaddingTransformer;
        Padding margin = label.getMargin();
        if (margin == null) {
            margin = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        LabelSpacing labelSpacing3 = (LabelSpacing) cVar2.transform(margin);
        LabelSpacing labelSpacing4 = labelSpacing3 == null ? new LabelSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null) : labelSpacing3;
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaTransformer;
        Cta cta = label.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        SearchLabel searchLabel = new SearchLabel(label.getText(), h.E(label.getText_color()), label.getText_color(), label.getFont_size(), labelFont2, labelAlignment2, label.getLine_spacing(), h.E(label.getBorder_color()), label.getBorder_color(), label.getBorder_radius(), label.getBorder_width(), labelSpacing4, labelSpacing2, h.E(label.getContainer_background_color()), label.getContainer_background_color(), h.E(label.getBackground_color()), label.getBackground_color(), (CTA) cVar3.transform(cta), label.getMax_lines(), label.getHighlight_pre_string(), label.getHighlight_post_string(), label.getShow_divider(), label.getHighlighted_text_underlined(), label.getHighlighted_color(), label.getIcon_url(), label.getIcon_size(), Boolean.valueOf(label.getShow_leading_divider()), label.getLeading_divider_color());
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.analyticsTransformer;
        Analytics analytics = label.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new LabelEntity(searchLabel, (AnalyticsData) cVar4.transform(analytics), null, 4, null);
    }
}
