package in.swiggy.android.tejas.commons.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TooltipV2;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final a frequencyCappingTransformer;
    private final g textInfoV2Transformer;

    public b(g gVar, a aVar, c cVar) {
        cVar.getClass();
        this.textInfoV2Transformer = gVar;
        this.frequencyCappingTransformer = aVar;
        this.analyticsTransformer = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final DynamicTooltipV2Entity transform(TooltipV2 tooltipV2) {
        TextInfoV2 textInfoV2Transform;
        tooltipV2.getClass();
        TextInfoV2 textInfoV2Transform2 = null;
        if (Intrinsics.e(tooltipV2, new TooltipV2(null, 0 == true ? 1 : 0, null, null, null, null, null, null, 255, null))) {
            return null;
        }
        g gVar = this.textInfoV2Transformer;
        if (gVar != null) {
            TextInfo title = tooltipV2.getTitle();
            if (title == null) {
                title = new TextInfo(null, null, null, false, null, null, null, 127, null);
            }
            textInfoV2Transform = gVar.transform(title);
        } else {
            textInfoV2Transform = null;
        }
        g gVar2 = this.textInfoV2Transformer;
        if (gVar2 != null) {
            TextInfo description = tooltipV2.getDescription();
            if (description == null) {
                description = new TextInfo(null, null, null, false, null, null, null, 127, null);
            }
            textInfoV2Transform2 = gVar2.transform(description);
        }
        TextInfoV2 textInfoV2 = textInfoV2Transform2;
        String icon_image = tooltipV2.getIcon_image();
        a aVar = this.frequencyCappingTransformer;
        TooltipV2.TooltipFrequency frequency = tooltipV2.getFrequency();
        if (frequency == null) {
            frequency = new TooltipV2.TooltipFrequency(null, 0, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.a aVarTransform = aVar.transform(frequency);
        c cVar = this.analyticsTransformer;
        Analytics analytics = tooltipV2.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new DynamicTooltipV2Entity(textInfoV2Transform, textInfoV2, icon_image, aVarTransform, (AnalyticsData) cVar.transform(analytics), tooltipV2.getHeader_image(), tooltipV2.getClose_icon());
    }
}
