package in.swiggy.android.tejas.dinersone.feature.dineout.menu.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MediaCard;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.feature.dineout.menu.model.MenuImages;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001Ba\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/menu/transformers/MediaImagesTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/MenuImages;", "Lin/swiggy/android/tejas/commons/feature/dineout/menu/model/MenuImages;", "Lcom/swiggy/gandalf/widgets/v2/MediaCard;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardEntity;", "mediaTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "gridThemeTransformer", "Lin/swiggy/android/tejas/commons/events/grid/transformers/ContainerStyleV2Transformer;", "containerStyleV2Transformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/events/grid/transformers/ContainerStyleV2Transformer;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/MenuImages;)Lin/swiggy/android/tejas/commons/feature/dineout/menu/model/MenuImages;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/events/grid/transformers/ContainerStyleV2Transformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaImagesTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final ContainerStyleV2Transformer containerStyleV2Transformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c gridThemeTransformer;

    @NotNull
    private final c mediaTransformer;

    public MediaImagesTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull ContainerStyleV2Transformer containerStyleV2Transformer, @NotNull c cVar4) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        containerStyleV2Transformer.getClass();
        cVar4.getClass();
        this.mediaTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.gridThemeTransformer = cVar3;
        this.containerStyleV2Transformer = containerStyleV2Transformer;
        this.ctaTransformer = cVar4;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public MenuImages transform(@NotNull com.swiggy.gandalf.widgets.v2.MenuImages t) {
        t.getClass();
        if (Intrinsics.e(t, new com.swiggy.gandalf.widgets.v2.MenuImages(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null))) {
            return null;
        }
        List<MediaCard> media_cards = t.getMedia_cards();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = media_cards.iterator();
        while (it.hasNext()) {
            MediaCardEntity mediaCardEntity = (MediaCardEntity) this.mediaTransformer.transform((MediaCard) it.next());
            MediaCardData data = mediaCardEntity != null ? mediaCardEntity.getData() : null;
            if (data != null) {
                arrayList.add(data);
            }
        }
        c cVar = this.analyticsTransformer;
        Analytics analytics_info = t.getAnalytics_info();
        if (analytics_info == null) {
            analytics_info = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics_info);
        if (arrayList.isEmpty()) {
            return null;
        }
        c cVar2 = this.ctaTransformer;
        Cta search_cta = t.getSearch_cta();
        if (search_cta == null) {
            search_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta = (CTA) cVar2.transform(search_cta);
        String title = t.getTitle();
        String bg_image = t.getBg_image();
        String theme = t.getTheme();
        c cVar3 = this.gridThemeTransformer;
        Layout.Theme widget_theme = t.getWidget_theme();
        if (widget_theme == null) {
            widget_theme = new Layout.Theme(null, null, null, 7, null);
        }
        WidgetTheme widgetTheme = (WidgetTheme) cVar3.transform(widget_theme);
        ContainerStyleV2Transformer containerStyleV2Transformer = this.containerStyleV2Transformer;
        ContainerStyle container_style = t.getContainer_style();
        if (container_style == null) {
            container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        return new MenuImages(title, arrayList, bg_image, analyticsData, theme, widgetTheme, containerStyleV2Transformer.transform(container_style), cta);
    }
}
