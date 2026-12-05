package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Alignment;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo;
import com.swiggy.gandalf.widgets.v2.HeaderIcon;
import com.swiggy.gandalf.widgets.v2.HeaderText;
import com.swiggy.gandalf.widgets.v2.HeaderWidget;
import com.swiggy.gandalf.widgets.v2.HeadingText;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderIconConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderWidgetEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final GridPaddingTransformer gridPaddingTransformer;

    public a0(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, GridPaddingTransformer gridPaddingTransformer) {
        j4.u(cVar, cVar2, cVar3);
        this.fontTransformer = cVar;
        this.ctaTransformer = cVar2;
        this.frequencyCappingTransformer = cVar3;
        this.gridPaddingTransformer = gridPaddingTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FontName font;
        FontName font2;
        Alignment alignment;
        LabelAlignment labelAlignment;
        HeadingText sub_heading;
        HeadingText heading;
        HeadingText sub_heading2;
        HeadingText heading2;
        HeadingText sub_heading3;
        HeadingText heading3;
        HeadingText heading4;
        HeaderWidget headerWidget = (HeaderWidget) obj;
        headerWidget.getClass();
        String text = null;
        if (!Intrinsics.e(headerWidget, new HeaderWidget(null, null, null, null, null, null, null, null, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null))) {
            HeaderText header_text = headerWidget.getHeader_text();
            String text2 = (header_text == null || (heading4 = header_text.getHeading()) == null) ? null : heading4.getText();
            if (text2 != null && text2.length() != 0) {
                Padding paddingTransform = this.gridPaddingTransformer.transform(headerWidget.getPadding());
                HeaderText header_text2 = headerWidget.getHeader_text();
                String color = (header_text2 == null || (heading3 = header_text2.getHeading()) == null) ? null : heading3.getColor();
                String str = color == null ? "" : color;
                HeaderText header_text3 = headerWidget.getHeader_text();
                String color2 = (header_text3 == null || (sub_heading3 = header_text3.getSub_heading()) == null) ? null : sub_heading3.getColor();
                String str2 = color2 == null ? "" : color2;
                in.swiggy.android.tejas.commons.transformers.c cVar = this.fontTransformer;
                HeaderText header_text4 = headerWidget.getHeader_text();
                if (header_text4 == null || (heading2 = header_text4.getHeading()) == null || (font = heading2.getFont()) == null) {
                    font = FontName.FONT_NAME_INVALID.INSTANCE;
                }
                LabelFont labelFont = (LabelFont) cVar.transform(font);
                in.swiggy.android.tejas.commons.transformers.c cVar2 = this.fontTransformer;
                HeaderText header_text5 = headerWidget.getHeader_text();
                if (header_text5 == null || (sub_heading2 = header_text5.getSub_heading()) == null || (font2 = sub_heading2.getFont()) == null) {
                    font2 = FontName.FONT_NAME_INVALID.INSTANCE;
                }
                LabelFont labelFont2 = (LabelFont) cVar2.transform(font2);
                HeaderText header_text6 = headerWidget.getHeader_text();
                if (header_text6 == null || (alignment = header_text6.getAlignment()) == null) {
                    alignment = Alignment.ALIGNMENT_INVALID.INSTANCE;
                }
                if (Intrinsics.e(alignment, Alignment.ALIGNMENT_CENTER.INSTANCE)) {
                    labelAlignment = LabelAlignment.CenterAlignment;
                } else {
                    labelAlignment = Intrinsics.e(alignment, Alignment.ALIGNMENT_RIGHT.INSTANCE) ? LabelAlignment.RightAlignment : LabelAlignment.LeftAlignment;
                }
                LabelAlignment labelAlignment2 = labelAlignment;
                HeaderIcon header_icon = headerWidget.getHeader_icon();
                String heading_prefix_icon = header_icon != null ? header_icon.getHeading_prefix_icon() : null;
                if (heading_prefix_icon == null) {
                    heading_prefix_icon = "";
                }
                HeaderIcon header_icon2 = headerWidget.getHeader_icon();
                String heading_suffix_icon = header_icon2 != null ? header_icon2.getHeading_suffix_icon() : null;
                if (heading_suffix_icon == null) {
                    heading_suffix_icon = "";
                }
                HeaderIcon header_icon3 = headerWidget.getHeader_icon();
                String sub_heading_prefix_icon = header_icon3 != null ? header_icon3.getSub_heading_prefix_icon() : null;
                if (sub_heading_prefix_icon == null) {
                    sub_heading_prefix_icon = "";
                }
                HeaderIcon header_icon4 = headerWidget.getHeader_icon();
                String sub_heading_suffix_icon = header_icon4 != null ? header_icon4.getSub_heading_suffix_icon() : null;
                if (sub_heading_suffix_icon == null) {
                    sub_heading_suffix_icon = "";
                }
                HeaderStyling headerStyling = new HeaderStyling(null, null, str, str2, labelFont, labelFont2, false, null, null, labelAlignment2, new HeaderIconConfig(heading_prefix_icon, heading_suffix_icon, sub_heading_prefix_icon, sub_heading_suffix_icon), null, 2499, null);
                in.swiggy.android.tejas.commons.transformers.c cVar3 = this.frequencyCappingTransformer;
                FrequencyCappingInfo frequency_capping_info = headerWidget.getFrequency_capping_info();
                if (frequency_capping_info == null) {
                    frequency_capping_info = new FrequencyCappingInfo(0, null, null, null, null, 31, null);
                }
                in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo frequencyCappingInfo = (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo) cVar3.transform(frequency_capping_info);
                HeaderText header_text7 = headerWidget.getHeader_text();
                String text3 = (header_text7 == null || (heading = header_text7.getHeading()) == null) ? null : heading.getText();
                if (text3 == null) {
                    text3 = "";
                }
                HeaderText header_text8 = headerWidget.getHeader_text();
                if (header_text8 != null && (sub_heading = header_text8.getSub_heading()) != null) {
                    text = sub_heading.getText();
                }
                String str3 = text != null ? text : "";
                in.swiggy.android.tejas.commons.transformers.c cVar4 = this.ctaTransformer;
                Cta cta = headerWidget.getCta();
                if (cta == null) {
                    cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                }
                return new HeaderWidgetEntity(new GridHeaderData(text3, str3, (CTA) cVar4.transform(cta), null, headerStyling, null, null, null, null, false, false, headerWidget.getBackground_color(), paddingTransform, frequencyCappingInfo, false, null, null, null, null, 509928, null));
            }
        }
        return null;
    }
}
