package com.moengage.core.exceptions;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcom/moengage/core/exceptions/InvalidEncryptionKeyException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InvalidEncryptionKeyException extends Exception {
    public InvalidEncryptionKeyException() {
        super("Encryption Key is not valid");
    }

    public InvalidEncryptionKeyException(int i2) {
        super("Encryption key can't be null");
    }
}
