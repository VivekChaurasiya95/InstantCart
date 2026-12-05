package in.swiggy.android.track.v4.data.criticalcomms.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BorderAnimationConfig;
import com.swiggy.gandalf.widgets.v2.CriticalCommsWidget;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.SuperButton;
import com.swiggy.gandalf.widgets.v2.TextBoxV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.track.v4.data.criticalcomms.model.d;
import in.swiggy.android.track.v4.data.criticalcomms.model.e;
import in.swiggy.android.track.v4.data.criticalcomms.model.g;
import j$.time.Instant;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.superbutton.transformer.a f66471a;
    public final GridPaddingTransformer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f66472c;

    public a(in.swiggy.android.tejas.feature.superbutton.transformer.a aVar, GridPaddingTransformer gridPaddingTransformer, c cVar) {
        cVar.getClass();
        this.f66471a = aVar;
        this.b = gridPaddingTransformer;
        this.f66472c = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        in.swiggy.android.track.v4.data.criticalcomms.model.a aVar;
        in.swiggy.android.track.v4.data.criticalcomms.model.c cVar;
        in.swiggy.android.track.v4.data.criticalcomms.model.b bVar;
        String text;
        TextBoxV2.TextStyle header_styling;
        TextBoxV2.TextStyle header_styling2;
        TextBoxV2.TextStyle subtext_styling;
        TextBoxV2.TextStyle subtext_styling2;
        TextBoxV2.TextStyle header_styling3;
        TextBoxV2.TextStyle header_styling4;
        String subtext;
        String text2;
        TextBoxV2.TextStyle subtext_styling3;
        TextBoxV2.TextStyle subtext_styling4;
        TextBoxV2.TextStyle header_styling5;
        TextBoxV2.TextStyle header_styling6;
        CriticalCommsWidget criticalCommsWidget = (CriticalCommsWidget) obj;
        criticalCommsWidget.getClass();
        TextBoxV2.TextStyle.FontName text_font_name = null;
        if (criticalCommsWidget.equals(new CriticalCommsWidget(null, null, null, null, null, null, null, null, null, null, 1023, null))) {
            return null;
        }
        TextBoxV2 text_info = criticalCommsWidget.getText_info();
        CriticalCommsWidget.OverlaySection overlay = criticalCommsWidget.getOverlay();
        CriticalCommsWidget.FooterSection footer = criticalCommsWidget.getFooter();
        BorderAnimationConfig border_animation = criticalCommsWidget.getBorder_animation();
        String text3 = text_info != null ? text_info.getText() : null;
        if (text3 == null) {
            text3 = "";
        }
        String text_color = (text_info == null || (header_styling6 = text_info.getHeader_styling()) == null) ? null : header_styling6.getText_color();
        LabelFont labelFontA = b.a((text_info == null || (header_styling5 = text_info.getHeader_styling()) == null) ? null : header_styling5.getText_font_name());
        String subtext2 = text_info != null ? text_info.getSubtext() : null;
        d dVar = new d(text3, text_color, subtext2 != null ? subtext2 : "", (text_info == null || (subtext_styling4 = text_info.getSubtext_styling()) == null) ? null : subtext_styling4.getText_color(), labelFontA, b.a((text_info == null || (subtext_styling3 = text_info.getSubtext_styling()) == null) ? null : subtext_styling3.getText_font_name()));
        String image_id = criticalCommsWidget.getImage_id();
        String str = (image_id == null || image_id.length() <= 0) ? null : image_id;
        SuperButton primary_button = criticalCommsWidget.getPrimary_button();
        if (primary_button == null) {
            primary_button = new SuperButton(null, null, null, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.feature.superbutton.transformer.a aVar2 = this.f66471a;
        in.swiggy.android.tejas.feature.superbutton.model.a aVarTransform = aVar2.transform(primary_button);
        SuperButton secondary_button = criticalCommsWidget.getSecondary_button();
        if (secondary_button == null) {
            secondary_button = new SuperButton(null, null, null, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.feature.superbutton.model.a aVarTransform2 = aVar2.transform(secondary_button);
        if (border_animation != null) {
            LinearGradient gradient = border_animation.getGradient();
            List<String> colours = gradient != null ? gradient.getColours() : null;
            if (colours == null) {
                colours = EmptyList.f87280a;
            }
            List listE0 = CollectionsKt.E0(colours);
            LinearGradient gradient2 = border_animation.getGradient();
            List<Float> opacities = gradient2 != null ? gradient2.getOpacities() : null;
            if (opacities == null) {
                opacities = EmptyList.f87280a;
            }
            aVar = new in.swiggy.android.track.v4.data.criticalcomms.model.a(listE0, CollectionsKt.E0(opacities));
        } else {
            aVar = null;
        }
        if (overlay != null) {
            String image = overlay.getImage();
            String str2 = (image == null || image.length() <= 0) ? null : image;
            TextBoxV2 text4 = overlay.getText();
            String str3 = (text4 == null || (text2 = text4.getText()) == null || text2.length() <= 0) ? null : text2;
            TextBoxV2 text5 = overlay.getText();
            String str4 = (text5 == null || (subtext = text5.getSubtext()) == null || subtext.length() <= 0) ? null : subtext;
            Instant end_time = overlay.getEnd_time();
            Long lValueOf = end_time != null ? Long.valueOf(end_time.toEpochMilli()) : null;
            TextBoxV2 text6 = overlay.getText();
            String text_color2 = (text6 == null || (header_styling4 = text6.getHeader_styling()) == null) ? null : header_styling4.getText_color();
            TextBoxV2 text7 = overlay.getText();
            LabelFont labelFontA2 = b.a((text7 == null || (header_styling3 = text7.getHeader_styling()) == null) ? null : header_styling3.getText_font_name());
            TextBoxV2 text8 = overlay.getText();
            String text_color3 = (text8 == null || (subtext_styling2 = text8.getSubtext_styling()) == null) ? null : subtext_styling2.getText_color();
            TextBoxV2 text9 = overlay.getText();
            cVar = new in.swiggy.android.track.v4.data.criticalcomms.model.c(str2, str3, str4, lValueOf, text_color2, labelFontA2, text_color3, b.a((text9 == null || (subtext_styling = text9.getSubtext_styling()) == null) ? null : subtext_styling.getText_font_name()));
        } else {
            cVar = null;
        }
        if (footer != null) {
            TextBoxV2 text_info2 = footer.getText_info();
            if (text_info2 == null || (text = text_info2.getText()) == null || text.length() <= 0) {
                text = null;
            }
            TextBoxV2 text_info3 = footer.getText_info();
            String text_color4 = (text_info3 == null || (header_styling2 = text_info3.getHeader_styling()) == null) ? null : header_styling2.getText_color();
            TextBoxV2 text_info4 = footer.getText_info();
            if (text_info4 != null && (header_styling = text_info4.getHeader_styling()) != null) {
                text_font_name = header_styling.getText_font_name();
            }
            bVar = new in.swiggy.android.track.v4.data.criticalcomms.model.b(text, text_color4, b.a(text_font_name), footer.getShow_loader());
        } else {
            bVar = null;
        }
        Padding widget_padding = criticalCommsWidget.getWidget_padding();
        if (widget_padding == null) {
            widget_padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding paddingTransform = this.b.transform(widget_padding);
        Analytics analytics = criticalCommsWidget.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new g(new e(dVar, str, aVarTransform, aVarTransform2, aVar, cVar, bVar, paddingTransform, (AnalyticsData) this.f66472c.transform(analytics)));
    }
}
