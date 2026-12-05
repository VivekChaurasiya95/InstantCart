package in.swiggy.address.formV2.utils;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/address/formV2/utils/AddressFromAnalyticsActions;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "CONFIRM_ADDRESS", "EDIT_ADDRESS", "OPEN", "CONFIRM", "DISMISS", "SAVE_ADDRESS_ERROR_SNEAK", "VOICE_NOTE_ERROR_SNEAK", "BUILDING_PHOTO_UPLOAD_ERROR_SNEAK", "BUILDING_PHOTO_SIZE_EXCEEDED_SNEAK", "address"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum AddressFromAnalyticsActions {
    CONFIRM_ADDRESS("confirm"),
    EDIT_ADDRESS("edit details"),
    OPEN(in.swiggy.android.tejas.oldapi.models.help.b.OPEN),
    CONFIRM("confirm"),
    DISMISS("dismiss"),
    SAVE_ADDRESS_ERROR_SNEAK("save address"),
    VOICE_NOTE_ERROR_SNEAK("voice note"),
    BUILDING_PHOTO_UPLOAD_ERROR_SNEAK("building photo"),
    BUILDING_PHOTO_SIZE_EXCEEDED_SNEAK("building photo");

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final String type;

    AddressFromAnalyticsActions(String str) {
        this.type = str;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
