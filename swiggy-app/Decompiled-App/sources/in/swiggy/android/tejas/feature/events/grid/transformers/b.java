package in.swiggy.android.tejas.feature.events.grid.transformers;

import com.swiggy.gandalf.widgets.v2.ContainerWithElements;
import in.swiggy.android.tejas.commons.feature.events.grid.model.ColumnConfigV2;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ContainerWithElements.ColumnsConfig columnsConfig = (ContainerWithElements.ColumnsConfig) obj;
        columnsConfig.getClass();
        return new ColumnConfigV2(columnsConfig.getDefault(), columnsConfig.getMin(), columnsConfig.getMax());
    }
}
