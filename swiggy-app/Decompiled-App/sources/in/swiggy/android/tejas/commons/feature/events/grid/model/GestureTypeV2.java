package in.swiggy.android.tejas.commons.feature.events.grid.model;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/events/grid/model/GestureTypeV2;", "", "<init>", "(Ljava/lang/String;I)V", "GESTURE_TYPE_INVALID", "GESTURE_TYPE_PINCH_ZOOM", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum GestureTypeV2 {
    GESTURE_TYPE_INVALID,
    GESTURE_TYPE_PINCH_ZOOM;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
