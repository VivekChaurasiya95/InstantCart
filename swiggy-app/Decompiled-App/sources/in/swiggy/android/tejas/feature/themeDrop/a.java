package in.swiggy.android.tejas.feature.themeDrop;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.ThemeConfig;
import com.swiggy.gandalf.widgets.v2.ThemeDropWidget;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.PopupInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridThemeTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.model.pageconfig.l;
import in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c frequencyCappingTransformer;

    @NotNull
    private final c gridThemeTransformer;

    @NotNull
    private final c themeConfigTransformer;

    public a(GridThemeTransformer gridThemeTransformer, c cVar, i iVar) {
        cVar.getClass();
        this.gridThemeTransformer = gridThemeTransformer;
        this.frequencyCappingTransformer = cVar;
        this.themeConfigTransformer = iVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Cta cta;
        ThemeDropWidget themeDropWidget = (ThemeDropWidget) obj;
        themeDropWidget.getClass();
        String account_icon = themeDropWidget.getAccount_icon();
        String background_image = themeDropWidget.getBackground_image();
        String footer_image = themeDropWidget.getFooter_image();
        String theme_id = themeDropWidget.getTheme_id();
        c cVar = this.gridThemeTransformer;
        Layout.Theme widget_theme = themeDropWidget.getWidget_theme();
        if (widget_theme == null) {
            widget_theme = new Layout.Theme(null, null, null, 7, null);
        }
        WidgetTheme widgetTheme = (WidgetTheme) cVar.transform(widget_theme);
        Analytics analytics = themeDropWidget.getAnalytics();
        ThemeDropWidget.PopupInfo popup_info = themeDropWidget.getPopup_info();
        String title = popup_info != null ? popup_info.getTitle() : null;
        if (title == null) {
            title = "";
        }
        ThemeDropWidget.PopupInfo popup_info2 = themeDropWidget.getPopup_info();
        String sub_title = popup_info2 != null ? popup_info2.getSub_title() : null;
        if (sub_title == null) {
            sub_title = "";
        }
        ThemeDropWidget.PopupInfo popup_info3 = themeDropWidget.getPopup_info();
        if (popup_info3 == null || (cta = popup_info3.getCta()) == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        ThemeDropWidget.PopupInfo popup_info4 = themeDropWidget.getPopup_info();
        String image_id = popup_info4 != null ? popup_info4.getImage_id() : null;
        PopupInfo popupInfo = new PopupInfo(title, image_id != null ? image_id : "", sub_title, cta);
        String lottie_url = themeDropWidget.getLottie_url();
        String entity_type = themeDropWidget.getEntity_type();
        String entity_id = themeDropWidget.getEntity_id();
        c cVar2 = this.frequencyCappingTransformer;
        FrequencyCapping frequency_capping = themeDropWidget.getFrequency_capping();
        if (frequency_capping == null) {
            frequency_capping = new FrequencyCapping(false, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar2.transform(frequency_capping);
        float asset_height = themeDropWidget.getAsset_height();
        c cVar3 = this.themeConfigTransformer;
        ThemeConfig theme_config = themeDropWidget.getTheme_config();
        if (theme_config == null) {
            theme_config = new ThemeConfig(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        return new l(account_icon, analytics, background_image, footer_image, theme_id, widgetTheme, popupInfo, lottie_url, entity_id, entity_type, frequencyCapping, asset_height, (BottomBarItemThemeConfig) cVar3.transform(theme_config));
    }
}
