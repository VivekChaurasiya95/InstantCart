package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;)Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DimensionTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public Dimension transform(@NotNull com.swiggy.gandalf.widgets.v2.Dimension t) {
        t.getClass();
        return new Dimension(DimensionType.valueOf(DimensionTypeKt.getName(t.getType())), t.getValue_(), DimensionReference.valueOf(DimensionTypeKt.getName(t.getReference())));
    }
}
