package com.fingerprintjs.android.fingerprint.tools.threading.safe;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/StackTraceElement;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ExecutionTimeoutException$message$1 extends Lambda implements Function1<StackTraceElement, CharSequence> {
    public static final ExecutionTimeoutException$message$1 b = new ExecutionTimeoutException$message$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StackTraceElement stackTraceElement = (StackTraceElement) obj;
        stackTraceElement.getClass();
        String string = stackTraceElement.toString();
        string.getClass();
        return string;
    }
}
