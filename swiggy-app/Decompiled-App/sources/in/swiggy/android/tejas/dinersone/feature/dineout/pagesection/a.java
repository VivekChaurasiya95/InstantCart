package in.swiggy.android.tejas.dinersone.feature.dineout.pagesection;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.PageSectionNavigator;
import com.swiggy.gandalf.widgets.v2.Tab;
import in.swiggy.android.tejas.commons.feature.container.transformers.ContainerStyleTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.NavSection;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.PageSectionNavigatorData;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.PageSectionNavigatorEntity;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.SeparatorConfigTransformer;
import in.swiggy.android.tejas.commons.listing.navigation.transformers.TabEntityTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c autoscrollTransformer;

    @NotNull
    private final ContainerStyleTransformer containerStyleTransformer;

    @NotNull
    private final SeparatorConfigTransformer separatorConfigTransformer;

    @NotNull
    private final TabEntityTransformer tabEntityTransformer;

    public a(TabEntityTransformer tabEntityTransformer, c cVar, SeparatorConfigTransformer separatorConfigTransformer, ContainerStyleTransformer containerStyleTransformer, c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.tabEntityTransformer = tabEntityTransformer;
        this.autoscrollTransformer = cVar;
        this.separatorConfigTransformer = separatorConfigTransformer;
        this.containerStyleTransformer = containerStyleTransformer;
        this.analyticsTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Layout.SeparatorConfig separatorConfig;
        PageSectionNavigator pageSectionNavigator = (PageSectionNavigator) obj;
        pageSectionNavigator.getClass();
        if (Intrinsics.e(pageSectionNavigator, new PageSectionNavigator(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Map<String, Tab> page_section_map = pageSectionNavigator.getPage_section_map();
        ArrayList arrayList2 = new ArrayList(page_section_map.size());
        Iterator<Map.Entry<String, Tab>> it = page_section_map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList2.add(Boolean.valueOf(arrayList.add(new NavSection(this.tabEntityTransformer.transform(it.next().getValue())))));
        }
        ContainerStyleTransformer containerStyleTransformer = this.containerStyleTransformer;
        Layout.ContainerStyle container_style = pageSectionNavigator.getContainer_style();
        if (container_style == null) {
            container_style = new Layout.ContainerStyle(null, null, null, null, null, null, null, 127, null);
        }
        ContainerStyle containerStyleTransform = containerStyleTransformer.transform(container_style);
        c cVar = this.autoscrollTransformer;
        Layout.AutoScrollConfig auto_scroll_config = pageSectionNavigator.getAuto_scroll_config();
        if (auto_scroll_config == null) {
            auto_scroll_config = new Layout.AutoScrollConfig(false, 0, 0, null, null, 31, null);
        }
        AutoscrollConfig autoscrollConfig = (AutoscrollConfig) cVar.transform(auto_scroll_config);
        SeparatorConfigTransformer separatorConfigTransformer = this.separatorConfigTransformer;
        Layout.ContainerStyle container_style2 = pageSectionNavigator.getContainer_style();
        if (container_style2 == null || (separatorConfig = container_style2.getContainer_separator_config()) == null) {
            separatorConfig = new Layout.SeparatorConfig(false, null, null, null, null, null, 63, null);
        }
        SeparatorConfig separatorConfigTransform = separatorConfigTransformer.transform(separatorConfig);
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = pageSectionNavigator.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new PageSectionNavigatorEntity(new PageSectionNavigatorData(arrayList, containerStyleTransform, autoscrollConfig, separatorConfigTransform, null, 16, null), (AnalyticsData) cVar2.transform(analytics));
    }
}
