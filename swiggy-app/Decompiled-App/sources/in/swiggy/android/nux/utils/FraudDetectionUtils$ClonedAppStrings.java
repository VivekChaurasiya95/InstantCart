package in.swiggy.android.nux.utils;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"in/swiggy/android/nux/utils/FraudDetectionUtils$ClonedAppStrings", "", "Lin/swiggy/android/nux/utils/FraudDetectionUtils$ClonedAppStrings;", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "GOOGLE_PLAY_SERVICES", "VMOS", "VMOSDash", "TRUE", "IS_CORRECT", "DATA", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum FraudDetectionUtils$ClonedAppStrings {
    GOOGLE_PLAY_SERVICES("com.google.android.gms"),
    VMOS("VMOS"),
    VMOSDash("VMOS-"),
    TRUE("true"),
    IS_CORRECT("isCorrect"),
    DATA("data");

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final String value;

    FraudDetectionUtils$ClonedAppStrings(String str) {
        this.value = str;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
