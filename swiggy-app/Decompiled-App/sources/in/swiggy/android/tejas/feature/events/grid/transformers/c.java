package in.swiggy.android.tejas.feature.events.grid.transformers;

import com.swiggy.gandalf.widgets.v2.ContainerWithElements;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.feature.events.grid.model.ContainerWithElementsV2;
import in.swiggy.android.tejas.commons.feature.events.grid.model.ContainerWithElementsV2Entity;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c containerWithElementsV2Transformer;

    @NotNull
    private final x gridLayoutTransformer;

    public c(in.swiggy.android.transformersPlugin.feature.events.grid.transformers.a aVar, x xVar) {
        xVar.getClass();
        this.containerWithElementsV2Transformer = aVar;
        this.gridLayoutTransformer = xVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ContainerWithElements containerWithElements = (ContainerWithElements) obj;
        containerWithElements.getClass();
        x xVar = this.gridLayoutTransformer;
        Layout layout = containerWithElements.getLayout();
        if (layout == null) {
            layout = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
        }
        xVar.transform(layout);
        return new ContainerWithElementsV2Entity((ContainerWithElementsV2) this.containerWithElementsV2Transformer.transform(containerWithElements));
    }
}
