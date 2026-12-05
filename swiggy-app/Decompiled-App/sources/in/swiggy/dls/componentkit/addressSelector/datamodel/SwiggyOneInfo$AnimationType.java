package in.swiggy.dls.componentkit.addressSelector.datamodel;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"in/swiggy/dls/componentkit/addressSelector/datamodel/SwiggyOneInfo$AnimationType", "", "Lin/swiggy/dls/componentkit/addressSelector/datamodel/SwiggyOneInfo$AnimationType;", "<init>", "(Ljava/lang/String;I)V", "UNRECOGNIZED", "ANIMATION_TYPE_INVALID", "ANIMATION_TYPE_ENTRY_PUSH_DOWN", "ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT", "ANIMATION_TYPE_WIDGET_JERKY", "ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX", "ANIMATION_TYPE_ENTRY_PUSH_UP", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum SwiggyOneInfo$AnimationType {
    UNRECOGNIZED,
    ANIMATION_TYPE_INVALID,
    ANIMATION_TYPE_ENTRY_PUSH_DOWN,
    ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT,
    ANIMATION_TYPE_WIDGET_JERKY,
    ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX,
    ANIMATION_TYPE_ENTRY_PUSH_UP;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
