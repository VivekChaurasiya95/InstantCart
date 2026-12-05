package in.swiggy.android.tejas.feature.listing.rig.transformer.headerAction;

import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.presentation.food.v2.HeaderStyling;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.rig.model.ContainerStyling;
import in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c paddingTransformer;

    public b(f fVar) {
        this.paddingTransformer = fVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        HeaderStyling headerStyling = (HeaderStyling) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        headerStyling.getClass();
        c cVar = this.paddingTransformer;
        Padding container_padding = headerStyling.getContainer_padding();
        if (container_padding == null) {
            container_padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        PaddingInfo paddingInfo = (PaddingInfo) cVar.transform(container_padding);
        if (paddingInfo == null) {
            paddingInfo = new PaddingInfo(fValueOf, fValueOf, fValueOf, fValueOf);
        }
        return new ContainerStyling(paddingInfo, headerStyling.getArrow_color(), Float.valueOf(headerStyling.getItem_spacing()));
    }
}
