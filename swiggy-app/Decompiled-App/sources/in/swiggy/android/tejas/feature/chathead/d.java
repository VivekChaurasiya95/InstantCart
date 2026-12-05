package in.swiggy.android.tejas.feature.chathead;

import in.swiggy.android.tejas.feature.chathead.api.IChatApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    @NotNull
    public static final a Companion = new a(0);
    public static final int NOT_OK_STATUS_CODE = 1;
    public static final int OK_STATUS_CODE = 0;
    public static final int SESSION_INVALID = 999;

    @NotNull
    private final IChatApi chatApi;

    public d(IChatApi iChatApi) {
        this.chatApi = iChatApi;
    }

    public final c a() {
        return new c(this.chatApi.getChatDetails());
    }
}
