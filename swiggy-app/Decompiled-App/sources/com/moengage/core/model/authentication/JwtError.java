package com.moengage.core.model.authentication;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moengage/core/model/authentication/JwtError;", "", "<init>", "(Ljava/lang/String;I)V", "TIME_CONSTRAINT_FAILURE", "DECRYPTION_FAILED", "HEADER_TYPE_INCOMPATIBLE", "PAYLOAD_CONTENT_MISSING", "INVALID_SIGNATURE", "IDENTIFIER_MISMATCH", "UNKNOWN", "TOKEN_NOT_AVAILABLE", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum JwtError {
    TIME_CONSTRAINT_FAILURE,
    DECRYPTION_FAILED,
    HEADER_TYPE_INCOMPATIBLE,
    PAYLOAD_CONTENT_MISSING,
    INVALID_SIGNATURE,
    IDENTIFIER_MISMATCH,
    UNKNOWN,
    TOKEN_NOT_AVAILABLE;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
