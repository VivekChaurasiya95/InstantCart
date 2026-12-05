package com.moengage.core.internal.notifier.state;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/moengage/core/internal/notifier/state/UserState;", "", "<init>", "(Ljava/lang/String;I)V", "LOGOUT_STARTED", "LOGOUT_COMPLETED", "USER_DELETED", "USER_REGISTERED", "USER_UN_REGISTERED", "SESSION_CHANGED", "USER_IDENTITY_SET", "USER_IDENTITY_UPDATED", "USER_UNIQUE_ID_SET", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum UserState {
    LOGOUT_STARTED,
    LOGOUT_COMPLETED,
    USER_DELETED,
    USER_REGISTERED,
    USER_UN_REGISTERED,
    SESSION_CHANGED,
    USER_IDENTITY_SET,
    USER_IDENTITY_UPDATED,
    USER_UNIQUE_ID_SET;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
