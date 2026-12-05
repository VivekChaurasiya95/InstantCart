package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.model.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient;
import com.swiggy.gandalf.widgets.v2.RichText;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BackgroundGradient;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextBanner;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B9\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/model/transformers/TextBannerTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/TextBanner;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextBanner;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "accessibilityTransformer", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "fontTransformer", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/TextBanner;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextBanner;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextBannerTransformer implements c {

    @NotNull
    private final c accessibilityTransformer;

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final c fontTransformer;

    public TextBannerTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull AnalyticsTransformer analyticsTransformer) {
        cVar.getClass();
        cVar2.getClass();
        analyticsTransformer.getClass();
        this.accessibilityTransformer = cVar;
        this.fontTransformer = cVar2;
        this.analyticsTransformer = analyticsTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public TextBanner transform(@NotNull com.swiggy.gandalf.widgets.v2.TextBanner t) {
        FontName title_font;
        FontName subtitle_font;
        Dimension width;
        Dimension height;
        t.getClass();
        RichText text = t.getText();
        String title = text != null ? text.getTitle() : null;
        String str = title == null ? "" : title;
        RichText text2 = t.getText();
        String subtitle = text2 != null ? text2.getSubtitle() : null;
        String str2 = subtitle == null ? "" : subtitle;
        RichText text3 = t.getText();
        String title_color = text3 != null ? text3.getTitle_color() : null;
        String str3 = title_color == null ? "" : title_color;
        RichText text4 = t.getText();
        String subtitle_color = text4 != null ? text4.getSubtitle_color() : null;
        String str4 = subtitle_color == null ? "" : subtitle_color;
        Cta action = t.getAction();
        String link = action != null ? action.getLink() : null;
        String str5 = link == null ? "" : link;
        String subtitle_background_color = t.getSubtitle_background_color();
        LeftToRightLinearGradient background_gradient = t.getBackground_gradient();
        String start_color_hexcode = background_gradient != null ? background_gradient.getStart_color_hexcode() : null;
        if (start_color_hexcode == null) {
            start_color_hexcode = "";
        }
        LeftToRightLinearGradient background_gradient2 = t.getBackground_gradient();
        String end_color_hexcode = background_gradient2 != null ? background_gradient2.getEnd_color_hexcode() : null;
        if (end_color_hexcode == null) {
            end_color_hexcode = "";
        }
        BackgroundGradient backgroundGradient = new BackgroundGradient(start_color_hexcode, end_color_hexcode);
        ImageInfoLayoutCard.ItemStyle icon_style = t.getIcon_style();
        float value_ = b.DEFAULT_ASPECT_RATIO;
        int iB = kotlin.math.c.b((icon_style == null || (height = icon_style.getHeight()) == null) ? 0.0f : height.getValue_());
        ImageInfoLayoutCard.ItemStyle icon_style2 = t.getIcon_style();
        if (icon_style2 != null && (width = icon_style2.getWidth()) != null) {
            value_ = width.getValue_();
        }
        int iB2 = kotlin.math.c.b(value_);
        String icon_url = t.getIcon_url();
        String border_colour = t.getBorder_colour();
        String widget_id = t.getWidget_id();
        c cVar = this.accessibilityTransformer;
        ImageInfoLayoutCard.Accessibility accessibility = t.getAccessibility();
        if (accessibility == null) {
            accessibility = new ImageInfoLayoutCard.Accessibility(null, null, null, 7, null);
        }
        AccessibilityData accessibilityData = (AccessibilityData) cVar.transform(accessibility);
        if (accessibilityData == null) {
            accessibilityData = new AccessibilityData("", "");
        }
        AccessibilityData accessibilityData2 = accessibilityData;
        c cVar2 = this.fontTransformer;
        RichText text5 = t.getText();
        if (text5 == null || (title_font = text5.getTitle_font()) == null) {
            title_font = FontName.FONT_NAME_INVALID.INSTANCE;
        }
        LabelFont labelFont = (LabelFont) cVar2.transform(title_font);
        c cVar3 = this.fontTransformer;
        RichText text6 = t.getText();
        if (text6 == null || (subtitle_font = text6.getSubtitle_font()) == null) {
            subtitle_font = FontName.FONT_NAME_INVALID.INSTANCE;
        }
        LabelFont labelFont2 = (LabelFont) cVar3.transform(subtitle_font);
        boolean hide_chevron = t.getHide_chevron();
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new TextBanner(str, str2, str3, str4, str5, subtitle_background_color, backgroundGradient, border_colour, icon_url, iB2, iB, widget_id, accessibilityData2, labelFont, labelFont2, Boolean.valueOf(hide_chevron), analyticsTransformer.transform(analytics));
    }
}
