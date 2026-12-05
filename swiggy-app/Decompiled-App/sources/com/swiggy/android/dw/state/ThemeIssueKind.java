package com.swiggy.android.dw.state;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/android/dw/state/ThemeIssueKind;", "", "<init>", "(Ljava/lang/String;I)V", "INVALID_THEME_NAME", "INVALID_PROPERTY_NAME", "INVALID_COLOR", "MISSING_DEFAULT_THEME", "MISSING_PARENT_THEME", "THEME_CYCLE", "THEME_DEPTH_EXCEEDED", "DUPLICATE_SYSTEM_THEME", "UNKNOWN_THEME_SELECTION", "UNRESOLVED_REFERENCE", "INVALID_REFERENCE", "EMPTY_THEME_SET", "NO_THEME_SET", "state-manager"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ThemeIssueKind {
    INVALID_THEME_NAME,
    INVALID_PROPERTY_NAME,
    INVALID_COLOR,
    MISSING_DEFAULT_THEME,
    MISSING_PARENT_THEME,
    THEME_CYCLE,
    THEME_DEPTH_EXCEEDED,
    DUPLICATE_SYSTEM_THEME,
    UNKNOWN_THEME_SELECTION,
    UNRESOLVED_REFERENCE,
    INVALID_REFERENCE,
    EMPTY_THEME_SET,
    NO_THEME_SET;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
