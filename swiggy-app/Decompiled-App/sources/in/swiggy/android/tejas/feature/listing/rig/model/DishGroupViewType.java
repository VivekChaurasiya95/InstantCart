package in.swiggy.android.tejas.feature.listing.rig.model;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/rig/model/DishGroupViewType;", "", "<init>", "(Ljava/lang/String;I)V", "DISH_GROUP_VIEW_TYPE_DEFAULT", "DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL", "DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL", "DISH_GROUP_VIEW_TYPE_TOING", "DISH_GROUP_VIEW_TYPE_TOING_V2", "DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL", "DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL", "DISH_GROUP_VIEW_TYPE_REVAMPED", "DISH_GROUP_VIEW_TYPE_BIG_CARD", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum DishGroupViewType {
    DISH_GROUP_VIEW_TYPE_DEFAULT,
    DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL,
    DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL,
    DISH_GROUP_VIEW_TYPE_TOING,
    DISH_GROUP_VIEW_TYPE_TOING_V2,
    DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL,
    DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL,
    DISH_GROUP_VIEW_TYPE_REVAMPED,
    DISH_GROUP_VIEW_TYPE_BIG_CARD;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
