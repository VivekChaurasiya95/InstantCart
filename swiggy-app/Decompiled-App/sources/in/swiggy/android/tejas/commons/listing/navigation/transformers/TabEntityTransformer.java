package in.swiggy.android.tejas.commons.listing.navigation.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Tab;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.AutoscrollTransformer;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabBadge;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BM\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/navigation/transformers/TabEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Tab;", "Lin/swiggy/android/tejas/commons/listing/navigation/model/TabEntity;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "fontTransformer", "Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MediaItem;", "mediaItemTransformer", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/AutoscrollTransformer;", "autoscrollTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/AutoscrollTransformer;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Tab;)Lin/swiggy/android/tejas/commons/listing/navigation/model/TabEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/AutoscrollTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TabEntityTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final AutoscrollTransformer autoscrollTransformer;

    @NotNull
    private final c fontTransformer;

    @NotNull
    private final c mediaItemTransformer;

    public TabEntityTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull AutoscrollTransformer autoscrollTransformer) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        autoscrollTransformer.getClass();
        this.analyticsTransformer = cVar;
        this.fontTransformer = cVar2;
        this.mediaItemTransformer = cVar3;
        this.autoscrollTransformer = autoscrollTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public TabEntity transform(@NotNull Tab t) {
        TabBadge tabBadge;
        t.getClass();
        CTA cta = t.getCta().length() == 0 ? null : new CTA(t.getCta(), null, "deeplink", null, null, null, null, null, null, null, null, null, 4090, null);
        c cVar = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        String id = t.getId();
        String title = t.getTitle();
        boolean selected = t.getSelected();
        String selected_bg_color = t.getSelected_bg_color();
        String unselected_bg_color = t.getUnselected_bg_color();
        String selected_text_color = t.getSelected_text_color();
        String unselected_text_color = t.getUnselected_text_color();
        String selected_border_color = t.getSelected_border_color();
        String unselected_border_color = t.getUnselected_border_color();
        String image_id = t.getImage_id();
        String sub_title = t.getSub_title();
        LabelFont labelFont = (LabelFont) this.fontTransformer.transform(t.getSelect_title_font());
        LabelFont labelFont2 = (LabelFont) this.fontTransformer.transform(t.getUnselect_title_font());
        LabelFont labelFont3 = (LabelFont) this.fontTransformer.transform(t.getSelect_sub_title_font());
        LabelFont labelFont4 = (LabelFont) this.fontTransformer.transform(t.getUnselect_sub_title_font());
        c cVar2 = this.mediaItemTransformer;
        Tab.MediaDetails selected_media_details = t.getSelected_media_details();
        if (selected_media_details == null) {
            selected_media_details = new Tab.MediaDetails(null, null, null, null, 15, null);
        }
        MediaItem mediaItem = (MediaItem) cVar2.transform(selected_media_details);
        c cVar3 = this.mediaItemTransformer;
        Tab.MediaDetails unselected_media_details = t.getUnselected_media_details();
        if (unselected_media_details == null) {
            unselected_media_details = new Tab.MediaDetails(null, null, null, null, 15, null);
        }
        MediaItem mediaItem2 = (MediaItem) cVar3.transform(unselected_media_details);
        LabelFont labelFont5 = (LabelFont) this.fontTransformer.transform(t.getSingle_tab_title_font());
        String single_tab_bg_color = t.getSingle_tab_bg_color();
        String disabled_image = t.getDisabled_image();
        String disabled_text_color = t.getDisabled_text_color();
        String disabled_border_color = t.getDisabled_border_color();
        LabelFont labelFont6 = (LabelFont) this.fontTransformer.transform(t.getDisabled_title_font());
        LabelFont labelFont7 = (LabelFont) this.fontTransformer.transform(t.getDisabled_sub_title_font());
        String selected_image = t.getSelected_image();
        String unselected_image = t.getUnselected_image();
        List<String> color_gradient = t.getColor_gradient();
        String slider_color = t.getSlider_color();
        String masthead_background = t.getMasthead_background();
        String parent_bg_color = t.getParent_bg_color();
        ThemeType themeType = Intrinsics.e(t.getTheme_type(), com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_DARK.INSTANCE) ? ThemeType.THEME_TYPE_DARK : ThemeType.THEME_TYPE_LIGHT;
        Tab.Badge badge = t.getBadge();
        if (badge != null) {
            String icon_url = badge.getIcon_url();
            String str = icon_url.length() > 0 ? icon_url : null;
            String selected_bg_color2 = badge.getSelected_bg_color();
            String str2 = selected_bg_color2.length() > 0 ? selected_bg_color2 : null;
            String unselected_bg_color2 = badge.getUnselected_bg_color();
            String str3 = unselected_bg_color2.length() > 0 ? unselected_bg_color2 : null;
            String selected_icon_color = badge.getSelected_icon_color();
            String str4 = selected_icon_color.length() > 0 ? selected_icon_color : null;
            String unselected_icon_color = badge.getUnselected_icon_color();
            tabBadge = new TabBadge(str, str2, str3, str4, unselected_icon_color.length() > 0 ? unselected_icon_color : null);
        } else {
            tabBadge = null;
        }
        String tab_meta_info = t.getTab_meta_info();
        Layout.AutoScrollConfig auto_scroll_config = t.getAuto_scroll_config();
        return new TabEntity(new in.swiggy.android.tejas.commons.listing.navigation.model.Tab(id, title, selected, selected_bg_color, unselected_bg_color, selected_text_color, unselected_text_color, selected_border_color, unselected_border_color, image_id, sub_title, labelFont, labelFont2, labelFont3, labelFont4, mediaItem, mediaItem2, cta, labelFont5, single_tab_bg_color, disabled_image, disabled_text_color, disabled_border_color, labelFont6, labelFont7, selected_image, unselected_image, color_gradient, slider_color, masthead_background, themeType, parent_bg_color, tabBadge, tab_meta_info, auto_scroll_config != null ? this.autoscrollTransformer.transform(auto_scroll_config) : null, analyticsData), analyticsData, t.getId());
    }
}
