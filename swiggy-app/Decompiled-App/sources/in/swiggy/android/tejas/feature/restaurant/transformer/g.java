package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.SortViewConfig;
import in.swiggy.android.tejas.feature.restaurant.model.VisibilityType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c visibilityTypeTransformer;

    public g(t tVar) {
        this.visibilityTypeTransformer = tVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SortViewConfig sortViewConfig = (SortViewConfig) obj;
        sortViewConfig.getClass();
        return new in.swiggy.android.tejas.feature.restaurant.model.i((VisibilityType) this.visibilityTypeTransformer.transform(sortViewConfig.getVisibility_type()));
    }
}
