package in.swiggy.android.tejas.im.userpass;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import com.swiggy.im.v1.Item;
import com.swiggy.im.v1.UserPassWidget;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c backgroundTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final k dynamicInfoV2Transformer;

    @NotNull
    private final c itemTransformer;

    public b(in.swiggy.android.tejas.im.product.a aVar, in.swiggy.android.tejas.feature.events.grid.transformers.a aVar2, c cVar, c cVar2, k kVar) {
        cVar.getClass();
        cVar2.getClass();
        this.itemTransformer = aVar;
        this.backgroundTransformer = aVar2;
        this.analyticsTransformer = cVar;
        this.ctaTransformer = cVar2;
        this.dynamicInfoV2Transformer = kVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Item item;
        String savings_comms;
        UserPassWidget userPassWidget = (UserPassWidget) obj;
        userPassWidget.getClass();
        if (userPassWidget.equals(new UserPassWidget(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null)) || (item = userPassWidget.getItem()) == null) {
            return null;
        }
        UserPassWidget.UserPassInfo pass_details = userPassWidget.getPass_details();
        String str = (pass_details == null || (savings_comms = pass_details.getSavings_comms()) == null) ? "" : savings_comms;
        int redeemed = pass_details != null ? pass_details.getRedeemed() : 0;
        int max_usage = pass_details != null ? pass_details.getMax_usage() : 0;
        String id = pass_details != null ? pass_details.getId() : null;
        String str2 = id == null ? "" : id;
        String logo_url = userPassWidget.getLogo_url();
        String str3 = logo_url == null ? "" : logo_url;
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) this.itemTransformer.transform(item);
        String usage_comms = pass_details != null ? pass_details.getUsage_comms() : null;
        String str4 = usage_comms == null ? "" : usage_comms;
        String progress_bar_color = userPassWidget.getProgress_bar_color();
        List<DynamicInfoV2> dynamic_info = userPassWidget.getDynamic_info();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = dynamic_info.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2 dynamicInfoV2Transform = this.dynamicInfoV2Transformer.transform((DynamicInfoV2) it.next());
            if (dynamicInfoV2Transform != null) {
                arrayList.add(dynamicInfoV2Transform);
            }
        }
        ThemeType themeType = Intrinsics.e(userPassWidget.getTheme(), UserPassWidget.Theme.THEME_LIGHT.INSTANCE) ? ThemeType.THEME_TYPE_LIGHT : ThemeType.THEME_TYPE_DARK;
        boolean zE = Intrinsics.e(userPassWidget.getView_type(), UserPassWidget.ViewType.VIEW_TYPE_EXHAUSTED.INSTANCE);
        c cVar = this.backgroundTransformer;
        BackgroundDetails background = userPassWidget.getBackground();
        if (background == null) {
            background = new BackgroundDetails(null, null, null, null, null, null, null, false, null, null, null, null, 4095, null);
        }
        BackgroundDetailsV2 backgroundDetailsV2 = (BackgroundDetailsV2) cVar.transform(background);
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = userPassWidget.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
        String progress_bar_text = userPassWidget.getProgress_bar_text();
        String str5 = progress_bar_text == null ? "" : progress_bar_text;
        Cta cta = userPassWidget.getCta();
        return new UserPassWidgetEntity(new a(str2, str3, str, iMProductWithAnalytics, redeemed, max_usage, str4, progress_bar_color, arrayList, themeType, zE, backgroundDetailsV2, analyticsData, str5, cta != null ? (CTA) this.ctaTransformer.transform(cta) : null), null, 2, null);
    }
}
