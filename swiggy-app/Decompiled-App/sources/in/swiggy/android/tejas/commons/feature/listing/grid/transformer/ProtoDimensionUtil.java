package in.swiggy.android.tejas.commons.feature.listing.grid.transformer;

import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u001a\u0010\u000b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/grid/transformer/ProtoDimensionUtil;", "", "<init>", "()V", "isTypeInvalid", "", "wDimen", "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "hDimen", "isRelativeInvalid", "isRelativeLoop", "validateDimensions", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ProtoDimensionUtil {

    @NotNull
    public static final ProtoDimensionUtil INSTANCE = new ProtoDimensionUtil();

    private ProtoDimensionUtil() {
    }

    public final boolean isRelativeInvalid(@NotNull Dimension wDimen, @NotNull Dimension hDimen) {
        wDimen.getClass();
        hDimen.getClass();
        if (Intrinsics.e(wDimen.getType().name(), "TYPE_RELATIVE") && (Intrinsics.e(wDimen.getReference().name(), "UNRECOGNIZED") || Intrinsics.e(wDimen.getReference().name(), "RELATIVE_DIMENSION_REFERENCE_INVALID"))) {
            return true;
        }
        if (Intrinsics.e(hDimen.getType().name(), "TYPE_RELATIVE")) {
            return Intrinsics.e(hDimen.getReference().name(), "UNRECOGNIZED") || Intrinsics.e(hDimen.getReference().name(), "RELATIVE_DIMENSION_REFERENCE_INVALID");
        }
        return false;
    }

    public final boolean isRelativeLoop(@NotNull Dimension wDimen, @NotNull Dimension hDimen) {
        wDimen.getClass();
        hDimen.getClass();
        String strName = wDimen.getType().name();
        com.swiggy.gandalf.widgets.v2.Dimension.Type.TYPE_RELATIVE type_relative = com.swiggy.gandalf.widgets.v2.Dimension.Type.TYPE_RELATIVE.INSTANCE;
        if (Intrinsics.e(strName, DimensionTypeKt.getName(type_relative)) && Intrinsics.e(wDimen.getReference().name(), DimensionTypeKt.getName(com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT.INSTANCE)) && Intrinsics.e(hDimen.getType().name(), DimensionTypeKt.getName(type_relative)) && Intrinsics.e(hDimen.getReference().name(), DimensionTypeKt.getName(com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH.INSTANCE))) {
            return true;
        }
        return (Intrinsics.e(wDimen.getType().name(), DimensionTypeKt.getName(type_relative)) && Intrinsics.e(wDimen.getReference().name(), DimensionTypeKt.getName(com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH.INSTANCE))) || (Intrinsics.e(hDimen.getType().name(), DimensionTypeKt.getName(type_relative)) && Intrinsics.e(hDimen.getReference().name(), DimensionTypeKt.getName(com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT.INSTANCE)));
    }

    public final boolean isTypeInvalid(@NotNull Dimension wDimen, @NotNull Dimension hDimen) {
        wDimen.getClass();
        hDimen.getClass();
        return Intrinsics.e(wDimen.getType().name(), "TYPE_INVALID") || Intrinsics.e(wDimen.getType().name(), "UNRECOGNIZED") || Intrinsics.e(hDimen.getType().name(), "TYPE_INVALID") || Intrinsics.e(hDimen.getType().name(), "UNRECOGNIZED");
    }

    public final boolean validateDimensions(Dimension wDimen, Dimension hDimen) {
        return (wDimen == null || hDimen == null || isTypeInvalid(wDimen, hDimen) || isRelativeInvalid(wDimen, hDimen) || isRelativeLoop(wDimen, hDimen)) ? false : true;
    }
}
