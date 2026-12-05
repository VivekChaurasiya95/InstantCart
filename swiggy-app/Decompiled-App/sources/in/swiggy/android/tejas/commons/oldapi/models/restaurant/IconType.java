package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/IconType;", "", "<init>", "(Ljava/lang/String;I)V", "ICON_TYPE_INVALID", "ICON_TYPE_EMPTY", "ICON_TYPE_BOLT", "ICON_TYPE_EXPRESS", "BOLT", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum IconType {
    ICON_TYPE_INVALID,
    ICON_TYPE_EMPTY,
    ICON_TYPE_BOLT,
    ICON_TYPE_EXPRESS,
    BOLT;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
