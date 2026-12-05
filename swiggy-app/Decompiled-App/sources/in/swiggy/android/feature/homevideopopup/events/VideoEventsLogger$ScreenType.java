package in.swiggy.android.feature.homevideopopup.events;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"in/swiggy/android/feature/homevideopopup/events/VideoEventsLogger$ScreenType", "", "Lin/swiggy/android/feature/homevideopopup/events/VideoEventsLogger$ScreenType;", "", "screenType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getScreenType", "()Ljava/lang/String;", "NORMAL", "FULL_SCREEN", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum VideoEventsLogger$ScreenType {
    NORMAL("normal"),
    FULL_SCREEN("full_screen");

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    private final String screenType;

    VideoEventsLogger$ScreenType(String str) {
        this.screenType = str;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getScreenType() {
        return this.screenType;
    }
}
