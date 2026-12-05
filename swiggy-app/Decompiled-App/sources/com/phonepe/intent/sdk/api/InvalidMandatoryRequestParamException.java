package com.phonepe.intent.sdk.api;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/phonepe/intent/sdk/api/InvalidMandatoryRequestParamException;", "Ljava/lang/IllegalArgumentException;", "missingParameter", "", "(Ljava/lang/String;)V", "IntentSDK_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InvalidMandatoryRequestParamException extends IllegalArgumentException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidMandatoryRequestParamException(@NotNull String str) {
        super("Setting " + str + " is mandatory");
        str.getClass();
    }
}
