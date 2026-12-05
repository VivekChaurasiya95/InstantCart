package in.swiggy.android.instamartcommons.imReels.fragment;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"in/swiggy/android/instamartcommons/imReels/fragment/ImReelsViewModel$ReelAnalyticsEvent", "", "Lin/swiggy/android/instamartcommons/imReels/fragment/ImReelsViewModel$ReelAnalyticsEvent;", "<init>", "(Ljava/lang/String;I)V", "IMPRESSION", "VIDEO_START", "VIDEO_END", "HALFWAY_WATCHED", "SNEAK_PEEK", "VIDEO_PARTIAL_25", "VIDEO_PARTIAL_50", "VIDEO_PARTIAL_75", "instamart-commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
enum ImReelsViewModel$ReelAnalyticsEvent {
    IMPRESSION,
    VIDEO_START,
    VIDEO_END,
    HALFWAY_WATCHED,
    SNEAK_PEEK,
    VIDEO_PARTIAL_25,
    VIDEO_PARTIAL_50,
    VIDEO_PARTIAL_75;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
