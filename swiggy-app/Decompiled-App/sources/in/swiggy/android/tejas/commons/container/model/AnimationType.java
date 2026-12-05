package in.swiggy.android.tejas.commons.container.model;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/commons/container/model/AnimationType;", "", "<init>", "(Ljava/lang/String;I)V", "UNRECOGNIZED", "ANIMATION_TYPE_INVALID", "ANIMATION_TYPE_ENTRY_PUSH_DOWN", "ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT", "ANIMATION_TYPE_WIDGET_JERKY", "ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX", "ANIMATION_TYPE_ENTRY_PUSH_UP", "ANIMATION_TYPE_WIDGET_DEPTH_SCROLL", "ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT", "ANIMATION_TYPE_EASE_IN", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum AnimationType {
    UNRECOGNIZED,
    ANIMATION_TYPE_INVALID,
    ANIMATION_TYPE_ENTRY_PUSH_DOWN,
    ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT,
    ANIMATION_TYPE_WIDGET_JERKY,
    ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX,
    ANIMATION_TYPE_ENTRY_PUSH_UP,
    ANIMATION_TYPE_WIDGET_DEPTH_SCROLL,
    ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT,
    ANIMATION_TYPE_EASE_IN;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
