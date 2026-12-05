package in.swiggy.android.feature.homevideopopup.model;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/feature/homevideopopup/model/VideoEndReason;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "CTA_CLICK", "CLICK_CROSS", "CLICK_NEXT", "CLICK_PREVIOUS", "BACK_PRESS", "VIDEO_ENDED", "VIDEO_ERROR", "SWIPE_DOWN", "NONE", "toString", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum VideoEndReason {
    CTA_CLICK("cta-click"),
    CLICK_CROSS("click-cross"),
    CLICK_NEXT("click-next"),
    CLICK_PREVIOUS("click-previous"),
    BACK_PRESS("back-press"),
    VIDEO_ENDED("video-ended"),
    VIDEO_ERROR("video-error"),
    SWIPE_DOWN("swipe-down"),
    NONE("none");

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final String type;

    VideoEndReason(String str) {
        this.type = str;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.type;
    }
}
