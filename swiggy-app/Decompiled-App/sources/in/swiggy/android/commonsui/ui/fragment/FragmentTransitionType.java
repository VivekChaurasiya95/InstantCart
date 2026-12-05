package in.swiggy.android.commonsui.ui.fragment;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/commonsui/ui/fragment/FragmentTransitionType;", "", "<init>", "(Ljava/lang/String;I)V", "NO_TRANSITION", "DEFAULT", "RIGHT_IN_RIGHT_OUT", "SLIDE_UP_SLIDE_DOWN", "FADE_IN_SLIDE_DOWN", "FADE_IN_FADE_OUT", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum FragmentTransitionType {
    NO_TRANSITION,
    DEFAULT,
    RIGHT_IN_RIGHT_OUT,
    SLIDE_UP_SLIDE_DOWN,
    FADE_IN_SLIDE_DOWN,
    FADE_IN_FADE_OUT;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
