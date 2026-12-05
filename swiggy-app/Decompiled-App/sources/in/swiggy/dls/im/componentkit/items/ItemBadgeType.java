package in.swiggy.dls.im.componentkit.items;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/ItemBadgeType;", "", "<init>", "(Ljava/lang/String;I)V", "BADGE_TYPE_INVALID", "BADGE_TYPE_AD", "BADGE_TYPE_PREVIOUSLY_BOUGHT", "BADGE_TYPE_SOURCE", "BADGE_TYPE_HANDPICKED", "BADGE_TYPE_GOURMET", "BADGE_TYPE_GIFTING", "BADGE_TYPE_BEST_SELLER", "BADGE_TYPE_TRENDING", "BADGE_TYPE_INSTA_UPGRADE", "BADGE_TYPE_DEFAULT", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ItemBadgeType {
    BADGE_TYPE_INVALID,
    BADGE_TYPE_AD,
    BADGE_TYPE_PREVIOUSLY_BOUGHT,
    BADGE_TYPE_SOURCE,
    BADGE_TYPE_HANDPICKED,
    BADGE_TYPE_GOURMET,
    BADGE_TYPE_GIFTING,
    BADGE_TYPE_BEST_SELLER,
    BADGE_TYPE_TRENDING,
    BADGE_TYPE_INSTA_UPGRADE,
    BADGE_TYPE_DEFAULT;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
