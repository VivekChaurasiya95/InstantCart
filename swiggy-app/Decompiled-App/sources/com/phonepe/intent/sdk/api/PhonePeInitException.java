package com.phonepe.intent.sdk.api;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/phonepe/intent/sdk/api/PhonePeInitException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", AnalyticsAttribute.NATIVE_EXCEPTION_MESSAGE_ATTRIBUTE, "", "(Ljava/lang/String;)V", "IntentSDK_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PhonePeInitException extends Exception {
    public /* synthetic */ PhonePeInitException(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ExceptionsKt.defaultInitExceptionMessage : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhonePeInitException(@NotNull String str) {
        super(str);
        str.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhonePeInitException() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
