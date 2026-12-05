package in.swiggy.android.swiggylynx.model.address.edit;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/edit/OperationType;", "", "<init>", "(Ljava/lang/String;I)V", "ADD_ADDRESS_FULL_FORM", "EDIT_ADDRESS_FULL_FORM", "EDIT_RECEIVER_DETAILS_HALF_CARD", "ADD_RECEIVER_DETAILS_HALF_CARD_1", "ADD_RECEIVER_DETAILS_HALF_CARD_2", "GPS_OFF_ADD_ADDRESS", "GPS_OFF_ADD_RECEIVER_DETAILS", "GPS_OFF_OFO", "GPS_ON_ADD_ADDRESS", "GPS_ON_ADD_RECEIVER_DETAILS", "GPS_ON_OFO", "ADD_ADDRESS", "ADD_RECEIVER_DETAILS", "OFO", "UPDATE_INSTRUCTIONS", "DEFAULT", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum OperationType {
    ADD_ADDRESS_FULL_FORM,
    EDIT_ADDRESS_FULL_FORM,
    EDIT_RECEIVER_DETAILS_HALF_CARD,
    ADD_RECEIVER_DETAILS_HALF_CARD_1,
    ADD_RECEIVER_DETAILS_HALF_CARD_2,
    GPS_OFF_ADD_ADDRESS,
    GPS_OFF_ADD_RECEIVER_DETAILS,
    GPS_OFF_OFO,
    GPS_ON_ADD_ADDRESS,
    GPS_ON_ADD_RECEIVER_DETAILS,
    GPS_ON_OFO,
    ADD_ADDRESS,
    ADD_RECEIVER_DETAILS,
    OFO,
    UPDATE_INSTRUCTIONS,
    DEFAULT;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
