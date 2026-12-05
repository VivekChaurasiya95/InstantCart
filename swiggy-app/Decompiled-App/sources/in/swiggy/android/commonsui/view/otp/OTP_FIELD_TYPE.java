package in.swiggy.android.commonsui.view.otp;

import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/commonsui/view/otp/OTP_FIELD_TYPE;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", PaymentDetailUnit.LINE_TYPE, "ROUNDED_RECTANGLE", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum OTP_FIELD_TYPE {
    LINE(0),
    ROUNDED_RECTANGLE(1);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    private final int value;

    OTP_FIELD_TYPE(int i2) {
        this.value = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
