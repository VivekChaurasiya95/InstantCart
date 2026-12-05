package com.phonepe.intent.sdk.api;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0002"}, d2 = {"defaultInitExceptionMessage", "", "IntentSDK_release"}, k = 2, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExceptionsKt {

    @NotNull
    public static final String defaultInitExceptionMessage = "PhonePe SDK is not initialized, have you called PhonePe.init(context: Context) ?";
}
