package in.swiggy.android.nux.constants;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.o0;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/nux/constants/AccountDeletionStatusCode;", "", "", "message", "", "code", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "I", "getCode", "()I", "Companion", "in/swiggy/android/nux/constants/a", "USER_ELIGIBLE_FOR_ARCHIVE", "USER_NOT_FOUND", "CANCELLATION_CHARGES_PRESENT", "ACTIVE_ORDER_PRESENT", "SWIGGY_PAY_BALANCE_PRESENT", "OTP_LIMIT_EXCEEDED", "ARCHIVE_OTP_INITIATED", "INVALID_OTP", "ARCHIVE_FAILED", "LOGOUT_FAILED", "VALIDATING_EXCEPTION", "ARCHIVE_SUCCESS", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum AccountDeletionStatusCode {
    USER_ELIGIBLE_FOR_ARCHIVE("User eligible for archive", 23),
    USER_NOT_FOUND("User not found", 24),
    CANCELLATION_CHARGES_PRESENT("You have pending cancellation charges. Please retry after clearing the same. For more info, please reach out to customer support.", 25),
    ACTIVE_ORDER_PRESENT("You have an ongoing order. Please try after the order is delivered", 26),
    SWIGGY_PAY_BALANCE_PRESENT("This action can not be performed right now as you have an active Swiggy Money wallet. We are working with the partner bank to resolve this.", 34),
    OTP_LIMIT_EXCEEDED("OTP Limit Exceeded", 9),
    ARCHIVE_OTP_INITIATED("Archive OTP Sent", 28),
    INVALID_OTP("Invalid OTP", 29),
    ARCHIVE_FAILED("User archive failed", 30),
    LOGOUT_FAILED("User logout failed", 31),
    VALIDATING_EXCEPTION("Exception in validating user eligibility", 32),
    ARCHIVE_SUCCESS("User successfully archived", 33);


    @NotNull
    private static final Map<Integer, String> codeToMessageMap;
    private final int code;

    @NotNull
    private final String message;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

    @NotNull
    public static final a Companion = new a();

    static {
        AccountDeletionStatusCode[] accountDeletionStatusCodeArrValues = values();
        int iA = o0.a(accountDeletionStatusCodeArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (AccountDeletionStatusCode accountDeletionStatusCode : accountDeletionStatusCodeArrValues) {
            linkedHashMap.put(Integer.valueOf(accountDeletionStatusCode.code), accountDeletionStatusCode.message);
        }
        codeToMessageMap = linkedHashMap;
    }

    AccountDeletionStatusCode(String str, int i2) {
        this.message = str;
        this.code = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }
}
