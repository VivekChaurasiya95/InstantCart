package in.swiggy.android.tejas.feature.scenes.grid.transformers;

import com.swiggy.gandalf.widgets.v2.ScaleType;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.ScaleTypeEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ScaleType scaleType = (ScaleType) obj;
        scaleType.getClass();
        if (Intrinsics.e(scaleType, ScaleType.SCALE_TYPE_FILL.INSTANCE)) {
            return ScaleTypeEntity.SCALE_TYPE_FILL;
        }
        if (Intrinsics.e(scaleType, ScaleType.SCALE_TYPE_FIT.INSTANCE)) {
            return ScaleTypeEntity.SCALE_TYPE_FIT;
        }
        if (Intrinsics.e(scaleType, ScaleType.SCALE_TYPE_CENTER_INSIDE.INSTANCE)) {
            return ScaleTypeEntity.SCALE_TYPE_CENTER_INSIDE;
        }
        return Intrinsics.e(scaleType, ScaleType.SCALE_TYPE_CENTER_CROP.INSTANCE) ? ScaleTypeEntity.SCALE_TYPE_CENTER_CROP : ScaleTypeEntity.SCALE_TYPE_INVALID;
    }
}
