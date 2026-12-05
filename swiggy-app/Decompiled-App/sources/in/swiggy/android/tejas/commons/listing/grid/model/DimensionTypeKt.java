package in.swiggy.android.tejas.commons.listing.grid.model;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, d2 = {"name", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension$Type;", "getName", "(Lcom/swiggy/gandalf/widgets/v2/Dimension$Type;)Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "(Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;)Ljava/lang/String;", "tejas"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DimensionTypeKt {
    @NotNull
    public static final String getName(@NotNull com.swiggy.gandalf.widgets.v2.Dimension.Type type) {
        type.getClass();
        return type instanceof com.swiggy.gandalf.widgets.v2.Dimension.Type.Unrecognized ? "UNRECOGNIZED" : type.toString();
    }

    @NotNull
    public static final String getName(@NotNull com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference relativeDimensionReference) {
        relativeDimensionReference.getClass();
        return relativeDimensionReference instanceof com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference.Unrecognized ? "UNRECOGNIZED" : relativeDimensionReference.toString();
    }
}
