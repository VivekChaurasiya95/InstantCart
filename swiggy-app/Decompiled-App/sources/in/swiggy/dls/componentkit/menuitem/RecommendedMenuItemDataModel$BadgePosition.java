package in.swiggy.dls.componentkit.menuitem;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"in/swiggy/dls/componentkit/menuitem/RecommendedMenuItemDataModel$BadgePosition", "", "Lin/swiggy/dls/componentkit/menuitem/RecommendedMenuItemDataModel$BadgePosition;", "<init>", "(Ljava/lang/String;I)V", "ABOVE_TITLE", "IMAGE_TOP_LEFT", "IMAGE_TOP_RIGHT", "BELOW_DISH_TITLE", "ABOVE_DESCRIPTION", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum RecommendedMenuItemDataModel$BadgePosition {
    ABOVE_TITLE,
    IMAGE_TOP_LEFT,
    IMAGE_TOP_RIGHT,
    BELOW_DISH_TITLE,
    ABOVE_DESCRIPTION;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
