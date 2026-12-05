package com.bureau.devicefingerprint.usecases;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcom/bureau/devicefingerprint/usecases/KeyCheckFailedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class KeyCheckFailedException extends Exception {
    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Key check failed";
    }
}
