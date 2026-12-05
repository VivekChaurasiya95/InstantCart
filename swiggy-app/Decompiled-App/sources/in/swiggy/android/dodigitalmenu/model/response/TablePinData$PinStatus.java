package in.swiggy.android.dodigitalmenu.model.response;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"in/swiggy/android/dodigitalmenu/model/response/TablePinData$PinStatus", "", "Lin/swiggy/android/dodigitalmenu/model/response/TablePinData$PinStatus;", "<init>", "(Ljava/lang/String;I)V", "Companion", "in/swiggy/android/dodigitalmenu/model/response/c", "SUCCESS", "PIN_ALREADY_GENERATED", "PIN_GENERATED_BY_OTHER_USER", "USER_VERIFIED", "BILL_GENERATED", "PIN_GENERATION_SKIPPED", "UNKNOWN", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum TablePinData$PinStatus {
    SUCCESS,
    PIN_ALREADY_GENERATED,
    PIN_GENERATED_BY_OTHER_USER,
    USER_VERIFIED,
    BILL_GENERATED,
    PIN_GENERATION_SKIPPED,
    UNKNOWN;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final c Companion = new c();

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
