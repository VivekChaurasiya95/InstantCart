package in.swiggy.android.tejas.feature.home.transformers.progressivebanner;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.ProgressiveBannerInfoWidget;
import com.swiggy.gandalf.widgets.v2.TextMessage;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;
import in.swiggy.android.tejas.feature.home.model.progressivebanner.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final b Companion = new b(0);

    @NotNull
    public static final String TAG = "StaggeredGridTransformer";

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c a11yTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textMessageTransformer;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, a aVar, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.ctaTransformer = cVar;
        this.frequencyCappingTransformer = cVar2;
        this.textMessageTransformer = aVar;
        this.a11yTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Padding padding;
        Layout.CornerRadius cornerRadius;
        TextMessage textMessage;
        TextMessage textMessage2;
        Cta cta;
        Cta cta2;
        FrequencyCapping frequencyCapping;
        ImageInfoLayoutCard.Accessibility accessibility;
        ProgressiveBannerInfoWidget progressiveBannerInfoWidget = (ProgressiveBannerInfoWidget) obj;
        progressiveBannerInfoWidget.getClass();
        Padding widget_padding = progressiveBannerInfoWidget.getWidget_padding();
        if (widget_padding == null) {
            widget_padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding2 = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(widget_padding.getLeft(), widget_padding.getTop(), widget_padding.getRight(), widget_padding.getBottom());
        Layout.ContainerStyle container_style = progressiveBannerInfoWidget.getContainer_style();
        if (container_style == null || (padding = container_style.getContainer_padding()) == null) {
            padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding3 = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom());
        Layout.ContainerStyle container_style2 = progressiveBannerInfoWidget.getContainer_style();
        if (container_style2 == null || (cornerRadius = container_style2.getContainer_corner_radius()) == null) {
            cornerRadius = new Layout.CornerRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        CornerRadius cornerRadius2 = new CornerRadius(cornerRadius.getTop_left(), cornerRadius.getTop_right(), cornerRadius.getBottom_left(), cornerRadius.getBottom_right());
        Layout.ContainerStyle container_style3 = progressiveBannerInfoWidget.getContainer_style();
        String container_color = container_style3 != null ? container_style3.getContainer_color() : null;
        ContainerStyle containerStyle = new ContainerStyle(padding3, container_color == null ? "" : container_color, cornerRadius2, null, null, null, null, null, null, 504, null);
        String widget_id = progressiveBannerInfoWidget.getWidget_id();
        ProgressiveBannerInfoWidget.Banner banner = progressiveBannerInfoWidget.getBanner();
        String entity_id = banner != null ? banner.getEntity_id() : null;
        String str = entity_id == null ? "" : entity_id;
        ProgressiveBannerInfoWidget.Banner banner2 = progressiveBannerInfoWidget.getBanner();
        String entity_type = banner2 != null ? banner2.getEntity_type() : null;
        String str2 = entity_type == null ? "" : entity_type;
        ProgressiveBannerInfoWidget.Banner banner3 = progressiveBannerInfoWidget.getBanner();
        String icon_id = banner3 != null ? banner3.getIcon_id() : null;
        String str3 = icon_id == null ? "" : icon_id;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textMessageTransformer;
        ProgressiveBannerInfoWidget.Banner banner4 = progressiveBannerInfoWidget.getBanner();
        if (banner4 == null || (textMessage = banner4.getTitle()) == null) {
            textMessage = new TextMessage(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage textMessage3 = (in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage) cVar.transform(textMessage);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textMessageTransformer;
        ProgressiveBannerInfoWidget.Banner banner5 = progressiveBannerInfoWidget.getBanner();
        if (banner5 == null || (textMessage2 = banner5.getSubtitle()) == null) {
            textMessage2 = new TextMessage(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage textMessage4 = (in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage) cVar2.transform(textMessage2);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaTransformer;
        ProgressiveBannerInfoWidget.Banner banner6 = progressiveBannerInfoWidget.getBanner();
        if (banner6 == null || (cta = banner6.getPrimary_cta()) == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta3 = (CTA) cVar3.transform(cta);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.ctaTransformer;
        ProgressiveBannerInfoWidget.Banner banner7 = progressiveBannerInfoWidget.getBanner();
        if (banner7 == null || (cta2 = banner7.getSecondary_cta()) == null) {
            cta2 = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta4 = (CTA) cVar4.transform(cta2);
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.frequencyCappingTransformer;
        ProgressiveBannerInfoWidget.Banner banner8 = progressiveBannerInfoWidget.getBanner();
        if (banner8 == null || (frequencyCapping = banner8.getFrequency_capping()) == null) {
            frequencyCapping = new FrequencyCapping(false, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping2 = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar5.transform(frequencyCapping);
        in.swiggy.android.tejas.commons.transformers.c cVar6 = this.a11yTransformer;
        ProgressiveBannerInfoWidget.Banner banner9 = progressiveBannerInfoWidget.getBanner();
        if (banner9 == null || (accessibility = banner9.getAccessibility()) == null) {
            accessibility = new ImageInfoLayoutCard.Accessibility(null, null, null, 7, null);
        }
        AccessibilityData accessibilityData = (AccessibilityData) cVar6.transform(accessibility);
        ProgressiveBannerInfoWidget.Banner banner10 = progressiveBannerInfoWidget.getBanner();
        String background_image_id = banner10 != null ? banner10.getBackground_image_id() : null;
        return new f(new Banner(accessibilityData, background_image_id == null ? "" : background_image_id, str, str2, frequencyCapping2, str3, cta3, cta4, textMessage4, textMessage3), containerStyle, widget_id, padding2, progressiveBannerInfoWidget.getWidget_type());
    }
}
