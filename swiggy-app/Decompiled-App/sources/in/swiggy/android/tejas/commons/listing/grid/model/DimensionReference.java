package in.swiggy.android.tejas.commons.listing.grid.model;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/DimensionReference;", "", "<init>", "(Ljava/lang/String;I)V", "RELATIVE_DIMENSION_REFERENCE_INVALID", "RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH", "RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT", "RELATIVE_DIMENSION_REFERENCE_WIDTH", "RELATIVE_DIMENSION_REFERENCE_HEIGHT", "RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH", "RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT", "UNRECOGNIZED", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum DimensionReference {
    RELATIVE_DIMENSION_REFERENCE_INVALID,
    RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH,
    RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT,
    RELATIVE_DIMENSION_REFERENCE_WIDTH,
    RELATIVE_DIMENSION_REFERENCE_HEIGHT,
    RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH,
    RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT,
    UNRECOGNIZED;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
