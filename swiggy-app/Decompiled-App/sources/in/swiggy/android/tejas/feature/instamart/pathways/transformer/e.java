package in.swiggy.android.tejas.feature.instamart.pathways.transformer;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.GridElements;
import com.swiggy.gandalf.widgets.v2.Pathway;
import com.swiggy.gandalf.widgets.v2.PathwaysInfoCard;
import com.swiggy.gandalf.widgets.v2.PathwaysWidget;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pathwayEntityTransformer;

    public e(b bVar) {
        this.pathwayEntityTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AnyMessage info_with_style;
        PathwaysInfoCard pathwaysInfoCard;
        in.swiggy.android.tejas.feature.instamart.pathways.model.a aVar;
        PathwaysWidget pathwaysWidget = (PathwaysWidget) obj;
        pathwaysWidget.getClass();
        if (pathwaysWidget.equals(new PathwaysWidget(null, null, null, null, 15, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        GridElements grid_elements = pathwaysWidget.getGrid_elements();
        if (grid_elements != null && (info_with_style = grid_elements.getInfo_with_style()) != null && (pathwaysInfoCard = (PathwaysInfoCard) info_with_style.unpackOrNull(PathwaysInfoCard.ADAPTER)) != null) {
            Iterator<T> it = pathwaysInfoCard.getInfo().iterator();
            while (it.hasNext()) {
                Pathway pathway = (Pathway) ((AnyMessage) it.next()).unpackOrNull(Pathway.ADAPTER);
                if (pathway != null && (aVar = (in.swiggy.android.tejas.feature.instamart.pathways.model.a) this.pathwayEntityTransformer.transform(pathway)) != null) {
                    arrayList.add(aVar);
                }
            }
        }
        return new in.swiggy.android.tejas.feature.instamart.pathways.model.d(new in.swiggy.android.tejas.feature.instamart.pathways.model.c(arrayList), pathwaysWidget.getId());
    }
}
