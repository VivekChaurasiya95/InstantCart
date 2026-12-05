package in.swiggy.android.track.v4.data.statuswidget.model;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/track/v4/data/statuswidget/model/StatusWidgetMetaKeys;", "", PayU3DS2Constants.KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "DE_CX_FTUE_ENABLED", "UNIFY_ACTIONS_ENABLED", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum StatusWidgetMetaKeys {
    DE_CX_FTUE_ENABLED("decxChatEnabled"),
    UNIFY_ACTIONS_ENABLED("unifyActionsEnabled");

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final String key;

    StatusWidgetMetaKeys(String str) {
        this.key = str;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
