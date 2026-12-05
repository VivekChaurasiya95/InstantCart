package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DishOrderedCount;", "", "<init>", "(Ljava/lang/String;I)V", "ORDERED_COUNT_INVALID", "ORDERED_COUNT_1", "ORDERED_COUNT_2", "ORDERED_COUNT_3", "ORDERED_COUNT_4", "ORDERED_COUNT_5", "ORDERED_COUNT_6", "ORDERED_COUNT_7", "ORDERED_COUNT_8", "ORDERED_COUNT_9", "ORDERED_COUNT_FREQUENT", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum DishOrderedCount {
    ORDERED_COUNT_INVALID,
    ORDERED_COUNT_1,
    ORDERED_COUNT_2,
    ORDERED_COUNT_3,
    ORDERED_COUNT_4,
    ORDERED_COUNT_5,
    ORDERED_COUNT_6,
    ORDERED_COUNT_7,
    ORDERED_COUNT_8,
    ORDERED_COUNT_9,
    ORDERED_COUNT_FREQUENT;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
