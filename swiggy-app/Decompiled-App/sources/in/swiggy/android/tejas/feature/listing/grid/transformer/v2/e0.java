package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.GridWidget;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridType;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final p gridEntityTransformer;

    @NotNull
    private final g0 singleColumnGridTransformer;

    public e0(g0 g0Var, p pVar) {
        this.singleColumnGridTransformer = g0Var;
        this.gridEntityTransformer = pVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GridWidget gridWidget = (GridWidget) obj;
        gridWidget.getClass();
        g0.Companion.getClass();
        if (g0.a.a(gridWidget)) {
            ArrayList arrayList = new ArrayList();
            List listTransform = this.singleColumnGridTransformer.transform(gridWidget);
            if (listTransform != null) {
                ArrayList arrayList2 = (ArrayList) listTransform;
                int i2 = 0;
                for (Object obj2 : arrayList2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    GridEntity gridEntityTransform = this.gridEntityTransformer.transform((GridWidget) obj2);
                    if (gridEntityTransform != null) {
                        gridEntityTransform.getData().setType(i2 == 0 ? GridType.ExplodedFirst.INSTANCE : i2 == arrayList2.size() + (-1) ? new GridType.ExplodedLast(i2) : new GridType.ExplodedNormal(i2));
                        arrayList.add(gridEntityTransform);
                    }
                    i2 = i3;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        } else {
            GridEntity gridEntityTransform2 = this.gridEntityTransformer.transform(gridWidget);
            if (gridEntityTransform2 != null) {
                return kotlin.collections.z.c(gridEntityTransform2);
            }
        }
        return null;
    }
}
